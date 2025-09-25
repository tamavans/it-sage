package es.gossan.sage;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.HttpStatus;
import org.apache.hc.core5.http.Method;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import es.gossan.helpers.http.GosConnectionException;
import es.gossan.helpers.http.HTTPUtils;
import es.gossan.sage.dto.ImpagoDTO;
import es.gossan.sage.dto.SClienteDTO;
import es.gossan.sage.dto.SFacturaDTO;
import es.gossan.sage.dto.SMandatoDTO;
import es.gossan.sage.dto.SageKey;
import es.gossan.sage.exceptions.GSBusinessException;
import es.gossan.sage.exceptions.GSRuleException;

// Referenced classes of package es.gossan.sage:
//            GSContext, GSException, BPCManage

public class GSContextImpl implements GSContext {

    private static final Logger logger = LoggerFactory.getLogger(GSContextImpl.class);

    private String urlService = null;
    private String key = null;
    private final ContentType contentType = ContentType.create("text/xml", StandardCharsets.UTF_8);
    private String user = "gossan";
    private String societat;

    public GSContextImpl(String service, String userKey, String societat) {
        this.urlService = service;
        this.societat = societat;
        SageKey sageKey;
        try {
            sageKey = getKey(service, userKey);
            if (sageKey != null && sageKey.isValid()) {
                key = sageKey.getKey();
            }
        } catch (GSBusinessException e) {
            logger.error(e.getMessage(), e);
        }
    }

    private void validar(SClienteDTO dto) throws GSRuleException {
        if (UtilSage.instance.getName(dto).length() > 35)
            throw new GSRuleException("El nombre más apellidos del cliente no puede superar los 35 caracteres");

        if (dto.getMail() != null && dto.getMail().length() > 80)
            throw new GSRuleException("El email del cliente no puede superar los 80 caracteres");

        if (dto.getfLocalidad() != null && dto.getfLocalidad().length() > 40)
            throw new GSRuleException("Revise la dirección de facturación: La localidad no puede superar los 40 caracteres");

        if (dto.getfProvincia() != null && dto.getfProvincia().length() > 35)
            throw new GSRuleException("Revise la dirección de facturación: La provincia no puede superar los 35 caracteres");

        if (dto.getiLocalidad() != null && dto.getiLocalidad().length() > 40)
            throw new GSRuleException("Revise la dirección de instalación: La localidad no puede superar los 40 caracteres");

        if (dto.getiProvincia() != null && dto.getiProvincia().length() > 35)
            throw new GSRuleException("Revise la dirección de instalación: La provincia no puede superar los 35 caracteres");
    }

    public void crearCliente(SClienteDTO dto) throws GSBusinessException, GSRuleException {

        validar(dto);

        String codigoTercero = this.getClientSage(urlService, key, dto.getIdentificador());

        if (StringUtils.isBlank(codigoTercero)) {
            // Alta cliente
            codigoTercero = this.addClient(dto);
        }
        dto.setBpcnum(codigoTercero);

        // alta contrato
        this.addContracte(dto);

        persistirMandato(dto);
    }

    public void actualizarCliente(SClienteDTO dto) throws GSBusinessException, GSRuleException {

        validar(dto);

        updateClient(dto);

        updateContracte(dto);

        persistirMandato(dto);
    }

    public List<SFacturaDTO> obtenerFacturas(SClienteDTO sclientedto) throws GSBusinessException {
        return null;
    }

    public List<ImpagoDTO> obtenerImpagos() throws GSBusinessException {
        return getFacturasImpagadas();
    }

    public void actualizarImpagos(ImpagoDTO dto) throws GSBusinessException {
        updateVenciment(dto);
    }

    @Override
    public SageKey getKey(String url, String userKey) throws GSBusinessException {
        try {
            ClassicHttpResponse response = HTTPUtils.client.send(Method.POST, headers(), url, GetServiceKeyManage.instance.serialize(userKey),
                    contentType);
            if (response != null && response.getCode() == HttpStatus.SC_OK) {
                return new SageKey(GetServiceKeyManage.instance.desSerialize(HTTPUtils.client.readResponse(response)));
            }
        } catch (GosConnectionException e) {
            throw new GSBusinessException("GetServiceKey: Error al conectar con Sage", e);
        }
        return null;
    }

    @Override
    public int getStatusFactures(String factura) throws GSBusinessException {
        try {
            ClassicHttpResponse response = HTTPUtils.client.send(Method.POST, headers(), urlService,
                    GetFacturesManage.instance.serialice(key, factura, societat), contentType);
            if (response != null && response.getCode() == HttpStatus.SC_OK) {
                return GetFacturesManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSBusinessException(HTTPUtils.client.readResponse(response));
            }
        } catch (GosConnectionException e) {
            throw new GSBusinessException("Get Factures: Error al conectar con Sage", e);
        }
    }

    @Override
    public int pagarFactura(String factura, String banc) throws GSBusinessException {
        try {
            ClassicHttpResponse response = HTTPUtils.client.send(Method.POST, headers(), urlService,
                    PaymentManage.instance.serialice(key, factura, banc), contentType);
            if (response != null && response.getCode() == HttpStatus.SC_OK) {
                return PaymentManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSBusinessException(HTTPUtils.client.readResponse(response));
            }
        } catch (GosConnectionException e) {
            throw new GSBusinessException("Payment: Error al conectar con Sage", e);
        }
    }

    private String addDomContracte(SMandatoDTO dto) throws GSBusinessException {
        try {
            ClassicHttpResponse response = HTTPUtils.client.send(Method.POST, headers(), urlService,
                    AddDomContracteManage.instance.serialice(key, dto, societat), contentType);
            if (response != null && response.getCode() == HttpStatus.SC_OK) {
                return AddDomContracteManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSBusinessException(HTTPUtils.client.readResponse(response));
            }
        } catch (GosConnectionException e) {
            throw new GSBusinessException("Add Dom Contracte: Error al conectar con Sage", e);
        }
    }

    private String updateContracte(SClienteDTO dto) throws GSBusinessException {
        try {
            ClassicHttpResponse response = HTTPUtils.client.send(Method.POST, headers(), urlService,
                    UpdateContracteManage.instance.serialice(key, dto), contentType);
            if (response != null && response.getCode() == HttpStatus.SC_OK) {
                return UpdateContracteManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSBusinessException(HTTPUtils.client.readResponse(response));
            }
        } catch (GosConnectionException e) {
            throw new GSBusinessException("Update Contracte: Error al conectar con Sage", e);
        }
    }

    private String addContracte(SClienteDTO dto) throws GSBusinessException {
        try {
            ClassicHttpResponse response = HTTPUtils.client.send(Method.POST, headers(), urlService, AddContracteManage.instance.serialice(key, dto),
                    contentType);
            if (response != null && response.getCode() == HttpStatus.SC_OK) {
                return AddContracteManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSBusinessException(HTTPUtils.client.readResponse(response));
            }
        } catch (GosConnectionException e) {
            throw new GSBusinessException("Add Contracte: Error al conectar con Sage", e);
        }
    }

    private String updateClient(SClienteDTO dto) throws GSBusinessException {
        try {
            ClassicHttpResponse response = HTTPUtils.client.send(Method.POST, headers(), urlService, UpdateClientManage.instance.serialice(key, dto),
                    contentType);
            if (response != null && response.getCode() == HttpStatus.SC_OK) {
                return UpdateClientManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSBusinessException(HTTPUtils.client.readResponse(response));
            }
        } catch (GosConnectionException e) {
            throw new GSBusinessException("Update Client: Error al conectar con Sage", e);
        }
    }

    private String addClient(SClienteDTO dto) throws GSBusinessException {
        try {
            ClassicHttpResponse response = HTTPUtils.client.send(Method.POST, headers(), urlService,
                    AddClientManage.instance.serialice(key, dto, societat), contentType);
            if (response != null && response.getCode() == HttpStatus.SC_OK) {
                return AddClientManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSBusinessException(HTTPUtils.client.readResponse(response));
            }
        } catch (GosConnectionException e) {
            throw new GSBusinessException("AddClient: Error al conectar con Sage", e);
        }
    }

    private String getClientSage(String url, String key, String nif) throws GSBusinessException {
        try {
            ClassicHttpResponse response = HTTPUtils.client.send(Method.POST, headers(), url,
                    GetClientSageManage.instance.serialice(key, nif, null, null), contentType);
            if (response != null && response.getCode() == HttpStatus.SC_OK) {
                return GetClientSageManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSBusinessException(HTTPUtils.client.readResponse(response));
            }
        } catch (GosConnectionException e) {
            throw new GSBusinessException("Client Sage: Error al conectar con Sage", e);
        }
    }

    private List<ImpagoDTO> getFacturasImpagadas() throws GSBusinessException {
        try {
            ClassicHttpResponse response = HTTPUtils.client.send(Method.POST, headers(), urlService, GetImpagatsManage.instance.serialice(key),
                    contentType);
            if (response != null && response.getCode() == HttpStatus.SC_OK) {
                return GetImpagatsManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSBusinessException(HTTPUtils.client.readResponse(response));
            }
        } catch (GosConnectionException e) {
            throw new GSBusinessException("Get Impagats: Error al conectar con Sage", e);
        }
    }

    private String updateVenciment(ImpagoDTO dto) throws GSBusinessException {
        try {
            ClassicHttpResponse response = HTTPUtils.client.send(Method.POST, headers(), urlService,
                    UpdateVencimentManage.instance.serialice(key, user, dto), contentType);
            if (response != null && response.getCode() == HttpStatus.SC_OK) {
                return UpdateVencimentManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSBusinessException(HTTPUtils.client.readResponse(response));
            }
        } catch (GosConnectionException e) {
            throw new GSBusinessException("Update Venciment: Error al conectar con Sage", e);
        }
    }

    private void persistirMandato(SClienteDTO dto) throws GSBusinessException {
        if (dto.isFormaPagoBanco()) {
            dto.getMandato().setBpcNum(dto.getBpcnum());
            dto.getMandato().setCcc(StringUtils.substring(dto.getIban(), 4));
            dto.getMandato().setPaisBank(StringUtils.substring(dto.getIban(), 0, 2));
            dto.getMandato().setNomBank(dto.getNombreBanco());
            dto.getMandato().setContrato(UtilSage.instance.getCodDireccion(dto, ""));
            dto.getMandato().setBicCode(dto.getBic());
            this.addDomContracte(dto.getMandato());
        }
    }

    public Map<String, String> headers() {
        return headers(null);
    }

    public Map<String, String> headers(String soapAction) {
        Map<String, String> header = new HashMap<>();
        header.put("Content-Type", contentType.toString());
        header.put("accept", contentType.toString());
        if (!StringUtils.isBlank(soapAction))
            header.put("SOAPAction", soapAction);
        return header;
    }
}

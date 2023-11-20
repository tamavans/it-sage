package es.gossan.sage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.http.Consts;
import org.apache.http.HttpResponse;
import org.apache.http.HttpStatus;
import org.apache.http.entity.ContentType;
import org.apache.log4j.Logger;

import es.gossan.sage.dto.ImpagoDTO;
import es.gossan.sage.dto.SClienteDTO;
import es.gossan.sage.dto.SFacturaDTO;
import es.gossan.sage.dto.SMandatoDTO;
import es.gossan.sage.dto.SageKey;
import es.gossan.sage.utils.GosConnectionException;
import es.gossan.sage.utils.HTTPUtils;
import es.gossan.sage.utils.HTTPUtils.METHOD;

// Referenced classes of package es.gossan.sage:
//            GSContext, GSException, BPCManage

public class GSContextImpl implements GSContext {

    private static final Logger logger = Logger.getLogger(GSContextImpl.class);

    private String urlService = null;
    private String key = null;
    private final ContentType contentType = ContentType.create("text/xml", Consts.UTF_8);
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
        } catch (GSException e) {
            logger.error(e.getMessage(), e);
        }
    }

    private void validar(SClienteDTO dto) throws GSException {
        List<String> msg = new ArrayList<>();
        if (UtilSage.instance.getName(dto).length() > 35) {
            msg.add("El nombre más apellidos del cliente no puede superar los 35 caracteres");
        }
        if (dto.getMail() != null && dto.getMail().length() > 80) {
            msg.add("El email del cliente no puede superar los 80 caracteres");
        }
        if (dto.getfLocalidad() != null && dto.getfLocalidad().length() > 40) {
            msg.add("Revise la dirección de facturación: La localidad no puede superar los 40 caracteres");
        }
        if (dto.getfProvincia() != null && dto.getfProvincia().length() > 35) {
            msg.add("Revise la dirección de facturación: La provincia no puede superar los 35 caracteres");
        }
        if (dto.getiLocalidad() != null && dto.getiLocalidad().length() > 40) {
            msg.add("Revise la dirección de instalación: La localidad no puede superar los 40 caracteres");
        }
        if (dto.getiProvincia() != null && dto.getiProvincia().length() > 35) {
            msg.add("Revise la dirección de instalación: La provincia no puede superar los 35 caracteres");
        }

        if (msg != null && !msg.isEmpty()) {
            throw new GSException(msg);
        }
    }

    public void crearCliente(SClienteDTO dto) throws GSException {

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

    public void actualizarCliente(SClienteDTO dto) throws GSException {

        validar(dto);

        updateClient(dto);

        updateContracte(dto);

        persistirMandato(dto);
    }

    public List<SFacturaDTO> obtenerFacturas(SClienteDTO sclientedto) throws GSException {
        return null;
    }

    public List<ImpagoDTO> obtenerImpagos() throws GSException {
        return getFacturasImpagadas();
    }

    public void actualizarImpagos(ImpagoDTO dto) throws GSException {
        updateVenciment(dto);
    }

    @Override
    public SageKey getKey(String url, String userKey) throws GSException {
        try {
            HttpResponse response = HTTPUtils.client.send(METHOD.POST, headers(), url, GetServiceKeyManage.instance.serialize(userKey), contentType);
            if (response != null && response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                return new SageKey(GetServiceKeyManage.instance.desSerialize(HTTPUtils.client.readResponse(response)));
            }
        } catch (GosConnectionException e) {
            throw new GSException(e, Arrays.asList("GetServiceKey: Error al conectar con Sage"));
        }
        return null;
    }

    @Override
    public int getStatusFactures(String factura) throws GSException {
        try {
            HttpResponse response = HTTPUtils.client.send(METHOD.POST, headers(), urlService,
                    GetFacturesManage.instance.serialice(key, factura, societat), contentType);
            if (response != null && response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                return GetFacturesManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSException(Arrays.asList(HTTPUtils.client.readResponse(response)));
            }
        } catch (GosConnectionException e) {
            throw new GSException(e, Arrays.asList("Get Factures: Error al conectar con Sage"));
        }
    }

    @Override
    public int pagarFactura(String factura, String banc) throws GSException {
        try {
            HttpResponse response = HTTPUtils.client.send(METHOD.POST, headers(), urlService, PaymentManage.instance.serialice(key, factura, banc),
                    contentType);
            if (response != null && response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                return PaymentManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSException(Arrays.asList(HTTPUtils.client.readResponse(response)));
            }
        } catch (GosConnectionException e) {
            throw new GSException(e, Arrays.asList("Payment: Error al conectar con Sage"));
        }
    }

    private String addDomContracte(SMandatoDTO dto) throws GSException {
        try {
            HttpResponse response = HTTPUtils.client.send(METHOD.POST, headers(), urlService,
                    AddDomContracteManage.instance.serialice(key, dto, societat), contentType);
            if (response != null && response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                return AddDomContracteManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSException(Arrays.asList(HTTPUtils.client.readResponse(response)));
            }
        } catch (GosConnectionException e) {
            throw new GSException(e, Arrays.asList("Add Dom Contracte: Error al conectar con Sage"));
        }
    }

    private String updateContracte(SClienteDTO dto) throws GSException {
        try {
            HttpResponse response = HTTPUtils.client.send(METHOD.POST, headers(), urlService, UpdateContracteManage.instance.serialice(key, dto),
                    contentType);
            if (response != null && response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                return UpdateContracteManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSException(Arrays.asList(HTTPUtils.client.readResponse(response)));
            }
        } catch (GosConnectionException e) {
            throw new GSException(e, Arrays.asList("Update Contracte: Error al conectar con Sage"));
        }
    }

    private String addContracte(SClienteDTO dto) throws GSException {
        try {
            HttpResponse response = HTTPUtils.client.send(METHOD.POST, headers(), urlService, AddContracteManage.instance.serialice(key, dto),
                    contentType);
            if (response != null && response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                return AddContracteManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSException(Arrays.asList(HTTPUtils.client.readResponse(response)));
            }
        } catch (GosConnectionException e) {
            throw new GSException(e, Arrays.asList("Add Contracte: Error al conectar con Sage"));
        }
    }

    private String updateClient(SClienteDTO dto) throws GSException {
        try {
            HttpResponse response = HTTPUtils.client.send(METHOD.POST, headers(), urlService, UpdateClientManage.instance.serialice(key, dto),
                    contentType);
            if (response != null && response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                return UpdateClientManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSException(Arrays.asList(HTTPUtils.client.readResponse(response)));
            }
        } catch (GosConnectionException e) {
            throw new GSException(e, Arrays.asList("Update Client: Error al conectar con Sage"));
        }
    }

    private String addClient(SClienteDTO dto) throws GSException {
        try {
            HttpResponse response = HTTPUtils.client.send(METHOD.POST, headers(), urlService, AddClientManage.instance.serialice(key, dto, societat),
                    contentType);
            if (response != null && response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                return AddClientManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSException(Arrays.asList(HTTPUtils.client.readResponse(response)));
            }
        } catch (GosConnectionException e) {
            throw new GSException(e, Arrays.asList("AddClient: Error al conectar con Sage"));
        }
    }

    private String getClientSage(String url, String key, String nif) throws GSException {
        try {
            HttpResponse response = HTTPUtils.client.send(METHOD.POST, headers(), url, GetClientSageManage.instance.serialice(key, nif, null, null),
                    contentType);
            if (response != null && response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                return GetClientSageManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSException(Arrays.asList(HTTPUtils.client.readResponse(response)));
            }
        } catch (GosConnectionException e) {
            throw new GSException(e, Arrays.asList("Client Sage: Error al conectar con Sage"));
        }
    }

    private List<ImpagoDTO> getFacturasImpagadas() throws GSException {
        try {
            HttpResponse response = HTTPUtils.client.send(METHOD.POST, headers(), urlService, GetImpagatsManage.instance.serialice(key), contentType);
            if (response != null && response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                return GetImpagatsManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSException(Arrays.asList(HTTPUtils.client.readResponse(response)));
            }
        } catch (GosConnectionException e) {
            throw new GSException(e, Arrays.asList("Get Impagats: Error al conectar con Sage"));
        }
    }

    private String updateVenciment(ImpagoDTO dto) throws GSException {
        try {
            HttpResponse response = HTTPUtils.client.send(METHOD.POST, headers(), urlService,
                    UpdateVencimentManage.instance.serialice(key, user, dto), contentType);
            if (response != null && response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
                return UpdateVencimentManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSException(Arrays.asList(HTTPUtils.client.readResponse(response)));
            }
        } catch (GosConnectionException e) {
            throw new GSException(e, Arrays.asList("Update Venciment: Error al conectar con Sage"));
        }
    }

    private void persistirMandato(SClienteDTO dto) throws GSException {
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

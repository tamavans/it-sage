package es.gossan.sage;

import java.util.List;

import es.gossan.sage.dto.ImpagoDTO;
import es.gossan.sage.dto.SClienteDTO;
import es.gossan.sage.dto.SFacturaDTO;
import es.gossan.sage.dto.SageKey;
import es.gossan.sage.exceptions.GSBusinessException;
import es.gossan.sage.exceptions.GSRuleException;

// Referenced classes of package es.gossan.sage:
//            GSException

public interface GSContext {

    void crearCliente(SClienteDTO sclientedto) throws GSBusinessException, GSRuleException;

    void actualizarCliente(SClienteDTO sclientedto) throws GSBusinessException, GSRuleException;

    List<SFacturaDTO> obtenerFacturas(SClienteDTO sclientedto) throws GSBusinessException;

    List<ImpagoDTO> obtenerImpagos() throws GSBusinessException;

    void actualizarImpagos(ImpagoDTO dto) throws GSBusinessException;

    SageKey getKey(String url, String userKey) throws GSBusinessException;

    int getStatusFactures(String factura) throws GSBusinessException;

    int pagarFactura(String factura, String banc) throws GSBusinessException;
}

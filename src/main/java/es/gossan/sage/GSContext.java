package es.gossan.sage;

import java.util.List;

import es.gossan.sage.dto.ImpagoDTO;
import es.gossan.sage.dto.SClienteDTO;
import es.gossan.sage.dto.SFacturaDTO;
import es.gossan.sage.dto.SageKey;

// Referenced classes of package es.gossan.sage:
//            GSException

public interface GSContext {

    void crearCliente(SClienteDTO sclientedto) throws GSException;

    void actualizarCliente(SClienteDTO sclientedto) throws GSException;

    List<SFacturaDTO> obtenerFacturas(SClienteDTO sclientedto) throws GSException;

    List<ImpagoDTO> obtenerImpagos() throws GSException;

    void actualizarImpagos(ImpagoDTO dto) throws GSException;

    SageKey getKey(String url, String userKey) throws GSException;

    int getStatusFactures(String factura) throws GSException;

    int pagarFactura(String factura, String banc) throws GSException;
}

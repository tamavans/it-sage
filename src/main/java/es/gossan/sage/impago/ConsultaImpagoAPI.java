package es.gossan.sage.impago;

import java.util.Set;

import es.gossan.sage.exceptions.GSBusinessException;

public interface ConsultaImpagoAPI {
    Set<String> obtenerImpagosNew() throws GSBusinessException;
}

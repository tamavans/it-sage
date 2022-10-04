package es.gossan.sage.impago;

import java.util.Set;

import es.gossan.sage.GSException;

public interface ConsultaImpagoAPI {
    Set<String> obtenerImpagosNew() throws GSException;
}

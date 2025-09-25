package es.gossan.sage.impago;

import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.HttpHeaders;
import org.apache.hc.core5.http.HttpStatus;
import org.apache.hc.core5.http.Method;

import es.gossan.helpers.http.GosConnectionException;
import es.gossan.helpers.http.HTTPUtils;
import es.gossan.sage.exceptions.GSBusinessException;

public class ConsultaImpagoAPIImpl implements ConsultaImpagoAPI {

    private final ContentType contentType = ContentType.create("text/json", StandardCharsets.UTF_8);
    private String urlService;
    private String username;
    private String password;

    public ConsultaImpagoAPIImpl(String service, String username, String password) {
        this.urlService = service;
        this.username = username == null ? StringUtils.EMPTY : username;
        this.password = password == null ? StringUtils.EMPTY : password;
    }

    @Override
    public Set<String> obtenerImpagosNew() throws GSBusinessException {
        return getFacturasNewImpagadas();
    }

    private Set<String> getFacturasNewImpagadas() throws GSBusinessException {

        try {
            ClassicHttpResponse response = HTTPUtils.client.send(Method.GET, headers(), urlService, null, null);
            if (response != null && response.getCode() == HttpStatus.SC_OK) {
                return GetImpagatsNewManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSBusinessException(HTTPUtils.client.readResponse(response));
            }
        } catch (GosConnectionException e) {
            throw new GSBusinessException("Consulta Impagos: Error al conectar con Sage", e);
        }
    }

    private Map<String, String> headers() {
        Map<String, String> headers = new HashMap<>();
        headers.put(HttpHeaders.ACCEPT, contentType.toString());
        headers.putAll(HTTPUtils.client.headerHttpBasicAuth(username, password));
        return headers;
    }

}

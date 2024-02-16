package es.gossan.sage.impago;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.apache.hc.core5.http.ClassicHttpResponse;
import org.apache.hc.core5.http.ContentType;
import org.apache.hc.core5.http.HttpHeaders;
import org.apache.hc.core5.http.HttpStatus;
import org.apache.hc.core5.http.Method;

import es.gossan.sage.GSException;
import es.gossan.sage.utils.GosConnectionException;
import es.gossan.sage.utils.HTTPUtils;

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
    public Set<String> obtenerImpagosNew() throws GSException {
        return getFacturasNewImpagadas();
    }

    private Set<String> getFacturasNewImpagadas() throws GSException {

        try {
            ClassicHttpResponse response = HTTPUtils.client.send(Method.GET, headers(), urlService, null, null);
            if (response != null && response.getCode() == HttpStatus.SC_OK) {
                return GetImpagatsNewManage.instance.deserialize(HTTPUtils.client.readResponse(response));
            } else {
                throw new GSException(Arrays.asList(HTTPUtils.client.readResponse(response)));
            }
        } catch (GosConnectionException e) {
            throw new GSException(e, Arrays.asList("Consulta Impagos: Error al conectar con Sage"));
        }
    }

    private Map<String, String> headers() {
        Map<String, String> headers = new HashMap<>();
        headers.put(HttpHeaders.ACCEPT, contentType.toString());
        headers.put(HttpHeaders.AUTHORIZATION, HTTPUtils.client.getBasicAuthenticationHeader(username, password));
        return headers;
    }

}

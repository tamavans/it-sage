package es.gossan.sage.impago;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.apache.http.Consts;
import org.apache.http.HttpResponse;
import org.apache.http.HttpStatus;
import org.apache.http.entity.ContentType;

import es.gossan.sage.GSException;
import es.gossan.sage.utils.GosConnectionException;
import es.gossan.sage.utils.HTTPUtils;
import es.gossan.sage.utils.HTTPUtils.METHOD;

public class ConsultaImpagoAPIImpl implements ConsultaImpagoAPI {

    private final ContentType contentType = ContentType.create("text/json", Consts.UTF_8);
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
            HttpResponse response = HTTPUtils.client.send(METHOD.GET, headers(), urlService, null, null);
            if (response != null && response.getStatusLine().getStatusCode() == HttpStatus.SC_OK) {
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
        headers.put("Accept", contentType.toString());
        headers.put(HTTPUtils.AUTH_HEADER.Authorization.name(), HTTPUtils.client.getBasicAuthenticationHeader(username, password));
        return headers;
    }

}

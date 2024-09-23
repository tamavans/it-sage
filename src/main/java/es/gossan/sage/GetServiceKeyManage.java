package es.gossan.sage;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathFactory;

import org.slf4j.Logger; import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;

/**
 * Clase que nos devuelve la clave de acceso para llamar a la consulta de impago de sage y realizar el pago de una factura.
 * 
 * @author jmsanchez
 *
 */
public enum GetServiceKeyManage {

    instance;

    private Logger logger = LoggerFactory.getLogger(GetServiceKeyManage.class);

    public String serialize(String keyClient) {
        StringBuilder sbuild = new StringBuilder();
        sbuild.append("<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"> <SOAP-ENV:Header/> <SOAP-ENV:Body>")
                .append("<ns2:GetServiceKey xmlns:ns2=\"http://www.estabanell.cat/\"> <ns2:KeyClient>").append(keyClient).append("</ns2:KeyClient>")
                .append("</ns2:GetServiceKey>").append(" </SOAP-ENV:Body> </SOAP-ENV:Envelope>");

        String aux = sbuild.toString();
        logger.info(aux);
        return aux;
    }

    public String desSerialize(String xml) {
        if (xml == null || xml.trim().length() == 0)
            return null;
        logger.info(xml);

        String key = null;
        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
            XPath xPath = XPathFactory.newInstance().newXPath();

            key = xPath.compile("//Envelope/Body/GetServiceKeyResponse/GetServiceKeyResult").evaluate(doc);

        } catch (Exception e) {
            logger.error(e.getMessage(), e);
        }
        return key;
    }
}

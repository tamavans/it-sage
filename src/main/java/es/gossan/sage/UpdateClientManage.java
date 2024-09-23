package es.gossan.sage;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathFactory;

import org.slf4j.Logger; import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;

import es.gossan.sage.dto.SClienteDTO;

public enum UpdateClientManage {
    instance;
    private static final Logger logger = LoggerFactory.getLogger(UpdateClientManage.class);

    public String serialice(String key, SClienteDTO dto) {
        StringBuilder sbuild = new StringBuilder("<soap:Envelope  xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">");
        sbuild.append("<soap:Body> ");
        sbuild.append("<UpdateClient xmlns=\"http://www.estabanell.cat/\">");

        sbuild.append("<Key>").append(key).append("</Key>");

        sbuild.append("<ClientCodi>").append(dto.getBpcnum()).append("</ClientCodi>");
        sbuild.append("<NomClient>").append(UtilSage.instance.getName(dto)).append("</NomClient>");
        sbuild.append("<PaisCodi>").append(dto.getfPais()).append("</PaisCodi>");
        sbuild.append("<Idioma>").append(dto.getIdioma()).append("</Idioma>");
        sbuild.append("<DocumentTipus>").append(UtilSage.instance.getTipoDocumentoSage(dto)).append("</DocumentTipus>");
        sbuild.append("<Document>").append(dto.getIdentificador()).append("</Document>");

        sbuild.append("</UpdateClient> </soap:Body> </soap:Envelope>");
        return sbuild.toString();
    }

    public String deserialize(String xml) throws GSException {
        logger.info("RES: " + xml);
        if (xml != null && xml.trim().length() > 0) {
            try {
                DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
                DocumentBuilder db = dbf.newDocumentBuilder();
                Document doc = db.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
                XPath xPath = XPathFactory.newInstance().newXPath();
                try {
                    int estado = Integer.parseInt(xPath.compile("//UpdateClientResponse/ESIT_ResultSAGEX3/Codi").evaluate(doc));
                    if (estado == 0) {
                        return xPath.compile("//UpdateClientResponse/ESIT_ResultSAGEX3/Result").evaluate(doc);
                    } else {
                        throw new GSException(
                                Arrays.asList(xPath.compile("//UpdateClientResponse/ESIT_ResultSAGEX3/ErrorMessages/string").evaluate(doc)));
                    }
                } catch (Exception ex) {
                    logger.error(ex.getMessage(), ex);
                }

            } catch (Exception e) {
                logger.error(e.getMessage(), e);
            }
        }
        return null;
    }
}

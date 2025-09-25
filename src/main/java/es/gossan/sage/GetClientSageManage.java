package es.gossan.sage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathException;
import javax.xml.xpath.XPathFactory;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger; import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;

import es.gossan.sage.exceptions.GSBusinessException;

public enum GetClientSageManage {
    instance;

    private static final Logger logger = LoggerFactory.getLogger(GetClientSageManage.class);

    public String serialice(String key, String idFiscal, String tipoIdFiscal, String contrato) {
        StringBuilder sbuild = new StringBuilder("<soap:Envelope  xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">");
        sbuild.append("<soap:Body> ");
        sbuild.append("<GetClientSAGEX3  xmlns=\"http://www.estabanell.cat/\">");

        sbuild.append("<Key>").append(key).append("</Key>");
        sbuild.append("<NIF>").append(StringUtils.upperCase(idFiscal)).append("</NIF>");
        if (!StringUtils.isBlank(contrato))
            sbuild.append("<Contracte>").append(key).append("</Contracte>");
        if (!StringUtils.isBlank(tipoIdFiscal))
            sbuild.append("<DocumentTipus>").append(key).append("</DocumentTipus>");
        sbuild.append("</GetClientSAGEX3> </soap:Body> </soap:Envelope>");
        return sbuild.toString();
    }

    public String deserialize(String xml) throws GSBusinessException {
        logger.info("RES: " + xml);
        if (xml != null && xml.trim().length() > 0) {
            try {
                DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
                DocumentBuilder db = dbf.newDocumentBuilder();
                Document doc = db.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
                XPath xPath = XPathFactory.newInstance().newXPath();
                int estado = Integer.parseInt(xPath.compile("//GetClientSAGEX3Response/ESIT_ResultSAGEX3/Codi").evaluate(doc));
                if (estado == 0) {
                    return xPath.compile("//GetClientSAGEX3Response/ESIT_ResultSAGEX3/Result").evaluate(doc);
                }
            } catch (SAXException | IOException | XPathException | ParserConfigurationException e) {
                logger.error(e.getMessage(), e);
            }
        }
        return null;
    }
}
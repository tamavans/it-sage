package es.gossan.sage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathException;
import javax.xml.xpath.XPathFactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;

import es.gossan.sage.dto.SMandatoDTO;
import es.gossan.sage.exceptions.GSBusinessException;

public enum AddDomContracteManage {
    instance;

    private static final Logger logger = LoggerFactory.getLogger(AddDomContracteManage.class);

    public String serialice(String key, SMandatoDTO mandato, String societat) {
        StringBuilder sbuild = new StringBuilder("<soap:Envelope  xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">");
        sbuild.append("<soap:Body> ");
        sbuild.append("<AddDomContracte  xmlns=\"http://www.estabanell.cat/\">");

        sbuild.append("<Key>").append(key).append("</Key>");

        sbuild.append("<ClientCodi>").append(mandato.getBpcNum()).append("</ClientCodi>");
        sbuild.append("<Societat>").append(societat).append("</Societat>");
        sbuild.append("<Contracte>").append(mandato.getContrato()).append("</Contracte>");

        sbuild.append("<ESIT_DadesBancSAGEX3>");
        sbuild.append("<Pais>").append(mandato.getPaisBank()).append("</Pais>");
        sbuild.append("<NumeroCCC>").append(mandato.getCcc()).append("</NumeroCCC>");
        sbuild.append("<Nom>").append(mandato.getNomBank()).append("</Nom>");
        sbuild.append("<BIC>").append(mandato.getBicCode()).append("</BIC>");

        sbuild.append("</ESIT_DadesBancSAGEX3>");

        sbuild.append("<DataSig>").append(new SimpleDateFormat("yyyyMMdd").format(mandato.getFechaFirmaContrato())).append("</DataSig>");
        sbuild.append("<Poblacio>").append(mandato.getLugarFirmaContrato()).append("</Poblacio>");
        sbuild.append("<ReferMandat>").append(mandato.getRefRemesa()).append("</ReferMandat>");

        sbuild.append("</AddDomContracte> </soap:Body> </soap:Envelope>");
        logger.info(sbuild.toString());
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
                int estado = Integer.parseInt(xPath.compile("//AddDomContracteResponse/ESIT_ResultSAGEX3/Codi").evaluate(doc));
                if (estado == 0) {
                    return xPath.compile("//AddDomContracteResponse/ESIT_ResultSAGEX3/Result").evaluate(doc);
                } else {
                    throw new GSBusinessException(xPath.compile("//AddDomContracteResponse/ESIT_ResultSAGEX3/ErrorMessages/string").evaluate(doc));
                }
            } catch (SAXException | IOException | XPathException | ParserConfigurationException e) {
                logger.error(e.getMessage(), e);
            }
        }
        return null;
    }
}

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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;

import es.gossan.sage.dto.SClienteDTO;
import es.gossan.sage.exceptions.GSBusinessException;

public enum AddContracteManage {
    instance;

    private static final Logger logger = LoggerFactory.getLogger(AddContracteManage.class);

    public String serialice(String key, SClienteDTO dto) {

        StringBuilder sbuild = new StringBuilder("<soap:Envelope  xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">");
        sbuild.append("<soap:Body> ");
        sbuild.append("<AddContracte  xmlns=\"http://www.estabanell.cat/\">");

        sbuild.append("<Key>").append(key).append("</Key>");

        sbuild.append("<ClientCodi>").append(dto.getBpcnum()).append("</ClientCodi>");
        // Contrato
        sbuild.append("<Contracte>");

        // Contrato E
        sbuild.append("<ESIT_ContracteSAGEX3>");
        sbuild.append("<Contracte>").append(UtilSage.instance.getCodDireccion(dto, "E")).append("</Contracte>");
        sbuild.append("<Titular>").append(UtilSage.instance.getName(dto)).append("</Titular>");
        sbuild.append("<Direccio>").append(dto.getfCalle()).append("</Direccio>");
        sbuild.append("<CodiPostal>").append(dto.getfCPostal()).append("</CodiPostal>");
        sbuild.append("<Ciutat>").append(dto.getfLocalidad()).append("</Ciutat>");
        sbuild.append("<Provincia>").append(dto.getfProvincia()).append("</Provincia>");
        sbuild.append("<Pais>").append(dto.getfPais()).append("</Pais>");
        if (!StringUtils.isBlank(dto.getTelf1()))
            sbuild.append("<Telefon>").append(dto.getTelf1()).append("</Telefon>");
        else if (!StringUtils.isBlank(dto.getTelf2()))
            sbuild.append("<Telefon>").append(dto.getTelf2()).append("</Telefon>");
        if (!StringUtils.isBlank(dto.getMail()))
            sbuild.append("<Email>").append(dto.getMail()).append("</Email>");
        sbuild.append("</ESIT_ContracteSAGEX3>");

        // contratod S
        sbuild.append("<ESIT_ContracteSAGEX3>");
        sbuild.append("<Contracte>").append(UtilSage.instance.getCodDireccion(dto, "S")).append("</Contracte>");
        sbuild.append("<Titular>").append(UtilSage.instance.getName(dto)).append("</Titular>");
        sbuild.append("<Direccio>").append(dto.getiCalle()).append("</Direccio>");
        sbuild.append("<CodiPostal>").append(dto.getiCPostal()).append("</CodiPostal>");
        sbuild.append("<Ciutat>").append(dto.getiLocalidad()).append("</Ciutat>");
        sbuild.append("<Provincia>").append(dto.getiProvincia()).append("</Provincia>");
        sbuild.append("<Pais>").append(dto.getiPais()).append("</Pais>");
        if (!StringUtils.isBlank(dto.getTelf1()))
            sbuild.append("<Telefon>").append(dto.getTelf1()).append("</Telefon>");
        else if (!StringUtils.isBlank(dto.getTelf2()))
            sbuild.append("<Telefon>").append(dto.getTelf2()).append("</Telefon>");
        if (!StringUtils.isBlank(dto.getMail()))
            sbuild.append("<Email>").append(dto.getMail()).append("</Email>");
        sbuild.append("</ESIT_ContracteSAGEX3>");

        sbuild.append("</Contracte>");
        // Fin contrato

        sbuild.append("<CondicioPagament>").append("DOM15").append("</CondicioPagament>");
        // Mensual
        sbuild.append("<PeriodicitatContracte>").append("1").append("</PeriodicitatContracte>");
        sbuild.append("<CNAE>").append("9810").append("</CNAE>");

        sbuild.append("</AddContracte> </soap:Body> </soap:Envelope>");
        logger.info("REQUEST: " + sbuild.toString());
        return sbuild.toString();
    }

    public String deserialize(String xml) throws GSBusinessException {
        logger.info("RESPONSE: " + xml);
        if (xml != null && xml.trim().length() > 0) {
            try {
                DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
                DocumentBuilder db = dbf.newDocumentBuilder();
                Document doc = db.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
                XPath xPath = XPathFactory.newInstance().newXPath();
                int estado = Integer.parseInt(xPath.compile("//AddContracteResponse/ESIT_ResultSAGEX3/Codi").evaluate(doc));
                if (estado == 0) {
                    return xPath.compile("//AddContracteResponse/ESIT_ResultSAGEX3/Result").evaluate(doc);
                } else {
                    throw new GSBusinessException(xPath.compile("//AddContracteResponse/ESIT_ResultSAGEX3/ErrorMessages/string").evaluate(doc));
                }
            } catch (SAXException | IOException | XPathException | ParserConfigurationException e) {
                logger.error(e.getMessage(), e);
            }
        }
        return null;
    }
}

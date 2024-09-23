package es.gossan.sage;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathFactory;

import org.slf4j.Logger; import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;

public enum GetFacturesManage {
    instance;

    private static final Logger logger = LoggerFactory.getLogger(GetFacturesManage.class);

    public String serialice(String key, String factura, String societat) {
        StringBuilder sbuild = new StringBuilder(
                "<SOAP-ENV:Envelope xmlns:SOAP-ENV=\"http://schemas.xmlsoap.org/soap/envelope/\"> <SOAP-ENV:Header/> <SOAP-ENV:Body> ");
        sbuild.append("<ns2:GetFactures xmlns:ns2=\"http://www.estabanell.cat/\"> ");

        sbuild.append("<ns2:Key>").append(key).append("</ns2:Key>");
        sbuild.append("<ns2:Pagina>1</ns2:Pagina> <ns2:RegitresPagina>1</ns2:RegitresPagina> <ns2:Pagina>1</ns2:Pagina>");
        sbuild.append("<ns2:NumeroFactura>").append(factura).append("</ns2:NumeroFactura> ");
        sbuild.append("<ns2:Societat>").append(societat).append("</ns2:Societat> </ns2:GetFactures> </SOAP-ENV:Body> </SOAP-ENV:Envelope>");
        logger.info(sbuild.toString());
        return sbuild.toString();
    }

    public int deserialize(String xml) {
        int estado = -1;
        logger.info("RES: " + xml);
        if (xml == null || xml.trim().length() == 0)
            estado = -1;

        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
            XPath xPath = XPathFactory.newInstance().newXPath();
            try {
                estado = Integer.parseInt(xPath.compile("//GetFacturesResponse/ESIT_ResultSAGEX3/Codi").evaluate(doc));
                if (estado == 0) {
                    return Integer.parseInt(
                            xPath.compile("//GetFacturesResponse/ESIT_ResultSAGEX3/Result/FacturesSAGEX3/ESIT_FacturaSAGEX3/Estat").evaluate(doc));
                }
            } catch (Exception ex) {
                logger.error(ex.getMessage(), ex);
                return -1;
            }

        } catch (Exception e) {
            logger.error(e.getMessage(), e);
        }
        return -1;
    }
}

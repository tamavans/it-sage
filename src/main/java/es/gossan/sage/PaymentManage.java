package es.gossan.sage;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathFactory;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger; import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;

public enum PaymentManage {
    instance;

    private static final Logger logger = LoggerFactory.getLogger(PaymentManage.class);

    public String serialice(String key, String factura, String banc) {
        StringBuilder sbuild = new StringBuilder(
                "<soapenv:Envelope xmlns:soapenv=\"http://schemas.xmlsoap.org/soap/envelope/\" xmlns:est=\"http://www.estabanell.cat/\"> <soapenv:Header/> <soapenv:Body> <est:AddPagament>");

        sbuild.append("<est:Key>").append(key).append("</est:Key>");
        sbuild.append("<est:Numero>").append(factura).append("</est:Numero>");
        sbuild.append("<est:Fraccio>").append("1").append("</est:Fraccio>");
        sbuild.append("<est:Serie>").append("TT").append("</est:Serie>");
        sbuild.append("<est:PagamentData>").append(new SimpleDateFormat("yyyyMMdd").format(new Date())).append("</est:PagamentData>");
        sbuild.append("<est:TipusPagament>CTAV</est:TipusPagament>");
        sbuild.append("<est:Usuari>GOS</est:Usuari>");

        if (StringUtils.isNotBlank(banc))
            sbuild.append("<est:Banc>").append(banc).append("</est:Banc>");

        sbuild.append("</est:AddPagament> </soapenv:Body> </soapenv:Envelope>");
        System.out.println("SER: " + sbuild.toString());
        return sbuild.toString();
    }

    public int deserialize(String xml) {
        int estado = -1;
        System.out.println("RES: " + xml);
        logger.info("RES: " + xml);
        if (xml == null || xml.trim().length() == 0)
            estado = -1;

        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
            XPath xPath = XPathFactory.newInstance().newXPath();
            try {
                estado = Integer.parseInt(xPath.compile("//AddPagamentResponse/ESIT_ResultSAGEX3/Codi").evaluate(doc));
                // if (estado != 0) { // ERROR DETAIL
                // estado = Integer.parseInt(xPath.compile("//AddPagamentResponse/ESIT_ResultSAGEX3/ErrorMessages/string").evaluate(doc));
                // }
            } catch (Exception ex) {
                logger.error(ex.getMessage(), ex);
                return -1;
            }

        } catch (Exception e) {
            logger.error(e.getMessage(), e);
        }
        return estado;
    }
}

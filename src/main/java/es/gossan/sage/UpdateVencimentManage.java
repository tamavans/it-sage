package es.gossan.sage;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathFactory;

import org.slf4j.Logger; import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;

import es.gossan.sage.dto.ImpagoDTO;

public enum UpdateVencimentManage {
    instance;
    private static final Logger logger = LoggerFactory.getLogger(UpdateVencimentManage.class);

    public String serialice(String key, String user, ImpagoDTO dto) {
        StringBuilder sbuild = new StringBuilder("<soap:Envelope  xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">");
        sbuild.append("<soap:Body> ");
        sbuild.append("<UpdateVenciment xmlns=\"http://www.estabanell.cat/\">");

        sbuild.append("<Key>").append(key).append("</Key>");
        sbuild.append("<Numero>").append(dto.getNumFactura()).append("</Numero>");
        // sbuild.append("<Fraccio>").append("1").append("</Fraccio>");
        // sbuild.append("<LineaApuntComptable>").append("0").append("</LineaApuntComptable>");
        // sbuild.append("<DataLimitPagament>").append(dto.getDataLimitPagament()).append("</DataLimitPagament>");
        sbuild.append("<EstatEstabanell>").append(dto.getEstado()).append("</EstatEstabanell>");
        sbuild.append("<TipusEstabanell>").append(dto.getTipoFactura()).append("</TipusEstabanell>");
        // sbuild.append("<Contracte>").append(key).append("</Contracte>");
        sbuild.append("<OrdreTreballCodi>").append(dto.getNumIncidencia()).append("</OrdreTreballCodi>");
        sbuild.append("<Nivel1FUP>").append("1").append("</Nivel1FUP>");
        sbuild.append("<Usuari>").append(user).append("</Usuari>");

        sbuild.append("</UpdateVenciment> </soap:Body> </soap:Envelope>");
        return sbuild.toString();
    }

    public String deserialize(String xml) {
        logger.info("RES: " + xml);
        if (xml != null && xml.trim().length() > 0) {
            try {
                DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
                DocumentBuilder db = dbf.newDocumentBuilder();
                Document doc = db.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
                XPath xPath = XPathFactory.newInstance().newXPath();
                try {
                    int estado = Integer.parseInt(xPath.compile("//UpdateVencimentResponse/ESIT_ResultSAGEX3/Codi").evaluate(doc));
                    if (estado == 0) {
                        return xPath.compile("//UpdateVencimentResponse/ESIT_ResultSAGEX3/Result").evaluate(doc);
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

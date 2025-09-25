package es.gossan.sage;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathException;
import javax.xml.xpath.XPathFactory;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import es.gossan.sage.dto.ImpagoDTO;
import es.gossan.sage.exceptions.GSBusinessException;

public enum GetImpagatsManage {
    instance;

    private static final Logger logger = LoggerFactory.getLogger(GetImpagatsManage.class);

    public String serialice(String key) {
        StringBuilder sbuild = new StringBuilder("<soap:Envelope  xmlns:soap=\"http://schemas.xmlsoap.org/soap/envelope/\">");
        sbuild.append("<soap:Body> ");
        sbuild.append("<GetImpagatsEPHOS xmlns=\"http://www.estabanell.cat/\">");
        sbuild.append("<Key>").append(key).append("</Key>");
        sbuild.append("</GetImpagatsEPHOS> </soap:Body> </soap:Envelope>");
        return sbuild.toString();
    }

    public List<ImpagoDTO> deserialize(String xml) throws GSBusinessException {
        logger.info("RES: " + xml);

        if (xml == null || xml.trim().length() == 0)
            return null;

        List<ImpagoDTO> list = new ArrayList<>();
        ImpagoDTO impago = null;

        try {
            DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(new ByteArrayInputStream(xml.getBytes(StandardCharsets.UTF_8)));
            XPath xPath = XPathFactory.newInstance().newXPath();

            int estado = Integer.parseInt(xPath.compile("//GetImpagatsEPHOSResponse/ESIT_ResultSAGEX3/Codi").evaluate(doc));
            if (estado == 0) {
                NodeList nodeList = (NodeList) xPath.compile("//GetImpagatsEPHOSResponse/ESIT_ResultSAGEX3/Result/ESIT_ImpagatListEPHOS/ESIT_Impagat")
                        .evaluate(doc, XPathConstants.NODESET);
                Node node = null;
                String amtCUR = "";
                String payCUR = "";
                for (int i = 0, max = nodeList.getLength(); i < max; i++) {
                    node = nodeList.item(i);
                    impago = new ImpagoDTO();
                    // TYP, NUM, LIG, DUDLIG identifiquen únicament un venciment, en gossan sólo tenemos num_factura.
                    impago.setTipoFactura(xPath.compile("./Tipo").evaluate(node));
                    impago.setNumFactura(xPath.compile("./NumeroFactura").evaluate(node));
                    impago.setEstado(xPath.compile("./Estat").evaluate(node));
                    impago.setNumLinea(xPath.compile("./NumLinea").evaluate(node));
                    impago.setNumVencLinea(xPath.compile("./Vencimiento").evaluate(node));
                    impago.setDataLimitPagament(xPath.compile("./Vencimiento").evaluate(node));
                    amtCUR = xPath.compile("./Import").evaluate(node);
                    payCUR = xPath.compile("./Pagat").evaluate(node);
                    impago.setCobro(amtCUR.equalsIgnoreCase(payCUR));

                    list.add(impago);

                    amtCUR = payCUR = "";
                }
            } else {
                throw new GSBusinessException(xPath.compile("//GetImpagatsEPHOSResponse/ESIT_ResultSAGEX3/ErrorMessages/string").evaluate(doc));
            }
        } catch (SAXException | IOException | XPathException | ParserConfigurationException e) {
            logger.error(e.getMessage(), e);
        }

        return list;
    }
}

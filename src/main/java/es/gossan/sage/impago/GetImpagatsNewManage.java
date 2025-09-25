package es.gossan.sage.impago;

import java.io.IOException;
import java.util.HashSet;
import java.util.Set;

import org.slf4j.Logger; import org.slf4j.LoggerFactory;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import es.gossan.sage.exceptions.GSBusinessException;

public enum GetImpagatsNewManage {
    instance;

    private static final String NUM = "NUM";
    private static final String RESOURCES = "$resources";

    private static final Logger logger = LoggerFactory.getLogger(GetImpagatsNewManage.class);

    public Set<String> deserialize(String content) throws GSBusinessException {
        logger.info("RES: " + content);

        if (content == null || content.trim().length() == 0)
            return null;

        Set<String> list = new HashSet<>();
        ObjectMapper om = new ObjectMapper();
        try {
            JsonNode jsonNode = om.readTree(content);
            if (jsonNode.has(RESOURCES) && jsonNode.get(RESOURCES).isArray()) {
                jsonNode = jsonNode.get(RESOURCES);

                for (JsonNode item : jsonNode) {
                    if (item.has(NUM) && item.get(NUM).isValueNode()) {
                        list.add(item.get(NUM).textValue());
                    }
                }
            }
        } catch (IOException e) {
            logger.error(e.getMessage(), e);
        }

        return list;
    }
}

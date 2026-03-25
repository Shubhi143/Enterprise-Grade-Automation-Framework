package com.company.common.data;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.File;
import java.util.Map;

public class JsonDataLoader {
    public static Map<String, Object> load(String filePath) {
        try {
            return new ObjectMapper().readValue(new File(filePath), Map.class);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
} 
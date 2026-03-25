package com.company.common.utils;

import io.restassured.response.Response;
import org.everit.json.schema.Schema;
import org.everit.json.schema.loader.SchemaLoader;
import org.json.JSONObject;
import org.json.JSONTokener;

import java.io.InputStream;

public class SchemaValidator {
    public static void validate(Response response, String schemaResourcePath) {
        try (InputStream inputStream = Thread.currentThread().getContextClassLoader().getResourceAsStream(schemaResourcePath)) {
            if (inputStream == null) {
                throw new RuntimeException("Schema file not found: " + schemaResourcePath);
            }
            JSONObject rawSchema = new JSONObject(new JSONTokener(inputStream));
            Schema schema = SchemaLoader.load(rawSchema);
            schema.validate(new JSONObject(response.getBody().asString()));
        } catch (Exception e) {
            throw new AssertionError("Schema validation failed: " + e.getMessage(), e);
        }
    }
} 
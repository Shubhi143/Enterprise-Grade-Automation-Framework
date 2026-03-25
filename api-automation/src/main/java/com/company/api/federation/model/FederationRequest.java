package com.company.api.federation.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class FederationRequest {
    @JsonProperty("primaryIds")
    private List<PrimaryId> primaryIds;

    public List<PrimaryId> getPrimaryIds() {
        return primaryIds;
    }

    public void setPrimaryIds(List<PrimaryId> primaryIds) {
        this.primaryIds = primaryIds;
    }

    public static class PrimaryId {
        @JsonProperty("id")
        private String id;
        @JsonProperty("type")
        private String type;
        @JsonProperty("customAttributes")
        private Map<String, String> customAttributes;

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }
        public String getType() { return type; }
        public void setType(String type) { this.type = type; }
        public Map<String, String> getCustomAttributes() { return customAttributes; }
        public void setCustomAttributes(Map<String, String> customAttributes) { this.customAttributes = customAttributes; }
    }
} 
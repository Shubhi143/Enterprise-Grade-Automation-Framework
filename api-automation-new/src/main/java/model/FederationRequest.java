package model;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class FederationRequest {
    private List<PrimaryId> primaryIds;
    private String source;
    private String clientName;
    private String version;
    private Map<String, Object> metadata;

    // Explicit getters in case Lombok is not working
    public List<PrimaryId> getPrimaryIds() {
        return primaryIds;
    }

    public String getSource() {
        return source;
    }

    public String getClientName() {
        return clientName;
    }

    public String getVersion() {
        return version;
    }

    public Map<String, Object> getMetadata() {
        return metadata;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class PrimaryId {
        private String id;
        private String type;
        private Map<String, Object> customAttributes;
        private String status;
        private String createdDate;
        private String updatedDate;

        // Explicit getters in case Lombok is not working
        public String getId() {
            return id;
        }

        public String getType() {
            return type;
        }

        public Map<String, Object> getCustomAttributes() {
            return customAttributes;
        }

        public String getStatus() {
            return status;
        }

        public String getCreatedDate() {
            return createdDate;
        }

        public String getUpdatedDate() {
            return updatedDate;
        }
    }
} 
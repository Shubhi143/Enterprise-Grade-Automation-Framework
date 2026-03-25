package model;

import lombok.Data;
import lombok.Builder;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Map;
import java.io.InputStream;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FederationResponse {
    private RuleEngineData ruleEngineData;
    private UserData userData;

    // Explicit getters in case Lombok is not working
    public RuleEngineData getRuleEngineData() {
        return ruleEngineData;
    }

    public UserData getUserData() {
        return userData;
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class RuleEngineData {
        private List<Profile> profiles;

        // Explicit getter in case Lombok is not working
        public List<Profile> getProfiles() {
            return profiles;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class UserData {
        private List<Profile> profiles;

        // Explicit getter in case Lombok is not working
        public List<Profile> getProfiles() {
            return profiles;
        }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class Profile {
        // Basic identification fields
        private Integer aon;
        private Boolean isAirtelService;
        private String e_learner;
        private String circle_id;
        private String added_ac_flg;
        private String gender;
        private String b_pln;
        private String affluent;
        private String act_date;
        private String l_b_pln;
        private String is_mapp;
        private String cust_type;
        private String si;
        private String restrs;
        private String ott_audi;
        private String dlvry_exec;
        private String fname;
        private String og_b_d;
        private String b_exp_d;
        private String si_lob;
        private String fst_tag;
        private String rtn;
        private String cust_seg;
        private String dev_4g_capable;
        private String si_sts;
        private String imei;
        private String circle;
        
        // Static Engine data
        private StaticEngine staticEngine;
        
    //     // Legacy fields for backward compatibility
    //     private String id;
    //     private String type;
    //     private String nba;
    //     private String device;
    //     private Map<String, Object> customAttributes;
     }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    @JsonInclude(JsonInclude.Include.NON_NULL)
    public static class StaticEngine {
        // These are the static engine attributes from your response
        private Integer CL_15736011271054233;
        private Integer CL_12003531442979494;
        private Integer CL_15722178175524673;
        private Integer CL_11151417226433196;
        private Integer CL_13031311567875947;
        private Integer CL_16088833253892858;
        private Integer CL_11498240782031659;
        private Integer CL_11840645645169548;
        private Integer CL_12623355607319228;
        private Integer CL_20577270183434368;
        private Integer CL_23945093048346389;
        private Integer CL_7767112141479236;
        private Integer CL_16151516253119535;
        private Integer CL_7766373030439137;
        private Integer CL_24022930898143819;
        private Integer CL_9592257239023631;
        private Integer CL_15720007086088399;
        private Integer CL_15731926391769010;
        private Integer CL_27485411352622738;
        private Integer CL_16100687408654074;
        private Integer CL_16151363842427428;
        private Integer CL_11154274806893321;
        
        // Generic map for any additional static engine attributes
        private Map<String, Object> additionalAttributes;
    }
} 
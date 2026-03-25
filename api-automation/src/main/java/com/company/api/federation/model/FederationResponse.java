package com.company.api.federation.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import java.util.Map;

public class FederationResponse {
    @JsonProperty("ruleEngineData")
    private RuleEngineData ruleEngineData;
    @JsonProperty("userData")
    private UserData userData;
    @JsonProperty("staticEngine")
    private Map<String, Object> staticEngine;

    public RuleEngineData getRuleEngineData() { return ruleEngineData; }
    public void setRuleEngineData(RuleEngineData ruleEngineData) { this.ruleEngineData = ruleEngineData; }
    public UserData getUserData() { return userData; }
    public void setUserData(UserData userData) { this.userData = userData; }
    public Map<String, Object> getStaticEngine() { return staticEngine; }
    public void setStaticEngine(Map<String, Object> staticEngine) { this.staticEngine = staticEngine; }

    public static class RuleEngineData {
        @JsonProperty("profiles")
        private List<Profile> profiles;
        public List<Profile> getProfiles() { return profiles; }
        public void setProfiles(List<Profile> profiles) { this.profiles = profiles; }
    }

    public static class UserData {
        @JsonProperty("profiles")
        private List<Profile> profiles;
        public List<Profile> getProfiles() { return profiles; }
        public void setProfiles(List<Profile> profiles) { this.profiles = profiles; }
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Profile {
        @JsonProperty("circle")
        private String circle;
        @JsonProperty("gender")
        private String gender;
        @JsonProperty("name")
        private String name;
        @JsonProperty("si")
        private String si;
        @JsonProperty("rtn")
        private String rtn;
        @JsonProperty("nba")
        private String nba;
        @JsonProperty("cust_seg")
        private String custSeg;
        @JsonProperty("device")
        private String device;
        @JsonProperty("imei")
        private String imei;
        // Add other fields as needed
        public String getCircle() { return circle; }
        public void setCircle(String circle) { this.circle = circle; }
        public String getGender() { return gender; }
        public void setGender(String gender) { this.gender = gender; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public String getSi() { return si; }
        public void setSi(String si) { this.si = si; }
        public String getRtn() { return rtn; }
        public void setRtn(String rtn) { this.rtn = rtn; }
        public String getNba() { return nba; }
        public void setNba(String nba) { this.nba = nba; }
        public String getCustSeg() { return custSeg; }
        public void setCustSeg(String custSeg) { this.custSeg = custSeg; }
        public String getDevice() { return device; }
        public void setDevice(String device) { this.device = device; }
        public String getImei() { return imei; }
        public void setImei(String imei) { this.imei = imei; }
    }
} 
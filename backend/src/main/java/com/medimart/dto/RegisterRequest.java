package com.medimart.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class RegisterRequest {
    @JsonProperty("cFullname")
    private String cFullname;
    
    @JsonProperty("cLoginId")
    private String cLoginId;
    
    @JsonProperty("cPassword")
    private String cPassword;
    
    @JsonProperty("cContact")
    private String cContact;
    
    @JsonProperty("cEmail")
    private String cEmail;
    
    @JsonProperty("cAddress")
    private String cAddress;
    
    @JsonProperty("cGender")
    private String cGender;
}

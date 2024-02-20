package com.ba.fingerprint.scannerservice.model;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
@Builder
@Data
public class ConfigBean implements Serializable {
    private String baseUrl;
    private String baseUrlForImageMatch;
    private Boolean enableImageMatch;
    private Boolean enableSignatureMatch;
}

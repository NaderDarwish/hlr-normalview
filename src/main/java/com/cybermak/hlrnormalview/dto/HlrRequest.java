package com.cybermak.hlrnormalview.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class HlrRequest {

    @NotBlank(message = "msisdn is required")
    @Pattern(regexp = "\\d{10,15}", message = "msisdn must be numeric and 10-15 digits")
    private String msisdn;

    public HlrRequest() {}

    public HlrRequest(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }
}

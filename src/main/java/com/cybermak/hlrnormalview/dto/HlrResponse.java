package com.cybermak.hlrnormalview.dto;

public class HlrResponse {
    private String msisdn;
    private String imsi;
    private String status;

    public HlrResponse() {
    }

    public HlrResponse(String msisdn, String imsi, String status) {
        this.msisdn = msisdn;
        this.imsi = imsi;
        this.status = status;
    }

    public String getMsisdn() {
        return msisdn;
    }

    public void setMsisdn(String msisdn) {
        this.msisdn = msisdn;
    }

    public String getImsi() {
        return imsi;
    }

    public void setImsi(String imsi) {
        this.imsi = imsi;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

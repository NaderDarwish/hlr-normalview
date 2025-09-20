package com.cybermak.hlrnormalview.soap;

import org.springframework.ws.client.core.WebServiceTemplate;
import org.springframework.ws.soap.security.wss4j2.Wss4jSecurityInterceptor;
import org.springframework.ws.soap.client.core.SoapActionCallback;
import org.springframework.stereotype.Component;

@Component
public class HlrSoapClient {

    private final WebServiceTemplate webServiceTemplate;

    public HlrSoapClient(WebServiceTemplate webServiceTemplate) {
        this.webServiceTemplate = webServiceTemplate;


        Wss4jSecurityInterceptor securityInterceptor = new Wss4jSecurityInterceptor();
        securityInterceptor.setSecurementActions("UsernameToken");
        securityInterceptor.setSecurementUsername("yourUsername");
        securityInterceptor.setSecurementPassword("yourPassword");
        securityInterceptor.setSecurementPasswordType("PasswordText");


        this.webServiceTemplate.setInterceptors(new org.springframework.ws.client.support.interceptor.ClientInterceptor[]{securityInterceptor});
    }

    public String getHlrInfo(String msisdn) {
        //  SOAP backend
        // Example:
        // HlrRequestSoap request = new HlrRequestSoap(msisdn);
        // return (HlrResponseSoap) webServiceTemplate.marshalSendAndReceive(request, new SoapActionCallback("http://hlr.example.com/GetHlrInfo"));
        return null; // placeholder
    }
}

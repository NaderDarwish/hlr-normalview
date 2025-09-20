# HLR Normal View REST API

This project exposes a REST API to fetch HLR information using a SOAP backend with WS-Security UsernameToken.

## 1. Build & Run

```bash
# Clean and run Spring Boot application
mvn clean spring-boot:run
Application runs on: http://localhost:8080



2. Configuration

application.yml:

hlr:
  soap:
    endpoint: http://localhost:8081/HLRMockService
        username: "testuser"
    password: "testpass"
server:
  port: 8080


3. SoapUI Mock Service

Open SoapUI → New SOAP Project.

Load hlr.wsdl.

Right-click getHlrInfo → Generate MockService.

Service name: HLRMockService

Port: 8081 (match hlr.soap.endpoint)

Mock response example:

<HlrResponseSoap>
    <msisdn>201234567890</msisdn>
    <imsi>123456789012345</imsi>
    <status>ACTIVE</status>
</HlrResponseSoap>




4. Postman Collection / cURL
POST Request

URL: http://localhost:8080/api/hlr/normal-view

Headers:

Content-Type: application/json
Authorization: <JWT_TOKEN>


Body:

{
  "msisdn": "201234567890"
}


Expected Response:

{
  "msisdn": "201234567890",
  "imsi": "123456789012345",
  "status": "ACTIVE"
}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cas20200630.models;

import com.aliyun.tea.*;

public class CreateClientCertificateWithCsrResponseBody extends TeaModel {
    /**
     * <p>The encrypted certificate ciphertext.</p>
     * 
     * <strong>example:</strong>
     * <p>userSeal=MHkCIEu94PQAahFWuFk%</p>
     * <hr>
     * <p>EtFw%2FkMMBjw8i5bFfSkV%2FIUrcOJD</p>
     */
    @NameInMap("CertKmcRep1")
    public String certKmcRep1;

    /**
     * <p>The encrypted certificate content.</p>
     * 
     * <strong>example:</strong>
     * <p>MIIDYDCCAwWgAwIBAgIU</p>
     * <hr>
     * <p>TmTk0CS3WNweqsjMEETyxd2pzU6DA</p>
     */
    @NameInMap("CertSignBufKmc")
    public String certSignBufKmc;

    /**
     * <p>The CA certificate chain.</p>
     * 
     * <strong>example:</strong>
     * <p>-----BEGIN CERTIFICATE-----\\n......\\n-----END CERTIFICATE-----\\n-----BEGIN CERTIFICATE-----\\n......\\n-----END CERTIFICATE-----\\n</p>
     */
    @NameInMap("CertificateChain")
    public String certificateChain;

    /**
     * <p>The unique identifier of the client certificate.</p>
     * 
     * <strong>example:</strong>
     * <p>200ae6bb538d538c70c01f81dcf2****</p>
     */
    @NameInMap("Identifier")
    public String identifier;

    /**
     * <p>The request ID. Alibaba Cloud generates a unique identifier for each API request. You can use this ID to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>31C66C7B-671A-4297-9187-2C4477247A74</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The certificate serial number.</p>
     * 
     * <strong>example:</strong>
     * <p>084bde9cd233f0ddae33adc438cfbbbd****</p>
     */
    @NameInMap("SerialNumber")
    public String serialNumber;

    /**
     * <p>The content of the client certificate.</p>
     * 
     * <strong>example:</strong>
     * <p>-----BEGIN CERTIFICATE-----\\n......\\n-----END CERTIFICATE-----</p>
     */
    @NameInMap("X509Certificate")
    public String x509Certificate;

    public static CreateClientCertificateWithCsrResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateClientCertificateWithCsrResponseBody self = new CreateClientCertificateWithCsrResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateClientCertificateWithCsrResponseBody setCertKmcRep1(String certKmcRep1) {
        this.certKmcRep1 = certKmcRep1;
        return this;
    }
    public String getCertKmcRep1() {
        return this.certKmcRep1;
    }

    public CreateClientCertificateWithCsrResponseBody setCertSignBufKmc(String certSignBufKmc) {
        this.certSignBufKmc = certSignBufKmc;
        return this;
    }
    public String getCertSignBufKmc() {
        return this.certSignBufKmc;
    }

    public CreateClientCertificateWithCsrResponseBody setCertificateChain(String certificateChain) {
        this.certificateChain = certificateChain;
        return this;
    }
    public String getCertificateChain() {
        return this.certificateChain;
    }

    public CreateClientCertificateWithCsrResponseBody setIdentifier(String identifier) {
        this.identifier = identifier;
        return this;
    }
    public String getIdentifier() {
        return this.identifier;
    }

    public CreateClientCertificateWithCsrResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateClientCertificateWithCsrResponseBody setSerialNumber(String serialNumber) {
        this.serialNumber = serialNumber;
        return this;
    }
    public String getSerialNumber() {
        return this.serialNumber;
    }

    public CreateClientCertificateWithCsrResponseBody setX509Certificate(String x509Certificate) {
        this.x509Certificate = x509Certificate;
        return this;
    }
    public String getX509Certificate() {
        return this.x509Certificate;
    }

}

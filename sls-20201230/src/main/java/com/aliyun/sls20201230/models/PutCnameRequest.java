// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class PutCnameRequest extends TeaModel {
    /**
     * <p>The HTTPS certificate configuration object. If this parameter is not passed, no certificate is managed for new bindings, and the original certificate configuration is retained for existing domain names.</p>
     */
    @NameInMap("certificateConfiguration")
    public PutCnameRequestCertificateConfiguration certificateConfiguration;

    /**
     * <p>The custom domain name to be bound or whose certificate configuration is to be updated. Only standard lowercase ASCII domain names are supported. Uppercase letters and trailing dots (<code>.</code>) are not supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>logs.example.com</p>
     */
    @NameInMap("domain")
    public String domain;

    public static PutCnameRequest build(java.util.Map<String, ?> map) throws Exception {
        PutCnameRequest self = new PutCnameRequest();
        return TeaModel.build(map, self);
    }

    public PutCnameRequest setCertificateConfiguration(PutCnameRequestCertificateConfiguration certificateConfiguration) {
        this.certificateConfiguration = certificateConfiguration;
        return this;
    }
    public PutCnameRequestCertificateConfiguration getCertificateConfiguration() {
        return this.certificateConfiguration;
    }

    public PutCnameRequest setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public static class PutCnameRequestCertificateConfiguration extends TeaModel {
        /**
         * <p>The unique identifier of the certificate in Alibaba Cloud Certificate Management Service. The certificate must belong to the Alibaba Cloud account where the target project resides. This parameter is mutually exclusive with <code>publicKey</code> and <code>privateKey</code>, and cannot be passed together with <code>deleteCertificate: true</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678-cn-hangzhou</p>
         */
        @NameInMap("certIdentifier")
        public String certIdentifier;

        /**
         * <p>Specifies whether to clear the managed certificate for the current domain name and disable HTTPS. Default value: <code>false</code>. If this parameter is set to <code>true</code>, you cannot pass <code>certIdentifier</code>, <code>publicKey</code>, or <code>privateKey</code> at the same time. Valid values:</p>
         * <ul>
         * <li><code>true</code>: Clears the managed certificate.</li>
         * <li><code>false</code>: Does not clear the managed certificate.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("deleteCertificate")
        public Boolean deleteCertificate;

        /**
         * <p>The PEM-encoded, password-free private key. The size must not exceed 20 KB. This parameter must be passed in pairs with <code>publicKey</code> and is mutually exclusive with <code>certIdentifier</code> and <code>deleteCertificate: true</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>-----BEGIN PRIVATE KEY-----\nMIIE...\n-----END PRIVATE KEY-----</p>
         */
        @NameInMap("privateKey")
        public String privateKey;

        /**
         * <p>The PEM-encoded public key certificate, which supports certificate chains. The size must not exceed 20 KB. This parameter must be passed in pairs with <code>privateKey</code> and is mutually exclusive with <code>certIdentifier</code> and <code>deleteCertificate: true</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>-----BEGIN CERTIFICATE-----\nMIIE...\n-----END CERTIFICATE-----</p>
         */
        @NameInMap("publicKey")
        public String publicKey;

        public static PutCnameRequestCertificateConfiguration build(java.util.Map<String, ?> map) throws Exception {
            PutCnameRequestCertificateConfiguration self = new PutCnameRequestCertificateConfiguration();
            return TeaModel.build(map, self);
        }

        public PutCnameRequestCertificateConfiguration setCertIdentifier(String certIdentifier) {
            this.certIdentifier = certIdentifier;
            return this;
        }
        public String getCertIdentifier() {
            return this.certIdentifier;
        }

        public PutCnameRequestCertificateConfiguration setDeleteCertificate(Boolean deleteCertificate) {
            this.deleteCertificate = deleteCertificate;
            return this;
        }
        public Boolean getDeleteCertificate() {
            return this.deleteCertificate;
        }

        public PutCnameRequestCertificateConfiguration setPrivateKey(String privateKey) {
            this.privateKey = privateKey;
            return this;
        }
        public String getPrivateKey() {
            return this.privateKey;
        }

        public PutCnameRequestCertificateConfiguration setPublicKey(String publicKey) {
            this.publicKey = publicKey;
            return this;
        }
        public String getPublicKey() {
            return this.publicKey;
        }

    }

}

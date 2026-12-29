// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cas20200407.models;

import com.aliyun.tea.*;

public class UploadUserCertificateRequest extends TeaModel {
    /**
     * <p>The content of the non-ShangMi (SM) certificate in PEM format.</p>
     * 
     * <strong>example:</strong>
     * <p>-----BEGIN CERTIFICATE----- MIIF...... -----END CERTIFICATE-----</p>
     */
    @NameInMap("Cert")
    public String cert;

    /**
     * <p>The client token that is used to ensure the idempotence of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>upload-cert-20261110-9b7c4d2e</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>Specifies whether to perform a dry run on this request. Valid values:</p>
     * <ul>
     * <li><p><strong>true</strong>: sends a check request and does not create an application load balancing instance. The check items include whether required parameters are specified, the request format, and service limits. If the check fails, the corresponding error is returned. If the check succeeds, the <code>DryRunOperation</code> error code is returned.</p>
     * </li>
     * <li><p><strong>false</strong> (default): sends a normal request. If the check succeeds, the HTTP 2xx status code is returned and the operation is directly performed.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("DryRun")
    public Boolean dryRun;

    /**
     * <p>The content of the ShangMi (SM) encryption certificate in PEM format. This field is ignored if Cert and Key are not empty.</p>
     * 
     * <strong>example:</strong>
     * <p>-----BEGIN CERTIFICATE-----
     * MIICDzCCA***
     * -----END CERTIFICATE-----</p>
     */
    @NameInMap("EncryptCert")
    public String encryptCert;

    /**
     * <p>The private key content of the ShangMi (SM) encryption certificate in PEM format. This field is ignored if Cert and Key are not empty.</p>
     * 
     * <strong>example:</strong>
     * <p>-----BEGIN EC PRIVATE KEY-----
     * MHcCAQEEI****
     * -----END EC PRIVATE KEY-----</p>
     */
    @NameInMap("EncryptPrivateKey")
    public String encryptPrivateKey;

    /**
     * <p>The identifier of the upload instance after certificate upload hosting is enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>cas-upload-566ecc695fe349829e29</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The private key content of the non-ShangMi (SM) certificate in PEM format.</p>
     * 
     * <strong>example:</strong>
     * <p>-----BEGIN CERTIFICATE-----
     * MIICDzCCAbagAw
     * -----END CERTIFICATE-----</p>
     */
    @NameInMap("Key")
    public String key;

    /**
     * <p>The custom certificate name. Maximum length: 63 characters. All character types are supported, including letters, digits, and underscores.</p>
     * <blockquote>
     * <p>The certificate name must be unique within the same account.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cert-1</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-ae****vty</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The content of the ShangMi (SM) signing certificate in PEM format. This field is ignored if Cert and Key are not empty.</p>
     * 
     * <strong>example:</strong>
     * <p>-----BEGIN CERTIFICATE-----
     * MIICDzCCAbagAw****
     * -----END CERTIFICATE-----</p>
     */
    @NameInMap("SignCert")
    public String signCert;

    /**
     * <p>The private key content of the ShangMi (SM) signing certificate in PEM format. This field is ignored if Cert and Key are not empty.</p>
     * 
     * <strong>example:</strong>
     * <p>-----BEGIN EC PRIVATE KEY-----
     * MHcCAQEEILR****
     * -----END EC PRIVATE KEY-----</p>
     */
    @NameInMap("SignPrivateKey")
    public String signPrivateKey;

    /**
     * <p>The list of tags.</p>
     */
    @NameInMap("Tags")
    public java.util.List<UploadUserCertificateRequestTags> tags;

    public static UploadUserCertificateRequest build(java.util.Map<String, ?> map) throws Exception {
        UploadUserCertificateRequest self = new UploadUserCertificateRequest();
        return TeaModel.build(map, self);
    }

    public UploadUserCertificateRequest setCert(String cert) {
        this.cert = cert;
        return this;
    }
    public String getCert() {
        return this.cert;
    }

    public UploadUserCertificateRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public UploadUserCertificateRequest setDryRun(Boolean dryRun) {
        this.dryRun = dryRun;
        return this;
    }
    public Boolean getDryRun() {
        return this.dryRun;
    }

    public UploadUserCertificateRequest setEncryptCert(String encryptCert) {
        this.encryptCert = encryptCert;
        return this;
    }
    public String getEncryptCert() {
        return this.encryptCert;
    }

    public UploadUserCertificateRequest setEncryptPrivateKey(String encryptPrivateKey) {
        this.encryptPrivateKey = encryptPrivateKey;
        return this;
    }
    public String getEncryptPrivateKey() {
        return this.encryptPrivateKey;
    }

    public UploadUserCertificateRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public UploadUserCertificateRequest setKey(String key) {
        this.key = key;
        return this;
    }
    public String getKey() {
        return this.key;
    }

    public UploadUserCertificateRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UploadUserCertificateRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public UploadUserCertificateRequest setSignCert(String signCert) {
        this.signCert = signCert;
        return this;
    }
    public String getSignCert() {
        return this.signCert;
    }

    public UploadUserCertificateRequest setSignPrivateKey(String signPrivateKey) {
        this.signPrivateKey = signPrivateKey;
        return this;
    }
    public String getSignPrivateKey() {
        return this.signPrivateKey;
    }

    public UploadUserCertificateRequest setTags(java.util.List<UploadUserCertificateRequestTags> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<UploadUserCertificateRequestTags> getTags() {
        return this.tags;
    }

    public static class UploadUserCertificateRequestTags extends TeaModel {
        /**
         * <p>The tag key.</p>
         * 
         * <strong>example:</strong>
         * <p>testKey</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Value")
        public String value;

        public static UploadUserCertificateRequestTags build(java.util.Map<String, ?> map) throws Exception {
            UploadUserCertificateRequestTags self = new UploadUserCertificateRequestTags();
            return TeaModel.build(map, self);
        }

        public UploadUserCertificateRequestTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public UploadUserCertificateRequestTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}

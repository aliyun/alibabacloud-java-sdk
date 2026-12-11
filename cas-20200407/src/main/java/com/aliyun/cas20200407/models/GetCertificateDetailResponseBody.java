// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cas20200407.models;

import com.aliyun.tea.*;

public class GetCertificateDetailResponseBody extends TeaModel {
    /**
     * <p>The certificate algorithm. Valid values:</p>
     * <ul>
     * <li><strong>RSA</strong>: the RSA algorithm.</li>
     * <li><strong>ECC</strong>: the ECC algorithm.</li>
     * <li><strong>SM2</strong>: the SM2 algorithm.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>RSA</p>
     */
    @NameInMap("Algorithm")
    public String algorithm;

    /**
     * <p>The global certificate ID. The format is certificate ID + &quot;-&quot; + site region ID. This ID is commonly used across various Alibaba Cloud services.
     *   -- For the China site, the format is certificate ID + &quot;-cn-hangzhou&quot;.
     * For the international site, the format is certificate ID + &quot;-ap-southeast-1&quot;.
     * For example, if the certificate ID is 123, the CertIdentifier for the China site is &quot;123-cn-hangzhou&quot;, and the CertIdentifier for the international site is &quot;123-ap-southeast-1&quot;.</p>
     * 
     * <strong>example:</strong>
     * <p>21912069-cn-hangzhou</p>
     */
    @NameInMap("CertIdentifier")
    public String certIdentifier;

    /**
     * <p>The list of certificate chain information.</p>
     */
    @NameInMap("CertificateChainList")
    public java.util.List<GetCertificateDetailResponseBodyCertificateChainList> certificateChainList;

    /**
     * <p>The certificate ID.</p>
     * 
     * <strong>example:</strong>
     * <p>22559621</p>
     */
    @NameInMap("CertificateId")
    public Integer certificateId;

    /**
     * <p>The certificate name.</p>
     * 
     * <strong>example:</strong>
     * <p>123</p>
     */
    @NameInMap("CertificateName")
    public String certificateName;

    /**
     * <p>The source of the certificate. Valid values:</p>
     * <ul>
     * <li>BUY: a purchased certificate.</li>
     * <li>TEST: a test certificate.</li>
     * <li>UPLOAD: an uploaded certificate.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>BUY</p>
     */
    @NameInMap("CertificateSource")
    public String certificateSource;

    /**
     * <p>The status of the certificate. Valid values:</p>
     * <ul>
     * <li><strong>issued</strong>: The certificate is issued.</li>
     * <li><strong>revoked</strong>: The certificate is revoked.</li>
     * <li><strong>willExpire</strong>: The certificate is about to expire.</li>
     * <li><strong>expired</strong>: The certificate has expired.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>issued</p>
     */
    @NameInMap("CertificateStatus")
    public String certificateStatus;

    /**
     * <p>The common domain name.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.example.com">www.example.com</a></p>
     */
    @NameInMap("CommonName")
    public String commonName;

    /**
     * <p>The ID of the company information associated with the certificate application. This parameter is empty for DV certificates.</p>
     * 
     * <strong>example:</strong>
     * <p>44211</p>
     */
    @NameInMap("CompanyId")
    public Long companyId;

    /**
     * <p>The contact ID.</p>
     * 
     * <strong>example:</strong>
     * <p>304066</p>
     */
    @NameInMap("ContactId")
    public Long contactId;

    /**
     * <p>The certificate signing request (CSR) used to issue the certificate.</p>
     * 
     * <strong>example:</strong>
     * <p>-----BEGIN CERTIFICATE REQUEST----- ...... -----END CERTIFICATE REQUEST-----</p>
     */
    @NameInMap("Csr")
    public String csr;

    /**
     * <p>The deployment information in JSON format:</p>
     * <p>--Scope: Valid values are all and server. If the certificate has a private key, the value is all. If the certificate does not have a private key, the value is server.</p>
     * <p>--ServerName: the name of the server associated with the certificate instance.</p>
     * <p>--ResourceInstanceId: the resource ID of the server associated with the certificate instance.</p>
     * 
     * <strong>example:</strong>
     * <p>{
     *       &quot;Scope&quot;: &quot;all&quot;,
     *        &quot;ServerName&quot;: &quot;acmeServerName&quot;,
     *        &quot;ResourceInstanceId&quot;: &quot;cas_dv-cn-XXX&quot;
     * }</p>
     */
    @NameInMap("DeploymentDesc")
    public String deploymentDesc;

    /**
     * <p>All domain names included in the certificate. Multiple domain names are separated by commas.</p>
     * 
     * <strong>example:</strong>
     * <p>aliyundoc.com,example.aliyundoc.com</p>
     */
    @NameInMap("Domain")
    public String domain;

    /**
     * <p>Indicates whether a private key exists in the backend for the current certificate. Valid values:</p>
     * <ul>
     * <li><strong>true</strong></li>
     * <li><strong>false</strong></li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ExistPrivateKey")
    public Boolean existPrivateKey;

    /**
     * <p>The public key fingerprint.</p>
     * 
     * <strong>example:</strong>
     * <p>123</p>
     */
    @NameInMap("FingerPrint")
    public String fingerPrint;

    /**
     * <p>The ID of the instance.</p>
     * 
     * <strong>example:</strong>
     * <p>cas_dv-cn-123</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The certificate issuing authority.</p>
     * 
     * <strong>example:</strong>
     * <p>Digicert</p>
     */
    @NameInMap("Issuer")
    public String issuer;

    /**
     * <p>The length of the key algorithm.</p>
     * <ul>
     * <li>For the RSA algorithm, the length is generally 2048, 3072, or 4096.</li>
     * <li>For the ECC and SM2 algorithms, the length is generally 256.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>2048</p>
     */
    @NameInMap("KeySize")
    public Integer keySize;

    /**
     * <p>The end time of the certificate validity period.</p>
     * 
     * <strong>example:</strong>
     * <p>17326613180000</p>
     */
    @NameInMap("NotAfter")
    public Long notAfter;

    /**
     * <p>The start time of the certificate validity period.</p>
     * 
     * <strong>example:</strong>
     * <p>17321613180000</p>
     */
    @NameInMap("NotBefore")
    public Long notBefore;

    /**
     * <p>The ID of the source account for sharing. This parameter is returned only for shared resources and is not returned for owned resources.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("OwnerUserId")
    public Long ownerUserId;

    /**
     * <p>The ID of the request. This ID is a unique identifier generated by Alibaba Cloud for the request and can be used to troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>5979d897-d69f-4fc9-87dd-f3bb73c40b80</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The certificate serial number.</p>
     * 
     * <strong>example:</strong>
     * <p>123</p>
     */
    @NameInMap("Serial")
    public String serial;

    /**
     * <p>The list of subject alternative names of the certificate in array format. This corresponds to the <code>Subject Alternative Name</code> field of the certificate.</p>
     */
    @NameInMap("SubjectAlternativeNames")
    public java.util.List<String> subjectAlternativeNames;

    /**
     * <p>The list of tags.</p>
     */
    @NameInMap("Tags")
    public java.util.List<GetCertificateDetailResponseBodyTags> tags;

    /**
     * <p>The list of cloud services to which the current certificate is being deployed.</p>
     */
    @NameInMap("UsingProductList")
    public java.util.List<String> usingProductList;

    public static GetCertificateDetailResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCertificateDetailResponseBody self = new GetCertificateDetailResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCertificateDetailResponseBody setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
        return this;
    }
    public String getAlgorithm() {
        return this.algorithm;
    }

    public GetCertificateDetailResponseBody setCertIdentifier(String certIdentifier) {
        this.certIdentifier = certIdentifier;
        return this;
    }
    public String getCertIdentifier() {
        return this.certIdentifier;
    }

    public GetCertificateDetailResponseBody setCertificateChainList(java.util.List<GetCertificateDetailResponseBodyCertificateChainList> certificateChainList) {
        this.certificateChainList = certificateChainList;
        return this;
    }
    public java.util.List<GetCertificateDetailResponseBodyCertificateChainList> getCertificateChainList() {
        return this.certificateChainList;
    }

    public GetCertificateDetailResponseBody setCertificateId(Integer certificateId) {
        this.certificateId = certificateId;
        return this;
    }
    public Integer getCertificateId() {
        return this.certificateId;
    }

    public GetCertificateDetailResponseBody setCertificateName(String certificateName) {
        this.certificateName = certificateName;
        return this;
    }
    public String getCertificateName() {
        return this.certificateName;
    }

    public GetCertificateDetailResponseBody setCertificateSource(String certificateSource) {
        this.certificateSource = certificateSource;
        return this;
    }
    public String getCertificateSource() {
        return this.certificateSource;
    }

    public GetCertificateDetailResponseBody setCertificateStatus(String certificateStatus) {
        this.certificateStatus = certificateStatus;
        return this;
    }
    public String getCertificateStatus() {
        return this.certificateStatus;
    }

    public GetCertificateDetailResponseBody setCommonName(String commonName) {
        this.commonName = commonName;
        return this;
    }
    public String getCommonName() {
        return this.commonName;
    }

    public GetCertificateDetailResponseBody setCompanyId(Long companyId) {
        this.companyId = companyId;
        return this;
    }
    public Long getCompanyId() {
        return this.companyId;
    }

    public GetCertificateDetailResponseBody setContactId(Long contactId) {
        this.contactId = contactId;
        return this;
    }
    public Long getContactId() {
        return this.contactId;
    }

    public GetCertificateDetailResponseBody setCsr(String csr) {
        this.csr = csr;
        return this;
    }
    public String getCsr() {
        return this.csr;
    }

    public GetCertificateDetailResponseBody setDeploymentDesc(String deploymentDesc) {
        this.deploymentDesc = deploymentDesc;
        return this;
    }
    public String getDeploymentDesc() {
        return this.deploymentDesc;
    }

    public GetCertificateDetailResponseBody setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public GetCertificateDetailResponseBody setExistPrivateKey(Boolean existPrivateKey) {
        this.existPrivateKey = existPrivateKey;
        return this;
    }
    public Boolean getExistPrivateKey() {
        return this.existPrivateKey;
    }

    public GetCertificateDetailResponseBody setFingerPrint(String fingerPrint) {
        this.fingerPrint = fingerPrint;
        return this;
    }
    public String getFingerPrint() {
        return this.fingerPrint;
    }

    public GetCertificateDetailResponseBody setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public GetCertificateDetailResponseBody setIssuer(String issuer) {
        this.issuer = issuer;
        return this;
    }
    public String getIssuer() {
        return this.issuer;
    }

    public GetCertificateDetailResponseBody setKeySize(Integer keySize) {
        this.keySize = keySize;
        return this;
    }
    public Integer getKeySize() {
        return this.keySize;
    }

    public GetCertificateDetailResponseBody setNotAfter(Long notAfter) {
        this.notAfter = notAfter;
        return this;
    }
    public Long getNotAfter() {
        return this.notAfter;
    }

    public GetCertificateDetailResponseBody setNotBefore(Long notBefore) {
        this.notBefore = notBefore;
        return this;
    }
    public Long getNotBefore() {
        return this.notBefore;
    }

    public GetCertificateDetailResponseBody setOwnerUserId(Long ownerUserId) {
        this.ownerUserId = ownerUserId;
        return this;
    }
    public Long getOwnerUserId() {
        return this.ownerUserId;
    }

    public GetCertificateDetailResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetCertificateDetailResponseBody setSerial(String serial) {
        this.serial = serial;
        return this;
    }
    public String getSerial() {
        return this.serial;
    }

    public GetCertificateDetailResponseBody setSubjectAlternativeNames(java.util.List<String> subjectAlternativeNames) {
        this.subjectAlternativeNames = subjectAlternativeNames;
        return this;
    }
    public java.util.List<String> getSubjectAlternativeNames() {
        return this.subjectAlternativeNames;
    }

    public GetCertificateDetailResponseBody setTags(java.util.List<GetCertificateDetailResponseBodyTags> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<GetCertificateDetailResponseBodyTags> getTags() {
        return this.tags;
    }

    public GetCertificateDetailResponseBody setUsingProductList(java.util.List<String> usingProductList) {
        this.usingProductList = usingProductList;
        return this;
    }
    public java.util.List<String> getUsingProductList() {
        return this.usingProductList;
    }

    public static class GetCertificateDetailResponseBodyCertificateChainList extends TeaModel {
        /**
         * <p>The issuer name of the certificate chain.</p>
         * 
         * <strong>example:</strong>
         * <p>Digicert</p>
         */
        @NameInMap("Issuer")
        public String issuer;

        /**
         * <p>The end time of the certificate validity period.</p>
         * 
         * <strong>example:</strong>
         * <p>17326613180000</p>
         */
        @NameInMap("NotAfter")
        public Long notAfter;

        /**
         * <p>The start time of the certificate validity period.</p>
         * 
         * <strong>example:</strong>
         * <p>17321613180000</p>
         */
        @NameInMap("NotBefore")
        public Long notBefore;

        /**
         * <p>The remaining validity period of the certificate chain in days.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        @NameInMap("RemainDay")
        public Integer remainDay;

        /**
         * <p>The subject name of the certificate chain.</p>
         * 
         * <strong>example:</strong>
         * <p>Digicert</p>
         */
        @NameInMap("Subject")
        public String subject;

        public static GetCertificateDetailResponseBodyCertificateChainList build(java.util.Map<String, ?> map) throws Exception {
            GetCertificateDetailResponseBodyCertificateChainList self = new GetCertificateDetailResponseBodyCertificateChainList();
            return TeaModel.build(map, self);
        }

        public GetCertificateDetailResponseBodyCertificateChainList setIssuer(String issuer) {
            this.issuer = issuer;
            return this;
        }
        public String getIssuer() {
            return this.issuer;
        }

        public GetCertificateDetailResponseBodyCertificateChainList setNotAfter(Long notAfter) {
            this.notAfter = notAfter;
            return this;
        }
        public Long getNotAfter() {
            return this.notAfter;
        }

        public GetCertificateDetailResponseBodyCertificateChainList setNotBefore(Long notBefore) {
            this.notBefore = notBefore;
            return this;
        }
        public Long getNotBefore() {
            return this.notBefore;
        }

        public GetCertificateDetailResponseBodyCertificateChainList setRemainDay(Integer remainDay) {
            this.remainDay = remainDay;
            return this;
        }
        public Integer getRemainDay() {
            return this.remainDay;
        }

        public GetCertificateDetailResponseBodyCertificateChainList setSubject(String subject) {
            this.subject = subject;
            return this;
        }
        public String getSubject() {
            return this.subject;
        }

    }

    public static class GetCertificateDetailResponseBodyTags extends TeaModel {
        /**
         * <p>The tag key of the instance. Valid values of N: <strong>1</strong> to <strong>20</strong>. The value cannot be an empty string.</p>
         * <p>The tag key can be up to 64 characters in length and cannot start with <code>aliyun</code> or <code>acs:</code>. It cannot contain <code>http://</code> or <code>https://</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("TagKey")
        public String tagKey;

        /**
         * <p>The tag value.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("TagValue")
        public String tagValue;

        public static GetCertificateDetailResponseBodyTags build(java.util.Map<String, ?> map) throws Exception {
            GetCertificateDetailResponseBodyTags self = new GetCertificateDetailResponseBodyTags();
            return TeaModel.build(map, self);
        }

        public GetCertificateDetailResponseBodyTags setTagKey(String tagKey) {
            this.tagKey = tagKey;
            return this;
        }
        public String getTagKey() {
            return this.tagKey;
        }

        public GetCertificateDetailResponseBodyTags setTagValue(String tagValue) {
            this.tagValue = tagValue;
            return this;
        }
        public String getTagValue() {
            return this.tagValue;
        }

    }

}

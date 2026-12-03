// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cas20200407.models;

import com.aliyun.tea.*;

public class DescribeCertificateStateResponseBody extends TeaModel {
    /**
     * <p>The ID of the certificate.</p>
     * <blockquote>
     * <p>This parameter is returned when the certificate is issued.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>111111</p>
     */
    @NameInMap("CertId")
    public String certId;

    /**
     * <p>The content of the certificate in PEM format. For more information about the PEM format and how to transform the certificate format (Convert the format of a certificate), refer to <a href="https://help.aliyun.com/document_detail/42214.html">What are the formats of mainstream digital certificates?</a>.</p>
     * <blockquote>
     * <p>This parameter is returned only when <strong>Type</strong> is set to <strong>certificate</strong> (which indicates that the certificate is issued).</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>-----BEGIN CERTIFICATE----- …… -----END CERTIFICATE-----</p>
     */
    @NameInMap("Certificate")
    public String certificate;

    /**
     * <p>The content that you must write to the newly created file when file verification is used for domain name verification.</p>
     * <blockquote>
     * <p>This parameter is returned only when <strong>Type</strong> is set to <strong>domain_verify</strong> (which indicates the domain name verification stage) and <strong>ValidateType</strong> is set to <strong>FILE</strong> (which indicates file verification).</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p><a href="http://example.com/.well-known/pki-validation/fileauth.txt">http://example.com/.well-known/pki-validation/fileauth.txt</a></p>
     */
    @NameInMap("Content")
    public String content;

    /**
     * <p>The domain name to be verified when file verification is used for domain name verification. You must connect to the server corresponding to the domain name and create a specified file (that is, <strong>Uri</strong>) on the server.</p>
     * <blockquote>
     * <p>This parameter is returned only when <strong>Type</strong> is set to <strong>domain_verify</strong> (which indicates the domain name verification stage) and <strong>ValidateType</strong> is set to <strong>FILE</strong> (which indicates file verification).</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.example.com">www.example.com</a></p>
     */
    @NameInMap("Domain")
    public String domain;

    /**
     * <p>The content of the certificate private key in PEM format. For more information about the PEM format and how to transform the certificate format (Convert the format of a certificate), refer to <a href="https://help.aliyun.com/document_detail/42214.html">What are the formats of mainstream digital certificates?</a>.</p>
     * <blockquote>
     * <p>This parameter is returned only when <strong>Type</strong> is set to <strong>certificate</strong> (which indicates that the certificate is issued).</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>-----BEGIN RSA PRIVATE KEY-----…… -----END RSA PRIVATE KEY-----</p>
     */
    @NameInMap("PrivateKey")
    public String privateKey;

    /**
     * <p>The host record that you must configure when DNS verification is used for domain name verification.</p>
     * <blockquote>
     * <p>This parameter is returned only when <strong>Type</strong> is set to <strong>domain_verify</strong> (which indicates the domain name verification stage) and <strong>ValidateType</strong> is set to <strong>DNS</strong> (which indicates DNS verification).</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>_dnsauth</p>
     */
    @NameInMap("RecordDomain")
    public String recordDomain;

    /**
     * <p>The type of the DNS record that you must add when DNS verification is used for domain name verification. Valid values:</p>
     * <ul>
     * <li><strong>TXT</strong>: indicates a text record.</li>
     * <li><strong>CNAME</strong>: indicates a canonical name (CNAME) record.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is returned only when <strong>Type</strong> is set to <strong>domain_verify</strong> (which indicates the domain name verification stage) and <strong>ValidateType</strong> is set to <strong>DNS</strong> (which indicates DNS verification).</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>TXT</p>
     */
    @NameInMap("RecordType")
    public String recordType;

    /**
     * <p>The value of the DNS record that you must add when DNS verification is used for domain name verification.</p>
     * <blockquote>
     * <p>This parameter is returned only when <strong>Type</strong> is set to <strong>domain_verify</strong> (which indicates the domain name verification stage) and <strong>ValidateType</strong> is set to <strong>DNS</strong> (which indicates DNS verification).</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>20200420000000223erigacv46uhaubchcm0o7spxi7i2isvjq59mlx9lucnkqcy</p>
     */
    @NameInMap("RecordValue")
    public String recordValue;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>082FAB35-6AB9-4FD5-8750-D36673548E76</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The status of the certificate application order. Valid values:</p>
     * <ul>
     * <li><p><strong>domain_verify</strong>: <strong>Pending verification</strong>. This value indicates that you have not completed domain name verification after submitting the certificate application.</p>
     * <blockquote>
     * <p>After you submit a certificate application, you must manually complete domain name ownership verification before the application can enter the review process. If you have not completed the domain name verification, you can refer to the response data of this operation to complete the verification.</p>
     * </blockquote>
     * </li>
     * <li><p><strong>process</strong>: <strong>Under review</strong>. This value indicates that the certificate application is under review by the CA.</p>
     * </li>
     * <li><p><strong>verify_fail</strong>: <strong>Review failed</strong>. This value indicates that the certificate application failed the review.</p>
     * <blockquote>
     * <p>The review may fail because the certificate application information you submitted is incorrect. We recommend that you call the <a href="https://help.aliyun.com/document_detail/455294.html">DeleteCertificateRequest</a> operation to delete the order that failed the review (deleted orders do not consume the quota of the certificate resource plan) and resubmit the certificate application.</p>
     * </blockquote>
     * </li>
     * <li><p><strong>certificate</strong>: <strong>Issued</strong>. This value indicates that the certificate is issued.</p>
     * </li>
     * <li><p><strong>payed</strong>: <strong>Pending application</strong>. This value indicates that the certificate is pending application.</p>
     * </li>
     * <li><p><strong>unknow</strong>: <strong>Unknown status</strong>.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>domain_verify</p>
     */
    @NameInMap("Type")
    public String type;

    /**
     * <p>The file that you must create on the domain name server when file verification is used for domain name verification. <strong>Uri</strong> includes the file path and name.</p>
     * <blockquote>
     * <p>This parameter is returned only when <strong>Type</strong> is set to <strong>domain_verify</strong> (which indicates the domain name verification stage) and <strong>ValidateType</strong> is set to <strong>FILE</strong> (which indicates file verification).</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>/.well-known/pki-validation/fileauth.txt</p>
     */
    @NameInMap("Uri")
    public String uri;

    /**
     * <p>The domain name verification method selected when the certificate application is submitted. Valid values:</p>
     * <ul>
     * <li><strong>DNS</strong>: indicates DNS verification. This method verifies domain name ownership by adding a specified DNS record for the domain name on the DNS management platform of the domain name.</li>
     * <li><strong>FILE</strong>: indicates file verification. This method verifies domain name ownership by creating a specified file on the domain name server.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is returned only when <strong>Type</strong> is set to <strong>domain_verify</strong> (which indicates the domain name verification stage).</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>FILE</p>
     */
    @NameInMap("ValidateType")
    public String validateType;

    public static DescribeCertificateStateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DescribeCertificateStateResponseBody self = new DescribeCertificateStateResponseBody();
        return TeaModel.build(map, self);
    }

    public DescribeCertificateStateResponseBody setCertId(String certId) {
        this.certId = certId;
        return this;
    }
    public String getCertId() {
        return this.certId;
    }

    public DescribeCertificateStateResponseBody setCertificate(String certificate) {
        this.certificate = certificate;
        return this;
    }
    public String getCertificate() {
        return this.certificate;
    }

    public DescribeCertificateStateResponseBody setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public DescribeCertificateStateResponseBody setDomain(String domain) {
        this.domain = domain;
        return this;
    }
    public String getDomain() {
        return this.domain;
    }

    public DescribeCertificateStateResponseBody setPrivateKey(String privateKey) {
        this.privateKey = privateKey;
        return this;
    }
    public String getPrivateKey() {
        return this.privateKey;
    }

    public DescribeCertificateStateResponseBody setRecordDomain(String recordDomain) {
        this.recordDomain = recordDomain;
        return this;
    }
    public String getRecordDomain() {
        return this.recordDomain;
    }

    public DescribeCertificateStateResponseBody setRecordType(String recordType) {
        this.recordType = recordType;
        return this;
    }
    public String getRecordType() {
        return this.recordType;
    }

    public DescribeCertificateStateResponseBody setRecordValue(String recordValue) {
        this.recordValue = recordValue;
        return this;
    }
    public String getRecordValue() {
        return this.recordValue;
    }

    public DescribeCertificateStateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DescribeCertificateStateResponseBody setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public DescribeCertificateStateResponseBody setUri(String uri) {
        this.uri = uri;
        return this;
    }
    public String getUri() {
        return this.uri;
    }

    public DescribeCertificateStateResponseBody setValidateType(String validateType) {
        this.validateType = validateType;
        return this;
    }
    public String getValidateType() {
        return this.validateType;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cas20200407.models;

import com.aliyun.tea.*;

public class ListUploadInstanceCertificatesResponseBody extends TeaModel {
    /**
     * <p>The certificate information.</p>
     */
    @NameInMap("CertificateList")
    public java.util.List<ListUploadInstanceCertificatesResponseBodyCertificateList> certificateList;

    /**
     * <p>The maximum number of entries to return per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token for the next query. If NextToken is empty, no more results are available.</p>
     * 
     * <strong>example:</strong>
     * <p>1d2db86sca4384811e0b5e8707e68181f</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>EECA10D5-BD0F-4EF1-B3EA-B4578E5C6F8E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of certificate instances.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static ListUploadInstanceCertificatesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListUploadInstanceCertificatesResponseBody self = new ListUploadInstanceCertificatesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListUploadInstanceCertificatesResponseBody setCertificateList(java.util.List<ListUploadInstanceCertificatesResponseBodyCertificateList> certificateList) {
        this.certificateList = certificateList;
        return this;
    }
    public java.util.List<ListUploadInstanceCertificatesResponseBodyCertificateList> getCertificateList() {
        return this.certificateList;
    }

    public ListUploadInstanceCertificatesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListUploadInstanceCertificatesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListUploadInstanceCertificatesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListUploadInstanceCertificatesResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListUploadInstanceCertificatesResponseBodyCertificateList extends TeaModel {
        /**
         * <p>The encryption algorithm type of the certificate. Valid values:</p>
         * <ul>
         * <li><strong>RSA</strong>: RSA algorithm.</li>
         * <li><strong>ECC</strong>: ECC algorithm.</li>
         * <li><strong>SM2</strong>: SM2 algorithm.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>RSA</p>
         */
        @NameInMap("Algorithm")
        public String algorithm;

        /**
         * <p>The global certificate ID. The format is Certificate ID + &quot;-&quot; + Site region ID. This ID is commonly used across various Alibaba Cloud services.</p>
         * <ul>
         * <li>For the China site, the format is Certificate ID + &quot;-cn-hangzhou&quot;.</li>
         * <li>For the International site, the format is Certificate ID + &quot;-ap-southeast-1&quot;.</li>
         * </ul>
         * <p>For example, if the certificate ID is 123, the CertIdentifier for the China site is &quot;123-cn-hangzhou&quot;, and the CertIdentifier for the International site is &quot;123-ap-southeast-1&quot;.</p>
         * 
         * <strong>example:</strong>
         * <p>21589515-cn-hangzhou</p>
         */
        @NameInMap("CertIdentifier")
        public String certIdentifier;

        /**
         * <p>The ID of the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>17281539</p>
         */
        @NameInMap("CertificateId")
        public String certificateId;

        /**
         * <p>The name of the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("CertificateName")
        public String certificateName;

        /**
         * <p>The SHA value of the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>1d2db86sca4384811e0b5e8707e68181f</p>
         */
        @NameInMap("CertificateSha")
        public String certificateSha;

        /**
         * <p>The status of the certificate. Valid values:</p>
         * <ul>
         * <li><strong>issued</strong>: Issued.</li>
         * <li><strong>revoked</strong>: Revoked.</li>
         * <li><strong>willExpire</strong>: Expiring soon.</li>
         * <li><strong>expired</strong>: Expired.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>issued</p>
         */
        @NameInMap("CertificateStatus")
        public String certificateStatus;

        /**
         * <p>The common name of the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>aliyun.com</p>
         */
        @NameInMap("CommonName")
        public String commonName;

        /**
         * <p>The domain names bound to the certificate. Multiple domain names are separated by commas.</p>
         * 
         * <strong>example:</strong>
         * <p>test.com</p>
         */
        @NameInMap("Domain")
        public String domain;

        /**
         * <p>Indicates whether the certificate has a private key. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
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
         * <p>The certificate instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cas-cn-v***</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The certificate issuer.</p>
         * 
         * <strong>example:</strong>
         * <p>DigiCert</p>
         */
        @NameInMap("Issuer")
        public String issuer;

        /**
         * <p>The key length of the algorithm.</p>
         * <ul>
         * <li>The length of the RSA algorithm is typically 2048, 3072, or 4096 bits.</li>
         * <li>The length of the ECC and SM2 algorithms is typically 256 bits.</li>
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
         * <p>1749580567000</p>
         */
        @NameInMap("NotAfter")
        public Long notAfter;

        /**
         * <p>The start time of the certificate validity period.</p>
         * 
         * <strong>example:</strong>
         * <p>1760745600000</p>
         */
        @NameInMap("NotBefore")
        public Long notBefore;

        /**
         * <p>The certificate sequence number. This parameter is returned when the input parameter OrderType is set to CERT or UPLOAD.</p>
         * 
         * <strong>example:</strong>
         * <p>5e0f82eb73aae74e4017d637994640ee</p>
         */
        @NameInMap("SerialNo")
        public String serialNo;

        /**
         * <p>The branch name, tag name, or commit version.</p>
         * 
         * <strong>example:</strong>
         * <p>g_master</p>
         */
        @NameInMap("Sha")
        public String sha;

        /**
         * <p>The signature algorithm of the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>SHA256WITHRSA</p>
         */
        @NameInMap("SignAlgorithm")
        public String signAlgorithm;

        /**
         * <p>The subject alternative names of the certificate.</p>
         */
        @NameInMap("SubjectAlternativeNames")
        public java.util.List<String> subjectAlternativeNames;

        /**
         * <p>The cloud services.</p>
         */
        @NameInMap("UsingProductList")
        public java.util.List<String> usingProductList;

        public static ListUploadInstanceCertificatesResponseBodyCertificateList build(java.util.Map<String, ?> map) throws Exception {
            ListUploadInstanceCertificatesResponseBodyCertificateList self = new ListUploadInstanceCertificatesResponseBodyCertificateList();
            return TeaModel.build(map, self);
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setAlgorithm(String algorithm) {
            this.algorithm = algorithm;
            return this;
        }
        public String getAlgorithm() {
            return this.algorithm;
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setCertIdentifier(String certIdentifier) {
            this.certIdentifier = certIdentifier;
            return this;
        }
        public String getCertIdentifier() {
            return this.certIdentifier;
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setCertificateId(String certificateId) {
            this.certificateId = certificateId;
            return this;
        }
        public String getCertificateId() {
            return this.certificateId;
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setCertificateName(String certificateName) {
            this.certificateName = certificateName;
            return this;
        }
        public String getCertificateName() {
            return this.certificateName;
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setCertificateSha(String certificateSha) {
            this.certificateSha = certificateSha;
            return this;
        }
        public String getCertificateSha() {
            return this.certificateSha;
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setCertificateStatus(String certificateStatus) {
            this.certificateStatus = certificateStatus;
            return this;
        }
        public String getCertificateStatus() {
            return this.certificateStatus;
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setCommonName(String commonName) {
            this.commonName = commonName;
            return this;
        }
        public String getCommonName() {
            return this.commonName;
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setDomain(String domain) {
            this.domain = domain;
            return this;
        }
        public String getDomain() {
            return this.domain;
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setExistPrivateKey(Boolean existPrivateKey) {
            this.existPrivateKey = existPrivateKey;
            return this;
        }
        public Boolean getExistPrivateKey() {
            return this.existPrivateKey;
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setFingerPrint(String fingerPrint) {
            this.fingerPrint = fingerPrint;
            return this;
        }
        public String getFingerPrint() {
            return this.fingerPrint;
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setIssuer(String issuer) {
            this.issuer = issuer;
            return this;
        }
        public String getIssuer() {
            return this.issuer;
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setKeySize(Integer keySize) {
            this.keySize = keySize;
            return this;
        }
        public Integer getKeySize() {
            return this.keySize;
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setNotAfter(Long notAfter) {
            this.notAfter = notAfter;
            return this;
        }
        public Long getNotAfter() {
            return this.notAfter;
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setNotBefore(Long notBefore) {
            this.notBefore = notBefore;
            return this;
        }
        public Long getNotBefore() {
            return this.notBefore;
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setSerialNo(String serialNo) {
            this.serialNo = serialNo;
            return this;
        }
        public String getSerialNo() {
            return this.serialNo;
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setSha(String sha) {
            this.sha = sha;
            return this;
        }
        public String getSha() {
            return this.sha;
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setSignAlgorithm(String signAlgorithm) {
            this.signAlgorithm = signAlgorithm;
            return this;
        }
        public String getSignAlgorithm() {
            return this.signAlgorithm;
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setSubjectAlternativeNames(java.util.List<String> subjectAlternativeNames) {
            this.subjectAlternativeNames = subjectAlternativeNames;
            return this;
        }
        public java.util.List<String> getSubjectAlternativeNames() {
            return this.subjectAlternativeNames;
        }

        public ListUploadInstanceCertificatesResponseBodyCertificateList setUsingProductList(java.util.List<String> usingProductList) {
            this.usingProductList = usingProductList;
            return this;
        }
        public java.util.List<String> getUsingProductList() {
            return this.usingProductList;
        }

    }

}

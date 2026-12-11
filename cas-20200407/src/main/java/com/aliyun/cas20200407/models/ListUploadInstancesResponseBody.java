// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cas20200407.models;

import com.aliyun.tea.*;

public class ListUploadInstancesResponseBody extends TeaModel {
    /**
     * <p>The instances.</p>
     */
    @NameInMap("InstanceList")
    public java.util.List<ListUploadInstancesResponseBodyInstanceList> instanceList;

    /**
     * <p>The maximum number of entries to return for a single request. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token for the next query. If this parameter is empty, no more results are available.</p>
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
     * <p>5D97F21E-2B95-4EA9-8A9B-2759E04A5B4C</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The total number of results.</p>
     * 
     * <strong>example:</strong>
     * <p>23</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static ListUploadInstancesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListUploadInstancesResponseBody self = new ListUploadInstancesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListUploadInstancesResponseBody setInstanceList(java.util.List<ListUploadInstancesResponseBodyInstanceList> instanceList) {
        this.instanceList = instanceList;
        return this;
    }
    public java.util.List<ListUploadInstancesResponseBodyInstanceList> getInstanceList() {
        return this.instanceList;
    }

    public ListUploadInstancesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListUploadInstancesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListUploadInstancesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListUploadInstancesResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListUploadInstancesResponseBodyInstanceList extends TeaModel {
        /**
         * <p>The key algorithm used by the CSR. Valid values: RSA, ECC, and SM2.</p>
         * 
         * <strong>example:</strong>
         * <p>RSA_2048</p>
         */
        @NameInMap("Algorithm")
        public String algorithm;

        /**
         * <p>All domain names.</p>
         * 
         * <strong>example:</strong>
         * <p>*.zlketang.com,zlketang.com</p>
         */
        @NameInMap("AllDomain")
        public String allDomain;

        /**
         * <p>The CA brand. Valid values: WoSign, CFCA, DigiCert, GeoTrust, GlobalSign, vTrus, and Alibaba.</p>
         * 
         * <strong>example:</strong>
         * <p>DigiCert</p>
         */
        @NameInMap("Brand")
        public String brand;

        /**
         * <p>The ID of the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>18541349</p>
         */
        @NameInMap("CertificateId")
        public Long certificateId;

        /**
         * <p>The name of the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>cert-13216408</p>
         */
        @NameInMap("CertificateName")
        public String certificateName;

        /**
         * <p>The status of the certificate. Valid values:</p>
         * <ul>
         * <li><strong>issued</strong>: issued</li>
         * <li><strong>revoked</strong>: revoked</li>
         * <li><strong>willExpire</strong>: about to expire</li>
         * <li><strong>expired</strong>: expired</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>issued</p>
         */
        @NameInMap("CertificateStatus")
        public String certificateStatus;

        /**
         * <p>The domain name associated with the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>test.com</p>
         */
        @NameInMap("Domain")
        public String domain;

        /**
         * <p>The ID of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>cas_dv-cn-123</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The issuer.</p>
         * 
         * <strong>example:</strong>
         * <p>Sectigo Limited</p>
         */
        @NameInMap("Issuer")
        public String issuer;

        /**
         * <p>The length of the key algorithm.</p>
         * <ul>
         * <li>The length of the RSA algorithm is generally 2048, 3072, or 4096.</li>
         * <li>The length of the ECC and SM2 algorithms is generally 256.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2048</p>
         */
        @NameInMap("KeySize")
        public Integer keySize;

        /**
         * <p>The name of the contact.</p>
         * 
         * <strong>example:</strong>
         * <p>Wang Ao</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The end time of the certificate validity period.</p>
         * 
         * <strong>example:</strong>
         * <p>1800143999000</p>
         */
        @NameInMap("NotAfter")
        public Long notAfter;

        /**
         * <p>The start time of the certificate validity period.</p>
         * 
         * <strong>example:</strong>
         * <p>1774848538000</p>
         */
        @NameInMap("NotBefore")
        public Long notBefore;

        /**
         * <p>The ID of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("ResourceGroupId")
        public String resourceGroupId;

        /**
         * <p>The subject alternative names (SANs) of the certificate.</p>
         * 
         * <strong>example:</strong>
         * <p>2019052465390263.ao.yrt-tech.com,<a href="http://www.2019052465390263.ao.yrt-tech.com">www.2019052465390263.ao.yrt-tech.com</a></p>
         */
        @NameInMap("Sans")
        public String sans;

        /**
         * <p>The instance status. Valid values:</p>
         * <ul>
         * <li><strong>inactive</strong>: not in use</li>
         * <li><strong>pending</strong>: under review, and the latest certificate is committed for review</li>
         * <li><strong>willExpire</strong>: the instance is about to expire</li>
         * <li><strong>expired</strong>: the instance has expired</li>
         * <li><strong>refund</strong>: refunded</li>
         * <li><strong>normal</strong>: normal</li>
         * <li><strong>closed</strong>: shutdown and unavailable</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>inactive</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>Specifies whether hosting is enabled.</p>
         * <p>Valid values:</p>
         * <ul>
         * <li>1: yes.</li>
         * <li>0: no.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TrusteeFlag")
        public Integer trusteeFlag;

        /**
         * <p>The number of cloud services where the certificate is deployed.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("UpdatedCount")
        public Integer updatedCount;

        /**
         * <p>The primary key of the uploaded instance.</p>
         * 
         * <strong>example:</strong>
         * <p>17893</p>
         */
        @NameInMap("UploadInstanceId")
        public Long uploadInstanceId;

        public static ListUploadInstancesResponseBodyInstanceList build(java.util.Map<String, ?> map) throws Exception {
            ListUploadInstancesResponseBodyInstanceList self = new ListUploadInstancesResponseBodyInstanceList();
            return TeaModel.build(map, self);
        }

        public ListUploadInstancesResponseBodyInstanceList setAlgorithm(String algorithm) {
            this.algorithm = algorithm;
            return this;
        }
        public String getAlgorithm() {
            return this.algorithm;
        }

        public ListUploadInstancesResponseBodyInstanceList setAllDomain(String allDomain) {
            this.allDomain = allDomain;
            return this;
        }
        public String getAllDomain() {
            return this.allDomain;
        }

        public ListUploadInstancesResponseBodyInstanceList setBrand(String brand) {
            this.brand = brand;
            return this;
        }
        public String getBrand() {
            return this.brand;
        }

        public ListUploadInstancesResponseBodyInstanceList setCertificateId(Long certificateId) {
            this.certificateId = certificateId;
            return this;
        }
        public Long getCertificateId() {
            return this.certificateId;
        }

        public ListUploadInstancesResponseBodyInstanceList setCertificateName(String certificateName) {
            this.certificateName = certificateName;
            return this;
        }
        public String getCertificateName() {
            return this.certificateName;
        }

        public ListUploadInstancesResponseBodyInstanceList setCertificateStatus(String certificateStatus) {
            this.certificateStatus = certificateStatus;
            return this;
        }
        public String getCertificateStatus() {
            return this.certificateStatus;
        }

        public ListUploadInstancesResponseBodyInstanceList setDomain(String domain) {
            this.domain = domain;
            return this;
        }
        public String getDomain() {
            return this.domain;
        }

        public ListUploadInstancesResponseBodyInstanceList setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListUploadInstancesResponseBodyInstanceList setIssuer(String issuer) {
            this.issuer = issuer;
            return this;
        }
        public String getIssuer() {
            return this.issuer;
        }

        public ListUploadInstancesResponseBodyInstanceList setKeySize(Integer keySize) {
            this.keySize = keySize;
            return this;
        }
        public Integer getKeySize() {
            return this.keySize;
        }

        public ListUploadInstancesResponseBodyInstanceList setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListUploadInstancesResponseBodyInstanceList setNotAfter(Long notAfter) {
            this.notAfter = notAfter;
            return this;
        }
        public Long getNotAfter() {
            return this.notAfter;
        }

        public ListUploadInstancesResponseBodyInstanceList setNotBefore(Long notBefore) {
            this.notBefore = notBefore;
            return this;
        }
        public Long getNotBefore() {
            return this.notBefore;
        }

        public ListUploadInstancesResponseBodyInstanceList setResourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        public ListUploadInstancesResponseBodyInstanceList setSans(String sans) {
            this.sans = sans;
            return this;
        }
        public String getSans() {
            return this.sans;
        }

        public ListUploadInstancesResponseBodyInstanceList setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListUploadInstancesResponseBodyInstanceList setTrusteeFlag(Integer trusteeFlag) {
            this.trusteeFlag = trusteeFlag;
            return this;
        }
        public Integer getTrusteeFlag() {
            return this.trusteeFlag;
        }

        public ListUploadInstancesResponseBodyInstanceList setUpdatedCount(Integer updatedCount) {
            this.updatedCount = updatedCount;
            return this;
        }
        public Integer getUpdatedCount() {
            return this.updatedCount;
        }

        public ListUploadInstancesResponseBodyInstanceList setUploadInstanceId(Long uploadInstanceId) {
            this.uploadInstanceId = uploadInstanceId;
            return this;
        }
        public Long getUploadInstanceId() {
            return this.uploadInstanceId;
        }

    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cas20200630.models;

import com.aliyun.tea.*;

public class CreateSubCACertificateRequest extends TeaModel {
    /**
     * <p>The key algorithm type of the subordinate CA certificate. The key algorithm is represented in the <Encryption algorithm>_<Key length> format. Valid values:</p>
     * <ul>
     * <li><strong>RSA_1024</strong>: corresponds to the Sha256WithRSA signature algorithm.</li>
     * <li><strong>RSA_2048</strong>: corresponds to the Sha256WithRSA signature algorithm.</li>
     * <li><strong>RSA_4096</strong>: corresponds to the Sha256WithRSA signature algorithm.</li>
     * <li><strong>ECC_256</strong>: corresponds to the Sha256WithECDSA signature algorithm.</li>
     * <li><strong>SM2_256</strong>: corresponds to the SM3WithSM2 signature algorithm.</li>
     * </ul>
     * <p>The encryption algorithm of the subordinate CA certificate must be the same as that of the root CA certificate, but the key length can be different. For example, if the key algorithm of the root CA certificate is <strong>RSA_2048</strong>, the key algorithm of the subordinate CA certificate must be <strong>RSA_1024</strong>, <strong>RSA_2048</strong>, or <strong>RSA_4096</strong>.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/465954.html">DescribeCACertificate</a> to query the key algorithm of the root CA certificate.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>RSA_2048</p>
     */
    @NameInMap("Algorithm")
    public String algorithm;

    /**
     * <p>The maximum validity period of the issued certificate, which is specified by the certMaxTime parameter of the CA. Unit: days.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("CertMaxTime")
    public Integer certMaxTime;

    /**
     * <p>The client token that is used to ensure the idempotence of the request. You can use the client to generate the value, but you must ensure that it is unique among different requests. The token can contain a maximum of 64 ASCII characters and cannot contain non-ASCII characters.</p>
     * 
     * <strong>example:</strong>
     * <p>create-sub-ca-20261110-6e2b9f4a</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The common name or abbreviation of the organization. Chinese and English characters are supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Aliyun</p>
     */
    @NameInMap("CommonName")
    public String commonName;

    /**
     * <p>The code of the country or region where the organization is located, represented by a two-letter or three-letter uppercase English abbreviation. For example, <strong>CN</strong> indicates China, and <strong>US</strong> indicates the United States.</p>
     * <p>For more information about country codes, see the <strong>International codes</strong> section in <a href="https://help.aliyun.com/document_detail/198289.html">Manage company information</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>CN</p>
     */
    @NameInMap("CountryCode")
    public String countryCode;

    /**
     * <p>The validity period of the CRL. Valid values: 1 to 365. Unit: days.</p>
     * 
     * <strong>example:</strong>
     * <p>30</p>
     */
    @NameInMap("CrlDay")
    public Integer crlDay;

    /**
     * <p>Specifies whether to enable the Certificate Revocation List (CRL) service. Valid values:</p>
     * <ul>
     * <li>false: No.</li>
     * <li>true: Yes.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("EnableCrl")
    public Boolean enableCrl;

    /**
     * <p>The extended key usages.</p>
     */
    @NameInMap("ExtendedKeyUsages")
    public java.util.List<String> extendedKeyUsages;

    /**
     * <p>The name of the city where the organization is located. Chinese and English characters are supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Hangzhou</p>
     */
    @NameInMap("Locality")
    public String locality;

    /**
     * <p>The name of the organization (corresponding to your enterprise or institution) associated with the subordinate CA certificate. Chinese and English characters are supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba</p>
     */
    @NameInMap("Organization")
    public String organization;

    /**
     * <p>The name of the department or branch under the organization. Chinese and English characters are supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Security</p>
     */
    @NameInMap("OrganizationUnit")
    public String organizationUnit;

    /**
     * <p>The unique identifier of the root CA certificate.</p>
     * <blockquote>
     * <p>You can call <a href="https://help.aliyun.com/document_detail/465957.html">DescribeCACertificateList</a> to query the unique identifiers of all CA certificates.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1a83bcbb89e562885e40aa0108f5****</p>
     */
    @NameInMap("ParentIdentifier")
    public String parentIdentifier;

    /**
     * <p>The path length constraint of the certificate. Default value: 0.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("PathLenConstraint")
    public Integer pathLenConstraint;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-ae****vty</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    /**
     * <p>&lt;props=&quot;china&quot;&gt;The name of the province, municipality, or autonomous region where the organization is located. Chinese and English characters are supported.
     * &lt;props=&quot;intl&quot;&gt;The name of the province or state where the organization is located. Chinese and English characters are supported.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Zhejiang</p>
     */
    @NameInMap("State")
    public String state;

    /**
     * <p>The list of tags.</p>
     */
    @NameInMap("Tags")
    public java.util.List<CreateSubCACertificateRequestTags> tags;

    /**
     * <p>The validity period of the subordinate CA certificate. Unit: years.</p>
     * <p>Set this parameter to a value from 5 to 10.</p>
     * <blockquote>
     * <p>The validity period of the subordinate CA certificate cannot exceed the validity period of the root CA certificate. You can call <a href="https://help.aliyun.com/document_detail/465954.html">DescribeCACertificate</a> to query the validity period of the root CA certificate.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("Years")
    public Integer years;

    public static CreateSubCACertificateRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSubCACertificateRequest self = new CreateSubCACertificateRequest();
        return TeaModel.build(map, self);
    }

    public CreateSubCACertificateRequest setAlgorithm(String algorithm) {
        this.algorithm = algorithm;
        return this;
    }
    public String getAlgorithm() {
        return this.algorithm;
    }

    public CreateSubCACertificateRequest setCertMaxTime(Integer certMaxTime) {
        this.certMaxTime = certMaxTime;
        return this;
    }
    public Integer getCertMaxTime() {
        return this.certMaxTime;
    }

    public CreateSubCACertificateRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateSubCACertificateRequest setCommonName(String commonName) {
        this.commonName = commonName;
        return this;
    }
    public String getCommonName() {
        return this.commonName;
    }

    public CreateSubCACertificateRequest setCountryCode(String countryCode) {
        this.countryCode = countryCode;
        return this;
    }
    public String getCountryCode() {
        return this.countryCode;
    }

    public CreateSubCACertificateRequest setCrlDay(Integer crlDay) {
        this.crlDay = crlDay;
        return this;
    }
    public Integer getCrlDay() {
        return this.crlDay;
    }

    public CreateSubCACertificateRequest setEnableCrl(Boolean enableCrl) {
        this.enableCrl = enableCrl;
        return this;
    }
    public Boolean getEnableCrl() {
        return this.enableCrl;
    }

    public CreateSubCACertificateRequest setExtendedKeyUsages(java.util.List<String> extendedKeyUsages) {
        this.extendedKeyUsages = extendedKeyUsages;
        return this;
    }
    public java.util.List<String> getExtendedKeyUsages() {
        return this.extendedKeyUsages;
    }

    public CreateSubCACertificateRequest setLocality(String locality) {
        this.locality = locality;
        return this;
    }
    public String getLocality() {
        return this.locality;
    }

    public CreateSubCACertificateRequest setOrganization(String organization) {
        this.organization = organization;
        return this;
    }
    public String getOrganization() {
        return this.organization;
    }

    public CreateSubCACertificateRequest setOrganizationUnit(String organizationUnit) {
        this.organizationUnit = organizationUnit;
        return this;
    }
    public String getOrganizationUnit() {
        return this.organizationUnit;
    }

    public CreateSubCACertificateRequest setParentIdentifier(String parentIdentifier) {
        this.parentIdentifier = parentIdentifier;
        return this;
    }
    public String getParentIdentifier() {
        return this.parentIdentifier;
    }

    public CreateSubCACertificateRequest setPathLenConstraint(Integer pathLenConstraint) {
        this.pathLenConstraint = pathLenConstraint;
        return this;
    }
    public Integer getPathLenConstraint() {
        return this.pathLenConstraint;
    }

    public CreateSubCACertificateRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public CreateSubCACertificateRequest setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

    public CreateSubCACertificateRequest setTags(java.util.List<CreateSubCACertificateRequestTags> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<CreateSubCACertificateRequestTags> getTags() {
        return this.tags;
    }

    public CreateSubCACertificateRequest setYears(Integer years) {
        this.years = years;
        return this;
    }
    public Integer getYears() {
        return this.years;
    }

    public static class CreateSubCACertificateRequestTags extends TeaModel {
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
         * <p>test</p>
         */
        @NameInMap("Value")
        public String value;

        public static CreateSubCACertificateRequestTags build(java.util.Map<String, ?> map) throws Exception {
            CreateSubCACertificateRequestTags self = new CreateSubCACertificateRequestTags();
            return TeaModel.build(map, self);
        }

        public CreateSubCACertificateRequestTags setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public CreateSubCACertificateRequestTags setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

}

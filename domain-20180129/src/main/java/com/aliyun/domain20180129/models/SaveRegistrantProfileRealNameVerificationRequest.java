// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.domain20180129.models;

import com.aliyun.tea.*;

public class SaveRegistrantProfileRealNameVerificationRequest extends TeaModel {
    /**
     * <p>The detailed address in English.</p>
     * <blockquote>
     * <p>This parameter is available and required only when the <strong>RegistrantProfileId</strong> parameter is not specified. If this parameter is not specified, domain name registration fails.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>chao yang qu</p>
     */
    @NameInMap("Address")
    public String address;

    /**
     * <p>The city name in English.</p>
     * <blockquote>
     * <p>This parameter is available and required only when the <strong>RegistrantProfileId</strong> parameter is not specified. If this parameter is not specified, domain name registration fails.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>bei jing shi</p>
     */
    @NameInMap("City")
    public String city;

    /**
     * <p>The country code, such as <strong>CN</strong>.</p>
     * <blockquote>
     * <p>This parameter is available and required only when the <strong>RegistrantProfileId</strong> parameter is not specified. If this parameter is not specified, domain name registration fails.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>CN</p>
     */
    @NameInMap("Country")
    public String country;

    /**
     * <p>The email address.</p>
     * <blockquote>
     * <p>This parameter is available and required only when the <strong>RegistrantProfileId</strong> parameter is not specified. If this parameter is not specified, domain name registration fails.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p><a href="mailto:username@example.com">username@example.com</a></p>
     */
    @NameInMap("Email")
    public String email;

    /**
     * <p>The Base64-encoded image of the real-name verification material. The image must meet the following requirements:</p>
     * <ul>
     * <li>The image is in <strong>JPG</strong> or <strong>BMP</strong> format.</li>
     * <li>The size of the original image is <strong>55 KB to 1 MB</strong>.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>dGVzdA==</p>
     */
    @NameInMap("IdentityCredential")
    public String identityCredential;

    /**
     * <p>The certificate number for real-name verification.</p>
     * 
     * <strong>example:</strong>
     * <p>4111111111111110**</p>
     */
    @NameInMap("IdentityCredentialNo")
    public String identityCredentialNo;

    /**
     * <p>The type of the certificate for real-name verification. Valid values:</p>
     * <ul>
     * <li><strong>SFZ</strong>: Resident identity card.</li>
     * <li><strong>HZ</strong>: Passport.</li>
     * <li><strong>YYZZ</strong>: Business license.</li>
     * <li><strong>ORG</strong>: Organization code certificate.</li>
     * <li><strong>XYDM</strong>: Unified Social Credit Code certificate.</li>
     * <li><strong>TXZ</strong>: Mainland Travel Permit for Hong Kong and Macao Residents.</li>
     * </ul>
     * <blockquote>
     * <p>For more information about valid values for other certificate types, see <a href="https://help.aliyun.com/document_detail/72209.html">Certificate types that support real-name verification</a>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>SFZ</p>
     */
    @NameInMap("IdentityCredentialType")
    public String identityCredentialType;

    /**
     * <p>The language of the error message returned by the API operation. Valid values:</p>
     * <ul>
     * <li><strong>zh</strong>: Chinese.</li>
     * <li><strong>en</strong>: English.</li>
     * </ul>
     * <p>Default value: <strong>en</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>en</p>
     */
    @NameInMap("Lang")
    public String lang;

    /**
     * <p>The postal code.</p>
     * <blockquote>
     * <p>This parameter is available and required only when the <strong>RegistrantProfileId</strong> parameter is not specified. If this parameter is not specified, domain name registration fails.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1234567</p>
     */
    @NameInMap("PostalCode")
    public String postalCode;

    /**
     * <p>The province name in English.</p>
     * <blockquote>
     * <p>This parameter is available and required only when the <strong>RegistrantProfileId</strong> parameter is not specified. If this parameter is not specified, domain name registration fails.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>bei jing</p>
     */
    @NameInMap("Province")
    public String province;

    /**
     * <p>The name of the domain name contact in English.</p>
     * <blockquote>
     * <p>This parameter is available and required only when the <strong>RegistrantProfileId</strong> parameter is not specified. If this parameter is not specified, domain name registration fails.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>ce shi</p>
     */
    @NameInMap("RegistrantName")
    public String registrantName;

    /**
     * <p>The name of the domain name registrant in English.</p>
     * <blockquote>
     * <p>This parameter is available and required only when the <strong>RegistrantProfileId</strong> parameter is not specified. If this parameter is not specified, domain name registration fails.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>ce shi</p>
     */
    @NameInMap("RegistrantOrganization")
    public String registrantOrganization;

    /**
     * <p>The ID of the domain name registrant profile to be saved.</p>
     * <p>The ID is automatically generated by the system after the registrant profile is created. You can call the <a href="https://help.aliyun.com/document_detail/67701.html">QueryRegistrantProfiles</a> operation to query the ID of the registrant profile.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567</p>
     */
    @NameInMap("RegistrantProfileId")
    public Long registrantProfileId;

    /**
     * <p>The templatetype of the registrant profile. Valid values:</p>
     * <ul>
     * <li><strong>common</strong>: General template.</li>
     * <li><strong>cnnic</strong>: CNNIC template.</li>
     * </ul>
     * <blockquote>
     * <p>The CNNIC template is supported only on the Alibaba Cloud International site. Domain names registered under the CNNIC registry, such as &quot;.cn&quot;, on the Alibaba Cloud International site must use the CNNIC template. Other domain names use the general template.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>common</p>
     */
    @NameInMap("RegistrantProfileType")
    public String registrantProfileType;

    /**
     * <p>The type of the domain name registrant. Valid values:</p>
     * <ul>
     * <li><strong>1</strong>: Individual.</li>
     * <li><strong>2</strong>: Enterprise or organization.</li>
     * </ul>
     * <blockquote>
     * <p>This parameter is available and required only when the <strong>RegistrantProfileId</strong> parameter is not specified. If this parameter is not specified, domain name registration fails.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("RegistrantType")
    public String registrantType;

    /**
     * <p>The country code for the phone number.</p>
     * <blockquote>
     * <p>For example, the country code for China is <strong>86</strong>.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>86</p>
     */
    @NameInMap("TelArea")
    public String telArea;

    /**
     * <p>The extension number.</p>
     * <blockquote>
     * <p>This parameter is available and required only when the <strong>RegistrantProfileId</strong> parameter is not specified. If this parameter is not specified, domain name registration fails.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1234</p>
     */
    @NameInMap("TelExt")
    public String telExt;

    /**
     * <p>The phone number.</p>
     * <blockquote>
     * <p>This parameter is available and required only when the <strong>RegistrantProfileId</strong> parameter is not specified. If this parameter is not specified, domain name registration fails.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>12345678</p>
     */
    @NameInMap("Telephone")
    public String telephone;

    /**
     * <p>The IP address of the user. You can set this parameter to <strong>127.0.0.1</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>127.0.0.1</p>
     */
    @NameInMap("UserClientIp")
    public String userClientIp;

    /**
     * <p>The detailed address in Chinese.</p>
     * <blockquote>
     * <p>This parameter is applicable only to the Alibaba Cloud China site. This parameter is available and required only when the <strong>RegistrantProfileId</strong> parameter is not specified. If this parameter is not specified, domain name registration fails.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>朝阳区</p>
     */
    @NameInMap("ZhAddress")
    public String zhAddress;

    /**
     * <p>The city name in Chinese.</p>
     * <blockquote>
     * <p>This parameter is applicable only to the Alibaba Cloud China site. This parameter is available and required only when the <strong>RegistrantProfileId</strong> parameter is not specified. If this parameter is not specified, domain name registration fails.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>北京市</p>
     */
    @NameInMap("ZhCity")
    public String zhCity;

    /**
     * <p>The province name in Chinese.</p>
     * <blockquote>
     * <p>This parameter is applicable only to the Alibaba Cloud China site. This parameter is available and required only when the <strong>RegistrantProfileId</strong> parameter is not specified. If this parameter is not specified, domain name registration fails.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>北京</p>
     */
    @NameInMap("ZhProvince")
    public String zhProvince;

    /**
     * <p>The name of the domain name contact in Chinese.</p>
     * <blockquote>
     * <p>This parameter is applicable only to the Alibaba Cloud China site. This parameter is available and required only when the <strong>RegistrantProfileId</strong> parameter is not specified. If this parameter is not specified, domain name registration fails.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>测试</p>
     */
    @NameInMap("ZhRegistrantName")
    public String zhRegistrantName;

    /**
     * <p>The name of the domain name registrant in Chinese.</p>
     * <blockquote>
     * <p>This parameter is applicable only to the Alibaba Cloud China site. This parameter is available and required only when the <strong>RegistrantProfileId</strong> parameter is not specified. If this parameter is not specified, domain name registration fails.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>测试</p>
     */
    @NameInMap("ZhRegistrantOrganization")
    public String zhRegistrantOrganization;

    public static SaveRegistrantProfileRealNameVerificationRequest build(java.util.Map<String, ?> map) throws Exception {
        SaveRegistrantProfileRealNameVerificationRequest self = new SaveRegistrantProfileRealNameVerificationRequest();
        return TeaModel.build(map, self);
    }

    public SaveRegistrantProfileRealNameVerificationRequest setAddress(String address) {
        this.address = address;
        return this;
    }
    public String getAddress() {
        return this.address;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setCity(String city) {
        this.city = city;
        return this;
    }
    public String getCity() {
        return this.city;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setCountry(String country) {
        this.country = country;
        return this;
    }
    public String getCountry() {
        return this.country;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setEmail(String email) {
        this.email = email;
        return this;
    }
    public String getEmail() {
        return this.email;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setIdentityCredential(String identityCredential) {
        this.identityCredential = identityCredential;
        return this;
    }
    public String getIdentityCredential() {
        return this.identityCredential;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setIdentityCredentialNo(String identityCredentialNo) {
        this.identityCredentialNo = identityCredentialNo;
        return this;
    }
    public String getIdentityCredentialNo() {
        return this.identityCredentialNo;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setIdentityCredentialType(String identityCredentialType) {
        this.identityCredentialType = identityCredentialType;
        return this;
    }
    public String getIdentityCredentialType() {
        return this.identityCredentialType;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setPostalCode(String postalCode) {
        this.postalCode = postalCode;
        return this;
    }
    public String getPostalCode() {
        return this.postalCode;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setProvince(String province) {
        this.province = province;
        return this;
    }
    public String getProvince() {
        return this.province;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setRegistrantName(String registrantName) {
        this.registrantName = registrantName;
        return this;
    }
    public String getRegistrantName() {
        return this.registrantName;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setRegistrantOrganization(String registrantOrganization) {
        this.registrantOrganization = registrantOrganization;
        return this;
    }
    public String getRegistrantOrganization() {
        return this.registrantOrganization;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setRegistrantProfileId(Long registrantProfileId) {
        this.registrantProfileId = registrantProfileId;
        return this;
    }
    public Long getRegistrantProfileId() {
        return this.registrantProfileId;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setRegistrantProfileType(String registrantProfileType) {
        this.registrantProfileType = registrantProfileType;
        return this;
    }
    public String getRegistrantProfileType() {
        return this.registrantProfileType;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setRegistrantType(String registrantType) {
        this.registrantType = registrantType;
        return this;
    }
    public String getRegistrantType() {
        return this.registrantType;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setTelArea(String telArea) {
        this.telArea = telArea;
        return this;
    }
    public String getTelArea() {
        return this.telArea;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setTelExt(String telExt) {
        this.telExt = telExt;
        return this;
    }
    public String getTelExt() {
        return this.telExt;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setTelephone(String telephone) {
        this.telephone = telephone;
        return this;
    }
    public String getTelephone() {
        return this.telephone;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setUserClientIp(String userClientIp) {
        this.userClientIp = userClientIp;
        return this;
    }
    public String getUserClientIp() {
        return this.userClientIp;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setZhAddress(String zhAddress) {
        this.zhAddress = zhAddress;
        return this;
    }
    public String getZhAddress() {
        return this.zhAddress;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setZhCity(String zhCity) {
        this.zhCity = zhCity;
        return this;
    }
    public String getZhCity() {
        return this.zhCity;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setZhProvince(String zhProvince) {
        this.zhProvince = zhProvince;
        return this;
    }
    public String getZhProvince() {
        return this.zhProvince;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setZhRegistrantName(String zhRegistrantName) {
        this.zhRegistrantName = zhRegistrantName;
        return this;
    }
    public String getZhRegistrantName() {
        return this.zhRegistrantName;
    }

    public SaveRegistrantProfileRealNameVerificationRequest setZhRegistrantOrganization(String zhRegistrantOrganization) {
        this.zhRegistrantOrganization = zhRegistrantOrganization;
        return this;
    }
    public String getZhRegistrantOrganization() {
        return this.zhRegistrantOrganization;
    }

}

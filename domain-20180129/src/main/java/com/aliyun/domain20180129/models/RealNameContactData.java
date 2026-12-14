// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.domain20180129.models;

import com.aliyun.tea.*;

public class RealNameContactData extends TeaModel {
    /**
     * <p>The registrant and contact information, including names or organization names in Chinese and English, as well as telephone and fax numbers.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Contactor")
    public RealNameContactDataContactor contactor;

    /**
     * <p>The unique non-empty alias for the information within the current request, which is referenced by ContactInfoKey in the domain name details.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>contact-1</p>
     */
    @NameInMap("Key")
    public String key;

    /**
     * <p>The additional information provided by full suffix and optional target product. This parameter is optional if not needed.</p>
     */
    @NameInMap("ProductContacts")
    public java.util.List<RealNameContactDataProductContacts> productContacts;

    /**
     * <p>The existing set of real-name certificates for the contact.</p>
     */
    @NameInMap("RealNameCredentials")
    public java.util.List<RealNameContactDataRealNameCredentials> realNameCredentials;

    /**
     * <p>The existing real-name verification results of the contact. A single audit artifact comes from the same applicable successful result.</p>
     */
    @NameInMap("RealNameEvidence")
    public RealNameContactDataRealNameEvidence realNameEvidence;

    public static RealNameContactData build(java.util.Map<String, ?> map) throws Exception {
        RealNameContactData self = new RealNameContactData();
        return TeaModel.build(map, self);
    }

    public RealNameContactData setContactor(RealNameContactDataContactor contactor) {
        this.contactor = contactor;
        return this;
    }
    public RealNameContactDataContactor getContactor() {
        return this.contactor;
    }

    public RealNameContactData setKey(String key) {
        this.key = key;
        return this;
    }
    public String getKey() {
        return this.key;
    }

    public RealNameContactData setProductContacts(java.util.List<RealNameContactDataProductContacts> productContacts) {
        this.productContacts = productContacts;
        return this;
    }
    public java.util.List<RealNameContactDataProductContacts> getProductContacts() {
        return this.productContacts;
    }

    public RealNameContactData setRealNameCredentials(java.util.List<RealNameContactDataRealNameCredentials> realNameCredentials) {
        this.realNameCredentials = realNameCredentials;
        return this;
    }
    public java.util.List<RealNameContactDataRealNameCredentials> getRealNameCredentials() {
        return this.realNameCredentials;
    }

    public RealNameContactData setRealNameEvidence(RealNameContactDataRealNameEvidence realNameEvidence) {
        this.realNameEvidence = realNameEvidence;
        return this;
    }
    public RealNameContactDataRealNameEvidence getRealNameEvidence() {
        return this.realNameEvidence;
    }

    public static class RealNameContactDataContactor extends TeaModel {
        /**
         * <p>The address in English.</p>
         * 
         * <strong>example:</strong>
         * <p>1 Example Road</p>
         */
        @NameInMap("Address")
        public String address;

        /**
         * <p>The city in English.</p>
         * 
         * <strong>example:</strong>
         * <p>Hangzhou</p>
         */
        @NameInMap("City")
        public String city;

        /**
         * <p>The pinyin of the registrant name.</p>
         * 
         * <strong>example:</strong>
         * <p>Shi Li Ke Ji You Xian Gong Si</p>
         */
        @NameInMap("CompanyPinyin")
        public String companyPinyin;

        /**
         * <p>The abbreviation of the registrant name.</p>
         * 
         * <strong>example:</strong>
         * <p>SLKJ</p>
         */
        @NameInMap("CompanySuoxie")
        public String companySuoxie;

        /**
         * <p>The organization type.</p>
         * 
         * <strong>example:</strong>
         * <p>S18</p>
         */
        @NameInMap("CompanyType")
        public String companyType;

        /**
         * <p>The country or region code.</p>
         * 
         * <strong>example:</strong>
         * <p>CN</p>
         */
        @NameInMap("Country")
        public String country;

        /**
         * <p>The email address of the new registrant.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="mailto:holder@example.com">holder@example.com</a></p>
         */
        @NameInMap("Email")
        public String email;

        /**
         * <p>The international area code of the fax number.</p>
         * 
         * <strong>example:</strong>
         * <p>86</p>
         */
        @NameInMap("FaxArea")
        public String faxArea;

        /**
         * <p>The fax extension number.</p>
         * 
         * <strong>example:</strong>
         * <p>1234</p>
         */
        @NameInMap("FaxExt")
        public String faxExt;

        /**
         * <p>The fax number.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000</p>
         */
        @NameInMap("FaxNumber")
        public String faxNumber;

        /**
         * <p>The regional area code of the fax number.</p>
         * 
         * <strong>example:</strong>
         * <p>571</p>
         */
        @NameInMap("FaxZone")
        public String faxZone;

        /**
         * <p>The first name of the contact in English.</p>
         * 
         * <strong>example:</strong>
         * <p>Example</p>
         */
        @NameInMap("FirstName")
        public String firstName;

        /**
         * <p>The last name of the contact in English.</p>
         * 
         * <strong>example:</strong>
         * <p>Li</p>
         */
        @NameInMap("LastName")
        public String lastName;

        /**
         * <p>The person in charge.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample person in charge</p>
         */
        @NameInMap("Leader")
        public String leader;

        /**
         * <p>The mobile phone number.</p>
         * 
         * <strong>example:</strong>
         * <p>1380000****</p>
         */
        @NameInMap("Mobile")
        public String mobile;

        /**
         * <p>The postal code.</p>
         * 
         * <strong>example:</strong>
         * <p>310000</p>
         */
        @NameInMap("PostalCode")
        public String postalCode;

        /**
         * <p>The province in English.</p>
         * 
         * <strong>example:</strong>
         * <p>Zhejiang</p>
         */
        @NameInMap("Province")
        public String province;

        /**
         * <p>The purpose of the domain name.</p>
         * 
         * <strong>example:</strong>
         * <p>Corporate website</p>
         */
        @NameInMap("Purpose")
        public String purpose;

        /**
         * <p>The name of the registrant in English.</p>
         * 
         * <strong>example:</strong>
         * <p>Example Technology Co., Ltd.</p>
         */
        @NameInMap("RegistrantOrganization")
        public String registrantOrganization;

        /**
         * <p>The registrant type. Valid values: 1: Individual. 2: Enterprise.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("RegistrantType")
        public String registrantType;

        /**
         * <p>The international area code of the telephone number.</p>
         * 
         * <strong>example:</strong>
         * <p>86</p>
         */
        @NameInMap("TelArea")
        public String telArea;

        /**
         * <p>The telephone extension number.</p>
         * 
         * <strong>example:</strong>
         * <p>1234</p>
         */
        @NameInMap("TelExt")
        public String telExt;

        /**
         * <p>The regional area code of the telephone number.</p>
         * 
         * <strong>example:</strong>
         * <p>571</p>
         */
        @NameInMap("TelZone")
        public String telZone;

        /**
         * <p>The telephone number.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000</p>
         */
        @NameInMap("Telephone")
        public String telephone;

        /**
         * <p>The website address.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://www.example.com">https://www.example.com</a></p>
         */
        @NameInMap("Url")
        public String url;

        /**
         * <p>The address in Chinese.</p>
         * 
         * <strong>example:</strong>
         * <p>示例路 1 号</p>
         */
        @NameInMap("ZhAddress")
        public String zhAddress;

        /**
         * <p>The city in Chinese.</p>
         * 
         * <strong>example:</strong>
         * <p>杭州</p>
         */
        @NameInMap("ZhCity")
        public String zhCity;

        /**
         * <p>The province in Chinese.</p>
         * 
         * <strong>example:</strong>
         * <p>浙江</p>
         */
        @NameInMap("ZhProvince")
        public String zhProvince;

        /**
         * <p>The name of the contact in Chinese.</p>
         * 
         * <strong>example:</strong>
         * <p>示例联系人</p>
         */
        @NameInMap("ZhRegistrantName")
        public String zhRegistrantName;

        /**
         * <p>The name of the registrant in Chinese.</p>
         * 
         * <strong>example:</strong>
         * <p>示例科技有限公司</p>
         */
        @NameInMap("ZhRegistrantOrganization")
        public String zhRegistrantOrganization;

        public static RealNameContactDataContactor build(java.util.Map<String, ?> map) throws Exception {
            RealNameContactDataContactor self = new RealNameContactDataContactor();
            return TeaModel.build(map, self);
        }

        public RealNameContactDataContactor setAddress(String address) {
            this.address = address;
            return this;
        }
        public String getAddress() {
            return this.address;
        }

        public RealNameContactDataContactor setCity(String city) {
            this.city = city;
            return this;
        }
        public String getCity() {
            return this.city;
        }

        public RealNameContactDataContactor setCompanyPinyin(String companyPinyin) {
            this.companyPinyin = companyPinyin;
            return this;
        }
        public String getCompanyPinyin() {
            return this.companyPinyin;
        }

        public RealNameContactDataContactor setCompanySuoxie(String companySuoxie) {
            this.companySuoxie = companySuoxie;
            return this;
        }
        public String getCompanySuoxie() {
            return this.companySuoxie;
        }

        public RealNameContactDataContactor setCompanyType(String companyType) {
            this.companyType = companyType;
            return this;
        }
        public String getCompanyType() {
            return this.companyType;
        }

        public RealNameContactDataContactor setCountry(String country) {
            this.country = country;
            return this;
        }
        public String getCountry() {
            return this.country;
        }

        public RealNameContactDataContactor setEmail(String email) {
            this.email = email;
            return this;
        }
        public String getEmail() {
            return this.email;
        }

        public RealNameContactDataContactor setFaxArea(String faxArea) {
            this.faxArea = faxArea;
            return this;
        }
        public String getFaxArea() {
            return this.faxArea;
        }

        public RealNameContactDataContactor setFaxExt(String faxExt) {
            this.faxExt = faxExt;
            return this;
        }
        public String getFaxExt() {
            return this.faxExt;
        }

        public RealNameContactDataContactor setFaxNumber(String faxNumber) {
            this.faxNumber = faxNumber;
            return this;
        }
        public String getFaxNumber() {
            return this.faxNumber;
        }

        public RealNameContactDataContactor setFaxZone(String faxZone) {
            this.faxZone = faxZone;
            return this;
        }
        public String getFaxZone() {
            return this.faxZone;
        }

        public RealNameContactDataContactor setFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }
        public String getFirstName() {
            return this.firstName;
        }

        public RealNameContactDataContactor setLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }
        public String getLastName() {
            return this.lastName;
        }

        public RealNameContactDataContactor setLeader(String leader) {
            this.leader = leader;
            return this;
        }
        public String getLeader() {
            return this.leader;
        }

        public RealNameContactDataContactor setMobile(String mobile) {
            this.mobile = mobile;
            return this;
        }
        public String getMobile() {
            return this.mobile;
        }

        public RealNameContactDataContactor setPostalCode(String postalCode) {
            this.postalCode = postalCode;
            return this;
        }
        public String getPostalCode() {
            return this.postalCode;
        }

        public RealNameContactDataContactor setProvince(String province) {
            this.province = province;
            return this;
        }
        public String getProvince() {
            return this.province;
        }

        public RealNameContactDataContactor setPurpose(String purpose) {
            this.purpose = purpose;
            return this;
        }
        public String getPurpose() {
            return this.purpose;
        }

        public RealNameContactDataContactor setRegistrantOrganization(String registrantOrganization) {
            this.registrantOrganization = registrantOrganization;
            return this;
        }
        public String getRegistrantOrganization() {
            return this.registrantOrganization;
        }

        public RealNameContactDataContactor setRegistrantType(String registrantType) {
            this.registrantType = registrantType;
            return this;
        }
        public String getRegistrantType() {
            return this.registrantType;
        }

        public RealNameContactDataContactor setTelArea(String telArea) {
            this.telArea = telArea;
            return this;
        }
        public String getTelArea() {
            return this.telArea;
        }

        public RealNameContactDataContactor setTelExt(String telExt) {
            this.telExt = telExt;
            return this;
        }
        public String getTelExt() {
            return this.telExt;
        }

        public RealNameContactDataContactor setTelZone(String telZone) {
            this.telZone = telZone;
            return this;
        }
        public String getTelZone() {
            return this.telZone;
        }

        public RealNameContactDataContactor setTelephone(String telephone) {
            this.telephone = telephone;
            return this;
        }
        public String getTelephone() {
            return this.telephone;
        }

        public RealNameContactDataContactor setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

        public RealNameContactDataContactor setZhAddress(String zhAddress) {
            this.zhAddress = zhAddress;
            return this;
        }
        public String getZhAddress() {
            return this.zhAddress;
        }

        public RealNameContactDataContactor setZhCity(String zhCity) {
            this.zhCity = zhCity;
            return this;
        }
        public String getZhCity() {
            return this.zhCity;
        }

        public RealNameContactDataContactor setZhProvince(String zhProvince) {
            this.zhProvince = zhProvince;
            return this;
        }
        public String getZhProvince() {
            return this.zhProvince;
        }

        public RealNameContactDataContactor setZhRegistrantName(String zhRegistrantName) {
            this.zhRegistrantName = zhRegistrantName;
            return this;
        }
        public String getZhRegistrantName() {
            return this.zhRegistrantName;
        }

        public RealNameContactDataContactor setZhRegistrantOrganization(String zhRegistrantOrganization) {
            this.zhRegistrantOrganization = zhRegistrantOrganization;
            return this;
        }
        public String getZhRegistrantOrganization() {
            return this.zhRegistrantOrganization;
        }

    }

    public static class RealNameContactDataProductContacts extends TeaModel {
        /**
         * <p>The extension fields for the suffix and applicable product, passed as a JSON object while retaining the value types and nested structure.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;nexusCategory&quot;:&quot;C21&quot;,&quot;appPurpose&quot;:&quot;P2&quot;}</p>
         */
        @NameInMap("Extensions")
        public java.util.Map<String, ?> extensions;

        /**
         * <p>The optional target product ID. An empty value indicates general information for the suffix, and a non-empty value indicates product-specific information.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("ProductId")
        public String productId;

        /**
         * <p>The full domain name suffix without a leading dot, such as com and com.cn.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>us</p>
         */
        @NameInMap("Suffix")
        public String suffix;

        public static RealNameContactDataProductContacts build(java.util.Map<String, ?> map) throws Exception {
            RealNameContactDataProductContacts self = new RealNameContactDataProductContacts();
            return TeaModel.build(map, self);
        }

        public RealNameContactDataProductContacts setExtensions(java.util.Map<String, ?> extensions) {
            this.extensions = extensions;
            return this;
        }
        public java.util.Map<String, ?> getExtensions() {
            return this.extensions;
        }

        public RealNameContactDataProductContacts setProductId(String productId) {
            this.productId = productId;
            return this;
        }
        public String getProductId() {
            return this.productId;
        }

        public RealNameContactDataProductContacts setSuffix(String suffix) {
            this.suffix = suffix;
            return this;
        }
        public String getSuffix() {
            return this.suffix;
        }

    }

    public static class RealNameContactDataRealNameCredentials extends TeaModel {
        /**
         * <p>The standard Base64 content of the original file bytes, encoded in a single line.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+aR2kAAAAASUVORK5CYII=</p>
         */
        @NameInMap("CredentialsFileContent")
        public String credentialsFileContent;

        /**
         * <p>The file name of the material, including the file name extension. This parameter is optional if the original material has no name.</p>
         * 
         * <strong>example:</strong>
         * <p>business-license.png</p>
         */
        @NameInMap("CredentialsFileName")
        public String credentialsFileName;

        /**
         * <p>The certificate number. This parameter is optional for SQB and QT, but required for other types.</p>
         * 
         * <strong>example:</strong>
         * <p>91330000**********</p>
         */
        @NameInMap("CredentialsNo")
        public String credentialsNo;

        /**
         * <p>The code of the original certificate type, validated against the types supported by the common module.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>YYZZ</p>
         */
        @NameInMap("CredentialsType")
        public String credentialsType;

        /**
         * <p>The existing certificate purpose for the current material. For registration, you can pass SUBJECT, CONTACT, or SUPPLEMENT. This parameter is optional if missing.</p>
         * 
         * <strong>example:</strong>
         * <p>SUBJECT</p>
         */
        @NameInMap("RealNameRole")
        public String realNameRole;

        public static RealNameContactDataRealNameCredentials build(java.util.Map<String, ?> map) throws Exception {
            RealNameContactDataRealNameCredentials self = new RealNameContactDataRealNameCredentials();
            return TeaModel.build(map, self);
        }

        public RealNameContactDataRealNameCredentials setCredentialsFileContent(String credentialsFileContent) {
            this.credentialsFileContent = credentialsFileContent;
            return this;
        }
        public String getCredentialsFileContent() {
            return this.credentialsFileContent;
        }

        public RealNameContactDataRealNameCredentials setCredentialsFileName(String credentialsFileName) {
            this.credentialsFileName = credentialsFileName;
            return this;
        }
        public String getCredentialsFileName() {
            return this.credentialsFileName;
        }

        public RealNameContactDataRealNameCredentials setCredentialsNo(String credentialsNo) {
            this.credentialsNo = credentialsNo;
            return this;
        }
        public String getCredentialsNo() {
            return this.credentialsNo;
        }

        public RealNameContactDataRealNameCredentials setCredentialsType(String credentialsType) {
            this.credentialsType = credentialsType;
            return this;
        }
        public String getCredentialsType() {
            return this.credentialsType;
        }

        public RealNameContactDataRealNameCredentials setRealNameRole(String realNameRole) {
            this.realNameRole = realNameRole;
            return this;
        }
        public String getRealNameRole() {
            return this.realNameRole;
        }

    }

    public static class RealNameContactDataRealNameEvidenceResults extends TeaModel {
        /**
         * <p>The actual audit channel. Available successful results must include the channel.</p>
         * 
         * <strong>example:</strong>
         * <p>cn</p>
         */
        @NameInMap("AuditInterface")
        public String auditInterface;

        /**
         * <p>The failure category of the original audit result.</p>
         * 
         * <strong>example:</strong>
         * <p>RealNameVerificationFailed</p>
         */
        @NameInMap("ErrorCode")
        public String errorCode;

        /**
         * <p>The security failure description of the original audit result.</p>
         * 
         * <strong>example:</strong>
         * <p>Real-name verification failed</p>
         */
        @NameInMap("ErrorMessage")
        public String errorMessage;

        /**
         * <p>The IANA ID of the registrar, keeping the actual value.</p>
         * 
         * <strong>example:</strong>
         * <p>1599</p>
         */
        @NameInMap("IanaId")
        public Integer ianaId;

        /**
         * <p>The registry contact ID of the successful result.</p>
         * 
         * <strong>example:</strong>
         * <p>EXAMPLE-REGISTRANT</p>
         */
        @NameInMap("RegistrantId")
        public String registrantId;

        /**
         * <p>The initial audit status, which uses the Basic result.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("RegistrarAuditStatus")
        public String registrarAuditStatus;

        /**
         * <p>The registry to which the real-name verification result applies, such as cnnic and cnnic_intl.</p>
         * 
         * <strong>example:</strong>
         * <p>cnnic</p>
         */
        @NameInMap("Registry")
        public String registry;

        /**
         * <p>The identifier of the actual audit result. This parameter is optional if the result is not generated or is missing historically.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789</p>
         */
        @NameInMap("ResultId")
        public String resultId;

        /**
         * <p>The real-name verification code of the successful result.</p>
         * 
         * <strong>example:</strong>
         * <p>EXAMPLE-RNVC</p>
         */
        @NameInMap("Rnvc")
        public String rnvc;

        /**
         * <p>The actual audit stage of the audit target.</p>
         * 
         * <strong>example:</strong>
         * <p>COMPLETED</p>
         */
        @NameInMap("Stage")
        public String stage;

        /**
         * <p>The result status of the audit target, which uses the status values of Basic.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The vendor contact ID of the successful result.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678</p>
         */
        @NameInMap("VspContactId")
        public String vspContactId;

        public static RealNameContactDataRealNameEvidenceResults build(java.util.Map<String, ?> map) throws Exception {
            RealNameContactDataRealNameEvidenceResults self = new RealNameContactDataRealNameEvidenceResults();
            return TeaModel.build(map, self);
        }

        public RealNameContactDataRealNameEvidenceResults setAuditInterface(String auditInterface) {
            this.auditInterface = auditInterface;
            return this;
        }
        public String getAuditInterface() {
            return this.auditInterface;
        }

        public RealNameContactDataRealNameEvidenceResults setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public RealNameContactDataRealNameEvidenceResults setErrorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }
        public String getErrorMessage() {
            return this.errorMessage;
        }

        public RealNameContactDataRealNameEvidenceResults setIanaId(Integer ianaId) {
            this.ianaId = ianaId;
            return this;
        }
        public Integer getIanaId() {
            return this.ianaId;
        }

        public RealNameContactDataRealNameEvidenceResults setRegistrantId(String registrantId) {
            this.registrantId = registrantId;
            return this;
        }
        public String getRegistrantId() {
            return this.registrantId;
        }

        public RealNameContactDataRealNameEvidenceResults setRegistrarAuditStatus(String registrarAuditStatus) {
            this.registrarAuditStatus = registrarAuditStatus;
            return this;
        }
        public String getRegistrarAuditStatus() {
            return this.registrarAuditStatus;
        }

        public RealNameContactDataRealNameEvidenceResults setRegistry(String registry) {
            this.registry = registry;
            return this;
        }
        public String getRegistry() {
            return this.registry;
        }

        public RealNameContactDataRealNameEvidenceResults setResultId(String resultId) {
            this.resultId = resultId;
            return this;
        }
        public String getResultId() {
            return this.resultId;
        }

        public RealNameContactDataRealNameEvidenceResults setRnvc(String rnvc) {
            this.rnvc = rnvc;
            return this;
        }
        public String getRnvc() {
            return this.rnvc;
        }

        public RealNameContactDataRealNameEvidenceResults setStage(String stage) {
            this.stage = stage;
            return this;
        }
        public String getStage() {
            return this.stage;
        }

        public RealNameContactDataRealNameEvidenceResults setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public RealNameContactDataRealNameEvidenceResults setVspContactId(String vspContactId) {
            this.vspContactId = vspContactId;
            return this;
        }
        public String getVspContactId() {
            return this.vspContactId;
        }

    }

    public static class RealNameContactDataRealNameEvidence extends TeaModel {
        /**
         * <p>The real-name verification results for each audit target, passed as a JSON array.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("Results")
        public java.util.List<RealNameContactDataRealNameEvidenceResults> results;

        /**
         * <p>The status of the entire set of real-name verification results, which uses the status values of Basic.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("Status")
        public String status;

        public static RealNameContactDataRealNameEvidence build(java.util.Map<String, ?> map) throws Exception {
            RealNameContactDataRealNameEvidence self = new RealNameContactDataRealNameEvidence();
            return TeaModel.build(map, self);
        }

        public RealNameContactDataRealNameEvidence setResults(java.util.List<RealNameContactDataRealNameEvidenceResults> results) {
            this.results = results;
            return this;
        }
        public java.util.List<RealNameContactDataRealNameEvidenceResults> getResults() {
            return this.results;
        }

        public RealNameContactDataRealNameEvidence setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}

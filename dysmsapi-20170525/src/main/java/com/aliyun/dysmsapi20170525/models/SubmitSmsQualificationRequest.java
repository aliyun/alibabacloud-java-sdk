// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class SubmitSmsQualificationRequest extends TeaModel {
    /**
     * <p>The validity period of the administrator&quot;s ID card. Format: YYYY-MM-DD~YYYY-MM-DD.</p>
     * <blockquote>
     * <p>If the ID card has a long-term validity period, you can enter 2099-12-31 as the end date.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2023-01-01~2033-01-01</p>
     */
    @NameInMap("AdminIDCardExpDate")
    public String adminIDCardExpDate;

    /**
     * <p>The front-side photo of the administrator&quot;s ID card (the side with the national emblem). Only JPG, PNG, GIF, and JPEG formats are supported. The image size cannot exceed 5 MB. Enter the file path parameter of the file uploaded to OSS. The name of the file to be uploaded cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects</a>.</p>
     * <blockquote>
     * <p>Notice: 
     * The color original of the certificate does not need to be stamped. If you upload a photocopy or a black-and-white photo, you must affix the official red seal of the enterprise on the photocopy and upload the photo.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456/111.png</p>
     */
    @NameInMap("AdminIDCardFrontFace")
    public String adminIDCardFrontFace;

    /**
     * <p>The ID card number of the administrator.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>511391********5123</p>
     */
    @NameInMap("AdminIDCardNo")
    public String adminIDCardNo;

    /**
     * <p>The back-side photo of the administrator&quot;s ID card (the side with the portrait). Only JPG, PNG, GIF, and JPEG formats are supported. The image size cannot exceed 5 MB. Enter the file path parameter of the file uploaded to OSS. The name of the file to be uploaded cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects</a>.</p>
     * <blockquote>
     * <p>Notice: 
     * The color original of the certificate does not need to be stamped. If you upload a photocopy or a black-and-white photo, you must affix the official red seal of the enterprise on the photocopy and upload the photo.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456/111.png</p>
     */
    @NameInMap("AdminIDCardPic")
    public String adminIDCardPic;

    /**
     * <p>The type of the administrator&quot;s ID card. Valid values:</p>
     * <ul>
     * <li>identityCard: Resident identity card.</li>
     * <li>passport: Passport.</li>
     * <li>homeReturnPermit: Mainland Travel Permit for Hong Kong and Macao Residents.</li>
     * <li>TaiwanCompatriotPermit: Mainland Travel Permit for Taiwan Residents.</li>
     * <li>residencePermit: Residence Permit for Hong Kong, Macao, and Taiwan Residents.</li>
     * <li>other: Other.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>identityCard</p>
     */
    @NameInMap("AdminIDCardType")
    public String adminIDCardType;

    /**
     * <p>The name of the administrator. The length cannot exceed 50 characters. <strong>Under the current <a href="https://help.aliyun.com/document_detail/2873145.html">real-name registration requirements for SMS signatures</a>, if the same administrator applies for qualifications for multiple different enterprises, the registration will fail. Ensure one administrator per enterprise to improve the registration success rate.</strong></p>
     * <blockquote>
     * <p>The administrator (also known as the handler) refers to the person who logs on to the Alibaba Cloud account and manages the SMS business. Generally, this is the operations personnel who manages the qualifications, signatures, and templates under this Alibaba Cloud account and sends SMS messages, and whose mobile phone number can receive verification codes. The administrator is not necessarily the administrator of this Alibaba Cloud account, and the administrator can be the same person as the legal person of the enterprise.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Li Hua</p>
     */
    @NameInMap("AdminName")
    public String adminName;

    /**
     * <p>The mobile phone number of the administrator. Format: +, +86, 0086, 86, or a mobile phone number without any prefix, such as 1390000****.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>137****1234</p>
     */
    @NameInMap("AdminPhoneNo")
    public String adminPhoneNo;

    /**
     * <p>The enterprise business license information. This parameter is required when <code>UseBySelf</code> is set to <code>false</code> (third-party use).</p>
     * <blockquote>
     * <ul>
     * <li>According to the real-name registration and regulatory requirements of carriers, provide the relevant field information. Otherwise, the probability of review failure or carrier registration failure significantly increases.</li>
     * </ul>
     * </blockquote>
     */
    @NameInMap("BusinessLicensePics")
    public java.util.List<SubmitSmsQualificationRequestBusinessLicensePics> businessLicensePics;

    /**
     * <p>The validity period of the business license. Format: YYYY-MM-DD~YYYY-MM-DD.</p>
     * <blockquote>
     * <p>If the certificate has a long-term validity period, you can enter 2099-12-31 as the end date.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2023-01-01~2033-01-01</p>
     */
    @NameInMap("BussinessLicenseExpDate")
    public String bussinessLicenseExpDate;

    /**
     * <p>The mobile phone verification code. Call the <a href="~~RequiredPhoneCode~~">RequiredPhoneCode</a> operation and pass in the <strong>administrator&quot;s mobile phone number</strong>, and then enter the received SMS verification code here.</p>
     * <blockquote>
     * <p>You can use <a href="~~ValidPhoneCode~~">ValidPhoneCode</a> to verify whether the SMS verification code is correct before passing it in.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1234</p>
     */
    @NameInMap("CertifyCode")
    public String certifyCode;

    /**
     * <p>The enterprise name. Supported symbols include the middle dot <code>·</code>, Chinese brackets <code>【】</code> and <code>（）</code>, English parentheses <code>()</code>, and spaces. Other symbols or pure digits are not allowed. The length cannot exceed 150 characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud Communications Co., Ltd</p>
     */
    @NameInMap("CompanyName")
    public String companyName;

    /**
     * <p>The type of the enterprise. Valid values:</p>
     * <ul>
     * <li><p>COMPANY: Enterprise.</p>
     * </li>
     * <li><p>NON_PROFIT_ORGANIZATION: Government agency or public institution.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>COMPANY</p>
     */
    @NameInMap("CompanyType")
    public String companyType;

    /**
     * <p>The ID card number of the legal representative.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>511391********5123</p>
     */
    @NameInMap("LegalPersonIDCardNo")
    public String legalPersonIDCardNo;

    /**
     * <p>The type of the legal representative&quot;s ID card. Valid values:</p>
     * <ul>
     * <li>identityCard: Resident identity card.</li>
     * <li>passport: Passport.</li>
     * <li>homeReturnPermit: Mainland Travel Permit for Hong Kong and Macao Residents.</li>
     * <li>TaiwanCompatriotPermit: Mainland Travel Permit for Taiwan Residents.</li>
     * <li>residencePermit: Residence Permit for Hong Kong, Macao, and Taiwan Residents.</li>
     * <li>other: Other.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>identityCard</p>
     */
    @NameInMap("LegalPersonIDCardType")
    public String legalPersonIDCardType;

    /**
     * <p>The back-side photo of the legal representative&quot;s ID card (the side with the portrait). Only JPG, PNG, GIF, and JPEG formats are supported. The image size cannot exceed 5 MB. Enter the file path parameter of the file uploaded to OSS. The name of the file to be uploaded cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects</a>.</p>
     * <blockquote>
     * <p>The system verifies the information based on the legal person&quot;s name and ID card number you entered. If the verification fails, you must upload the photo of the legal representative&quot;s ID card.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>123456/111.png</p>
     */
    @NameInMap("LegalPersonIdCardBackSide")
    public String legalPersonIdCardBackSide;

    /**
     * <p>The validity period of the legal representative&quot;s ID card. Format: YYYY-MM-DD~YYYY-MM-DD.</p>
     * <blockquote>
     * <p>If the ID card has a long-term validity period, you can enter 2099-12-31 as the end date.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2023-01-01~2033-01-01</p>
     */
    @NameInMap("LegalPersonIdCardEffTime")
    public String legalPersonIdCardEffTime;

    /**
     * <p>The front-side photo of the legal representative&quot;s ID card (the side with the national emblem). Only JPG, PNG, GIF, and JPEG formats are supported. The image size cannot exceed 5 MB. Enter the file path parameter of the file uploaded to OSS. The name of the file to be uploaded cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects</a>.</p>
     * <blockquote>
     * <p>The system verifies the information based on the legal person&quot;s name and ID card number you entered. If the verification fails, you must upload the photo of the legal representative&quot;s ID card.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>123456/111.png</p>
     */
    @NameInMap("LegalPersonIdCardFrontSide")
    public String legalPersonIdCardFrontSide;

    /**
     * <p>The name of the legal representative. The length cannot exceed 50 characters.</p>
     * <blockquote>
     * <ul>
     * <li>If the organization certificate does not contain information about the legal representative but contains information about the person in charge or chief representative, prepare the ID card photo of the corresponding person in charge or chief representative on the certificate.</li>
     * <li>If the organization certificate does not contain information about the legal representative or any person in charge, prepare the name and ID card photo of the main person in charge of the business.</li>
     * </ul>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Li Hua</p>
     */
    @NameInMap("LegalPersonName")
    public String legalPersonName;

    /**
     * <p>The unified social credit code. The length cannot exceed 150 characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>910X********0012</p>
     */
    @NameInMap("OrganizationCode")
    public String organizationCode;

    /**
     * <p>Additional materials. If you have other certificates, remark materials, or photos, you can upload them here.</p>
     */
    @NameInMap("OtherFiles")
    public java.util.List<SubmitSmsQualificationRequestOtherFiles> otherFiles;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The name of the qualification. It is used to manage and distinguish multiple qualifications you apply for and does not appear in SMS content. The name cannot be the same as an existing qualification name. It supports only Chinese characters, English letters, or a combination of letters and digits. Symbols and pure digits are not supported. The length cannot exceed 100 characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud Communications Co., Ltd. qualification Li Hua</p>
     */
    @NameInMap("QualificationName")
    public String qualificationName;

    /**
     * <p>The remarks. If you have other information to explain or need to leave notes for the qualification verification personnel, you can add a description here.</p>
     * 
     * <strong>example:</strong>
     * <p>None</p>
     */
    @NameInMap("Remark")
    public String remark;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The purpose of the qualification application. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: <strong>Self-use</strong>. The entity to which the signature belongs is the same as the entity that has completed the real-name verification for this account.</li>
     * <li><strong>false</strong>: <strong>Third-party use</strong>. The entity to which the signature belongs is different from the entity that has completed the real-name verification for this account.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("UseBySelf")
    public Boolean useBySelf;

    /**
     * <p>Qualification authorization. Specifies whether you agree to share qualifications with other Cloud Communications products (such as domestic voice and domestic number privacy protection). Qualifications can be shared and reused only when you apply for a <strong>self-use qualification</strong> and the qualification information <strong>is consistent with the enterprise information verified for the current Alibaba Cloud account</strong>. It is invalid in other cases. Valid values:</p>
     * <ul>
     * <li>true: Agree. Your qualification information can be invoked during the qualification verification phase of other Cloud Communications products, exempting you from repeated verification.</li>
     * <li>false: Disagree.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("WhetherShare")
    public Boolean whetherShare;

    public static SubmitSmsQualificationRequest build(java.util.Map<String, ?> map) throws Exception {
        SubmitSmsQualificationRequest self = new SubmitSmsQualificationRequest();
        return TeaModel.build(map, self);
    }

    public SubmitSmsQualificationRequest setAdminIDCardExpDate(String adminIDCardExpDate) {
        this.adminIDCardExpDate = adminIDCardExpDate;
        return this;
    }
    public String getAdminIDCardExpDate() {
        return this.adminIDCardExpDate;
    }

    public SubmitSmsQualificationRequest setAdminIDCardFrontFace(String adminIDCardFrontFace) {
        this.adminIDCardFrontFace = adminIDCardFrontFace;
        return this;
    }
    public String getAdminIDCardFrontFace() {
        return this.adminIDCardFrontFace;
    }

    public SubmitSmsQualificationRequest setAdminIDCardNo(String adminIDCardNo) {
        this.adminIDCardNo = adminIDCardNo;
        return this;
    }
    public String getAdminIDCardNo() {
        return this.adminIDCardNo;
    }

    public SubmitSmsQualificationRequest setAdminIDCardPic(String adminIDCardPic) {
        this.adminIDCardPic = adminIDCardPic;
        return this;
    }
    public String getAdminIDCardPic() {
        return this.adminIDCardPic;
    }

    public SubmitSmsQualificationRequest setAdminIDCardType(String adminIDCardType) {
        this.adminIDCardType = adminIDCardType;
        return this;
    }
    public String getAdminIDCardType() {
        return this.adminIDCardType;
    }

    public SubmitSmsQualificationRequest setAdminName(String adminName) {
        this.adminName = adminName;
        return this;
    }
    public String getAdminName() {
        return this.adminName;
    }

    public SubmitSmsQualificationRequest setAdminPhoneNo(String adminPhoneNo) {
        this.adminPhoneNo = adminPhoneNo;
        return this;
    }
    public String getAdminPhoneNo() {
        return this.adminPhoneNo;
    }

    public SubmitSmsQualificationRequest setBusinessLicensePics(java.util.List<SubmitSmsQualificationRequestBusinessLicensePics> businessLicensePics) {
        this.businessLicensePics = businessLicensePics;
        return this;
    }
    public java.util.List<SubmitSmsQualificationRequestBusinessLicensePics> getBusinessLicensePics() {
        return this.businessLicensePics;
    }

    public SubmitSmsQualificationRequest setBussinessLicenseExpDate(String bussinessLicenseExpDate) {
        this.bussinessLicenseExpDate = bussinessLicenseExpDate;
        return this;
    }
    public String getBussinessLicenseExpDate() {
        return this.bussinessLicenseExpDate;
    }

    public SubmitSmsQualificationRequest setCertifyCode(String certifyCode) {
        this.certifyCode = certifyCode;
        return this;
    }
    public String getCertifyCode() {
        return this.certifyCode;
    }

    public SubmitSmsQualificationRequest setCompanyName(String companyName) {
        this.companyName = companyName;
        return this;
    }
    public String getCompanyName() {
        return this.companyName;
    }

    public SubmitSmsQualificationRequest setCompanyType(String companyType) {
        this.companyType = companyType;
        return this;
    }
    public String getCompanyType() {
        return this.companyType;
    }

    public SubmitSmsQualificationRequest setLegalPersonIDCardNo(String legalPersonIDCardNo) {
        this.legalPersonIDCardNo = legalPersonIDCardNo;
        return this;
    }
    public String getLegalPersonIDCardNo() {
        return this.legalPersonIDCardNo;
    }

    public SubmitSmsQualificationRequest setLegalPersonIDCardType(String legalPersonIDCardType) {
        this.legalPersonIDCardType = legalPersonIDCardType;
        return this;
    }
    public String getLegalPersonIDCardType() {
        return this.legalPersonIDCardType;
    }

    public SubmitSmsQualificationRequest setLegalPersonIdCardBackSide(String legalPersonIdCardBackSide) {
        this.legalPersonIdCardBackSide = legalPersonIdCardBackSide;
        return this;
    }
    public String getLegalPersonIdCardBackSide() {
        return this.legalPersonIdCardBackSide;
    }

    public SubmitSmsQualificationRequest setLegalPersonIdCardEffTime(String legalPersonIdCardEffTime) {
        this.legalPersonIdCardEffTime = legalPersonIdCardEffTime;
        return this;
    }
    public String getLegalPersonIdCardEffTime() {
        return this.legalPersonIdCardEffTime;
    }

    public SubmitSmsQualificationRequest setLegalPersonIdCardFrontSide(String legalPersonIdCardFrontSide) {
        this.legalPersonIdCardFrontSide = legalPersonIdCardFrontSide;
        return this;
    }
    public String getLegalPersonIdCardFrontSide() {
        return this.legalPersonIdCardFrontSide;
    }

    public SubmitSmsQualificationRequest setLegalPersonName(String legalPersonName) {
        this.legalPersonName = legalPersonName;
        return this;
    }
    public String getLegalPersonName() {
        return this.legalPersonName;
    }

    public SubmitSmsQualificationRequest setOrganizationCode(String organizationCode) {
        this.organizationCode = organizationCode;
        return this;
    }
    public String getOrganizationCode() {
        return this.organizationCode;
    }

    public SubmitSmsQualificationRequest setOtherFiles(java.util.List<SubmitSmsQualificationRequestOtherFiles> otherFiles) {
        this.otherFiles = otherFiles;
        return this;
    }
    public java.util.List<SubmitSmsQualificationRequestOtherFiles> getOtherFiles() {
        return this.otherFiles;
    }

    public SubmitSmsQualificationRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public SubmitSmsQualificationRequest setQualificationName(String qualificationName) {
        this.qualificationName = qualificationName;
        return this;
    }
    public String getQualificationName() {
        return this.qualificationName;
    }

    public SubmitSmsQualificationRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public SubmitSmsQualificationRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public SubmitSmsQualificationRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public SubmitSmsQualificationRequest setUseBySelf(Boolean useBySelf) {
        this.useBySelf = useBySelf;
        return this;
    }
    public Boolean getUseBySelf() {
        return this.useBySelf;
    }

    public SubmitSmsQualificationRequest setWhetherShare(Boolean whetherShare) {
        this.whetherShare = whetherShare;
        return this;
    }
    public Boolean getWhetherShare() {
        return this.whetherShare;
    }

    public static class SubmitSmsQualificationRequestBusinessLicensePics extends TeaModel {
        /**
         * <p>The business license image. Only JPG, PNG, GIF, and JPEG formats are supported. The image size cannot exceed 5 MB. Enter the file path parameter of the file uploaded to OSS. The name of the file to be uploaded cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects</a>.</p>
         * <blockquote>
         * <p>Notice: </p>
         * </blockquote>
         * <p>The color original of the certificate does not need to be stamped. If you upload a photocopy or a black-and-white photo, you must affix the official red seal of the enterprise on the photocopy and upload the photo.</p>
         * 
         * <strong>example:</strong>
         * <p>123456/111.png</p>
         */
        @NameInMap("LicensePic")
        public String licensePic;

        /**
         * <p>The type of the business license. Valid values:</p>
         * <ul>
         * <li>socialCreditLicense: Unified social credit code certificate.</li>
         * <li>businessLicense: Enterprise business license.</li>
         * <li>signLegalLicense: Legal person certificate of a public institution.</li>
         * <li>otherLicense: Other.</li>
         * </ul>
         * <p>Select one type to upload. The certificate must contain the enterprise name, unified social credit code, and certificate validity period.</p>
         * 
         * <strong>example:</strong>
         * <p>businessLicense</p>
         */
        @NameInMap("Type")
        public String type;

        public static SubmitSmsQualificationRequestBusinessLicensePics build(java.util.Map<String, ?> map) throws Exception {
            SubmitSmsQualificationRequestBusinessLicensePics self = new SubmitSmsQualificationRequestBusinessLicensePics();
            return TeaModel.build(map, self);
        }

        public SubmitSmsQualificationRequestBusinessLicensePics setLicensePic(String licensePic) {
            this.licensePic = licensePic;
            return this;
        }
        public String getLicensePic() {
            return this.licensePic;
        }

        public SubmitSmsQualificationRequestBusinessLicensePics setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class SubmitSmsQualificationRequestOtherFiles extends TeaModel {
        /**
         * <p>The additional material file. Only PNG, JPG, JPEG, DOC, DOCX, and PDF formats are supported. The file size cannot exceed 5 MB. Enter the file path parameter of the file uploaded to OSS. The name of the file to be uploaded cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>123456/111.png</p>
         */
        @NameInMap("LicensePic")
        public String licensePic;

        public static SubmitSmsQualificationRequestOtherFiles build(java.util.Map<String, ?> map) throws Exception {
            SubmitSmsQualificationRequestOtherFiles self = new SubmitSmsQualificationRequestOtherFiles();
            return TeaModel.build(map, self);
        }

        public SubmitSmsQualificationRequestOtherFiles setLicensePic(String licensePic) {
            this.licensePic = licensePic;
            return this;
        }
        public String getLicensePic() {
            return this.licensePic;
        }

    }

}

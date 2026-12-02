// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class UpdateSmsQualificationShrinkRequest extends TeaModel {
    /**
     * <p>The validity period of the administrator&quot;s ID card. Format: YYYY-MM-DD~YYYY-MM-DD.</p>
     * <blockquote>
     * <p>If the ID card has a long-term validity period, you can set the end date to 2099-12-31.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>2023-01-01~2033-01-01</p>
     */
    @NameInMap("AdminIDCardExpDate")
    public String adminIDCardExpDate;

    /**
     * <p>The front photo of the administrator&quot;s ID card (the side with the national emblem). Only JPG, PNG, GIF, and JPEG formats are supported. The image size cannot exceed 5 MB. Specify the file path of the image uploaded to OSS. The file name cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects to OSS</a>.</p>
     * <blockquote>
     * <p>Notice: 
     * Color originals of the certificate do not require a seal. If you upload a photocopy or a black-and-white photo, you must affix the official red seal of the enterprise on the photocopy and upload a photo of it.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>123456/111.png</p>
     */
    @NameInMap("AdminIDCardFrontFace")
    public String adminIDCardFrontFace;

    /**
     * <p>The ID card number of the administrator.</p>
     * 
     * <strong>example:</strong>
     * <p>511391********5123</p>
     */
    @NameInMap("AdminIDCardNo")
    public String adminIDCardNo;

    /**
     * <p>The back photo of the administrator&quot;s ID card (the side with the portrait). Only JPG, PNG, GIF, and JPEG formats are supported. The image size cannot exceed 5 MB. Specify the file path of the image uploaded to OSS. The file name cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects to OSS</a>.</p>
     * <blockquote>
     * <p>Notice: 
     * Color originals of the certificate do not require a seal. If you upload a photocopy or a black-and-white photo, you must affix the official red seal of the enterprise on the photocopy and upload a photo of it.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>123456/111.png</p>
     */
    @NameInMap("AdminIDCardPic")
    public String adminIDCardPic;

    /**
     * <p>The ID card type of the administrator. Valid values:</p>
     * <ul>
     * <li>identityCard: Resident identity card.</li>
     * <li>passport: Passport.</li>
     * <li>homeReturnPermit: Mainland Travel Permit for Hong Kong and Macao Residents.</li>
     * <li>TaiwanCompatriotPermit: Mainland Travel Permit for Taiwan Residents.</li>
     * <li>residencePermit: Residence Permit for Hong Kong, Macao, and Taiwan Residents.</li>
     * <li>other: Other.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>identityCard</p>
     */
    @NameInMap("AdminIDCardType")
    public String adminIDCardType;

    /**
     * <p>The name of the administrator.</p>
     * <blockquote>
     * <p>The administrator (also known as the handler) refers to the person who logs on to the Alibaba Cloud account and manages the SMS business. This is typically the operations personnel who manages the qualifications, signatures, and templates under the Alibaba Cloud account, sends SMS messages, and can receive verification codes on their mobile phone. The administrator is not necessarily the account administrator of the Alibaba Cloud account, and the administrator can be the same person as the legal representative of the enterprise.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>Li Hua</p>
     */
    @NameInMap("AdminName")
    public String adminName;

    /**
     * <p>The mobile phone number of the administrator. Format: a mobile phone number with the +, +86, 0086, or 86 prefix, or without any prefix, such as 1390000****.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>137********</p>
     */
    @NameInMap("AdminPhoneNo")
    public String adminPhoneNo;

    /**
     * <p>The enterprise business certificate information. This parameter is required when the purpose of the qualification to be modified is for third-party use.</p>
     */
    @NameInMap("BusinessLicensePics")
    public String businessLicensePicsShrink;

    /**
     * <p>The validity period of the business certificate. Format: YYYY-MM-DD~YYYY-MM-DD.</p>
     * <blockquote>
     * <p>If the certificate has a long-term validity period, you can set the end date to 2099-12-31.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>2023-01-01~2033-01-01</p>
     */
    @NameInMap("BussinessLicenseExpDate")
    public String bussinessLicenseExpDate;

    /**
     * <p>The mobile phone verification code. Call the <a href="~~RequiredPhoneCode~~">RequiredPhoneCode</a> operation and pass in the <strong>administrator mobile phone number</strong>, and then enter the received SMS verification code here.</p>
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
     * <p>The enterprise name. Supported symbols include the middle dot (·), Chinese brackets (【】 and （）), English parentheses (()), and spaces. The name cannot contain other symbols or consist only of digits. The maximum length is 150 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud Communications Co., Ltd</p>
     */
    @NameInMap("CompanyName")
    public String companyName;

    /**
     * <p>The ID card number of the legal representative.</p>
     * 
     * <strong>example:</strong>
     * <p>511391********5123</p>
     */
    @NameInMap("LegalPersonIDCardNo")
    public String legalPersonIDCardNo;

    /**
     * <p>The ID card type of the legal representative. Valid values:</p>
     * <ul>
     * <li>identityCard: Resident identity card.</li>
     * <li>passport: Passport.</li>
     * <li>homeReturnPermit: Mainland Travel Permit for Hong Kong and Macao Residents.</li>
     * <li>TaiwanCompatriotPermit: Mainland Travel Permit for Taiwan Residents.</li>
     * <li>residencePermit: Residence Permit for Hong Kong, Macao, and Taiwan Residents.</li>
     * <li>other: Other.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>identityCard</p>
     */
    @NameInMap("LegalPersonIDCardType")
    public String legalPersonIDCardType;

    /**
     * <p>The back photo of the legal representative&quot;s ID card (the side with the portrait). Only JPG, PNG, GIF, and JPEG formats are supported. The image size cannot exceed 5 MB. Specify the file path of the image uploaded to OSS. The file name cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects to OSS</a>.</p>
     * <blockquote>
     * <p>The system verifies the information based on the legal representative&quot;s name and ID card number that you provide. If the verification fails, you must upload the photo of the legal representative&quot;s ID card.</p>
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
     * <p>If the ID card has a long-term validity period, you can set the end date to 2099-12-31.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>2023-01-01~2033-01-01</p>
     */
    @NameInMap("LegalPersonIdCardEffTime")
    public String legalPersonIdCardEffTime;

    /**
     * <p>The front photo of the legal representative&quot;s ID card (the side with the national emblem). Only JPG, PNG, GIF, and JPEG formats are supported. The image size cannot exceed 5 MB. Specify the file path of the image uploaded to OSS. The file name cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects to OSS</a>.</p>
     * <blockquote>
     * <p>The system verifies the information based on the legal representative&quot;s name and ID card number that you provide. If the verification fails, you must upload the photo of the legal representative&quot;s ID card.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>123456/111.png</p>
     */
    @NameInMap("LegalPersonIdCardFrontSide")
    public String legalPersonIdCardFrontSide;

    /**
     * <p>The name of the legal representative.</p>
     * <blockquote>
     * <ul>
     * <li>If the organization certificate does not contain information about the legal representative but contains information about the person in charge or chief representative, prepare the ID card photo of the corresponding person in charge or chief representative on the certificate.</li>
     * <li>If the organization certificate does not contain information about the legal representative or any person in charge, prepare the name and ID card photo of the primary person in charge of the business.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>Li Hua</p>
     */
    @NameInMap("LegalPersonName")
    public String legalPersonName;

    /**
     * <p>The review order ID. You can obtain the qualifications and their corresponding review order IDs under the current account by <a href="~~QuerySmsQualificationRecord~~">querying the qualification list</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2001*****</p>
     */
    @NameInMap("OrderId")
    public Long orderId;

    /**
     * <p>The additional materials. If you have other supporting documents, remark materials, or photos, you can upload them here.</p>
     */
    @NameInMap("OtherFiles")
    public String otherFilesShrink;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The qualification ID, which is the ID returned when you <a href="~~SubmitSmsQualification~~">apply for an SMS qualification</a>. You can obtain the qualification IDs under the current account by <a href="~~QuerySmsQualificationRecord~~">querying the qualification list</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10000****</p>
     */
    @NameInMap("QualificationGroupId")
    public Long qualificationGroupId;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    public static UpdateSmsQualificationShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateSmsQualificationShrinkRequest self = new UpdateSmsQualificationShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateSmsQualificationShrinkRequest setAdminIDCardExpDate(String adminIDCardExpDate) {
        this.adminIDCardExpDate = adminIDCardExpDate;
        return this;
    }
    public String getAdminIDCardExpDate() {
        return this.adminIDCardExpDate;
    }

    public UpdateSmsQualificationShrinkRequest setAdminIDCardFrontFace(String adminIDCardFrontFace) {
        this.adminIDCardFrontFace = adminIDCardFrontFace;
        return this;
    }
    public String getAdminIDCardFrontFace() {
        return this.adminIDCardFrontFace;
    }

    public UpdateSmsQualificationShrinkRequest setAdminIDCardNo(String adminIDCardNo) {
        this.adminIDCardNo = adminIDCardNo;
        return this;
    }
    public String getAdminIDCardNo() {
        return this.adminIDCardNo;
    }

    public UpdateSmsQualificationShrinkRequest setAdminIDCardPic(String adminIDCardPic) {
        this.adminIDCardPic = adminIDCardPic;
        return this;
    }
    public String getAdminIDCardPic() {
        return this.adminIDCardPic;
    }

    public UpdateSmsQualificationShrinkRequest setAdminIDCardType(String adminIDCardType) {
        this.adminIDCardType = adminIDCardType;
        return this;
    }
    public String getAdminIDCardType() {
        return this.adminIDCardType;
    }

    public UpdateSmsQualificationShrinkRequest setAdminName(String adminName) {
        this.adminName = adminName;
        return this;
    }
    public String getAdminName() {
        return this.adminName;
    }

    public UpdateSmsQualificationShrinkRequest setAdminPhoneNo(String adminPhoneNo) {
        this.adminPhoneNo = adminPhoneNo;
        return this;
    }
    public String getAdminPhoneNo() {
        return this.adminPhoneNo;
    }

    public UpdateSmsQualificationShrinkRequest setBusinessLicensePicsShrink(String businessLicensePicsShrink) {
        this.businessLicensePicsShrink = businessLicensePicsShrink;
        return this;
    }
    public String getBusinessLicensePicsShrink() {
        return this.businessLicensePicsShrink;
    }

    public UpdateSmsQualificationShrinkRequest setBussinessLicenseExpDate(String bussinessLicenseExpDate) {
        this.bussinessLicenseExpDate = bussinessLicenseExpDate;
        return this;
    }
    public String getBussinessLicenseExpDate() {
        return this.bussinessLicenseExpDate;
    }

    public UpdateSmsQualificationShrinkRequest setCertifyCode(String certifyCode) {
        this.certifyCode = certifyCode;
        return this;
    }
    public String getCertifyCode() {
        return this.certifyCode;
    }

    public UpdateSmsQualificationShrinkRequest setCompanyName(String companyName) {
        this.companyName = companyName;
        return this;
    }
    public String getCompanyName() {
        return this.companyName;
    }

    public UpdateSmsQualificationShrinkRequest setLegalPersonIDCardNo(String legalPersonIDCardNo) {
        this.legalPersonIDCardNo = legalPersonIDCardNo;
        return this;
    }
    public String getLegalPersonIDCardNo() {
        return this.legalPersonIDCardNo;
    }

    public UpdateSmsQualificationShrinkRequest setLegalPersonIDCardType(String legalPersonIDCardType) {
        this.legalPersonIDCardType = legalPersonIDCardType;
        return this;
    }
    public String getLegalPersonIDCardType() {
        return this.legalPersonIDCardType;
    }

    public UpdateSmsQualificationShrinkRequest setLegalPersonIdCardBackSide(String legalPersonIdCardBackSide) {
        this.legalPersonIdCardBackSide = legalPersonIdCardBackSide;
        return this;
    }
    public String getLegalPersonIdCardBackSide() {
        return this.legalPersonIdCardBackSide;
    }

    public UpdateSmsQualificationShrinkRequest setLegalPersonIdCardEffTime(String legalPersonIdCardEffTime) {
        this.legalPersonIdCardEffTime = legalPersonIdCardEffTime;
        return this;
    }
    public String getLegalPersonIdCardEffTime() {
        return this.legalPersonIdCardEffTime;
    }

    public UpdateSmsQualificationShrinkRequest setLegalPersonIdCardFrontSide(String legalPersonIdCardFrontSide) {
        this.legalPersonIdCardFrontSide = legalPersonIdCardFrontSide;
        return this;
    }
    public String getLegalPersonIdCardFrontSide() {
        return this.legalPersonIdCardFrontSide;
    }

    public UpdateSmsQualificationShrinkRequest setLegalPersonName(String legalPersonName) {
        this.legalPersonName = legalPersonName;
        return this;
    }
    public String getLegalPersonName() {
        return this.legalPersonName;
    }

    public UpdateSmsQualificationShrinkRequest setOrderId(Long orderId) {
        this.orderId = orderId;
        return this;
    }
    public Long getOrderId() {
        return this.orderId;
    }

    public UpdateSmsQualificationShrinkRequest setOtherFilesShrink(String otherFilesShrink) {
        this.otherFilesShrink = otherFilesShrink;
        return this;
    }
    public String getOtherFilesShrink() {
        return this.otherFilesShrink;
    }

    public UpdateSmsQualificationShrinkRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public UpdateSmsQualificationShrinkRequest setQualificationGroupId(Long qualificationGroupId) {
        this.qualificationGroupId = qualificationGroupId;
        return this;
    }
    public Long getQualificationGroupId() {
        return this.qualificationGroupId;
    }

    public UpdateSmsQualificationShrinkRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public UpdateSmsQualificationShrinkRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

}

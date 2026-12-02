// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class UpdateSmsSignShrinkRequest extends TeaModel {
    /**
     * <p>The ID of the app ICP filing entity.</p>
     * <blockquote>
     * <ul>
     * <li>If SignSource is set to 2, you must pass the ICP filing entity ID.</li>
     * <li>You can obtain the ICP filing entity ID by calling the <a href="~~CreateSmsAppIcpRecord~~">CreateSmsAppIcpRecord</a> API operation.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>100001***1234</p>
     */
    @NameInMap("AppIcpRecordId")
    public Long appIcpRecordId;

    /**
     * <p>The app store link. If the signature source is &quot;Launched App&quot;, which means the SignSource parameter is set to 2, enter an app store link that starts with http:// or https:// and make sure that the app is launched.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.aliyun.com/">http://www.aliyun.com/</a></p>
     */
    @NameInMap("ApplySceneContent")
    public String applySceneContent;

    /**
     * <p>The ID of the letter of authorization. If the signature is for third-party use, the ID of the letter of authorization cannot be empty. Otherwise, the signature review fails. The unified social credit code in the letter of authorization must be consistent with the unified social credit code field in the qualification information bound to the signature. Otherwise, the signature creation fails.</p>
     * 
     * <strong>example:</strong>
     * <p>1000********1234</p>
     */
    @NameInMap("AuthorizationLetterId")
    public Long authorizationLetterId;

    /**
     * <p>The additional materials. Upload supplementary business proof documents or business screenshots to help reviewers understand your business details. For more information, see <a href="~~108076#section-xup-k46-yi4~~">Signature application materials</a> and upload the relevant materials.</p>
     */
    @NameInMap("MoreData")
    public String moreDataShrink;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The ID of the approved qualification.</p>
     * <blockquote>
     * <ul>
     * <li>Before applying for an SMS signature, <a href="https://www.alibabacloud.com/help/en/sms/user-guide/new-qualification">apply for a qualification</a>.</li>
     * <li>You can view the qualification ID on the <a href="https://dysms.console.aliyun.com/domestic/text/qualification">Qualification Management</a> page.</li>
     * </ul>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>8563**</p>
     */
    @NameInMap("QualificationId")
    public Long qualificationId;

    /**
     * <p>The scenario description of the SMS signature. This is one of the reference information for signature review. The length cannot exceed 200 characters.</p>
     * <blockquote>
     * <ul>
     * <li>You can provide the usage scenarios of launched services and provide website links or app store download links for the actual services.</li>
     * <li>You can provide a complete SMS example to reflect your business scenarios.</li>
     * <li>You can provide the parameter passing content of variables to describe the business usage scenarios and the reasons for selecting the variable attributes in detail.</li>
     * <li>If the signature involves government or enterprise institutions, add a remark with the landline phone number of the institution.</li>
     * </ul>
     * </blockquote>
     * <p>A complete application description improves the review efficiency of signatures and templates. If the description is not filled out according to the specifications or is left blank, the signature review may be affected.</p>
     * 
     * <strong>example:</strong>
     * <p>Apply for a verification code for the logon scenario</p>
     */
    @NameInMap("Remark")
    public String remark;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The SMS signature that has not passed the review. You can view the SMS signatures that failed the review on the <a href="https://dysms.console.aliyun.com/domestic/text/sign">Domestic Message &gt; Signature Management</a> tab in the console. You can also call the <a href="~~QuerySmsSignList~~">QuerySmsSignList</a> API operation to view the SMS signatures that failed the review.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud Verification Code</p>
     */
    @NameInMap("SignName")
    public String signName;

    /**
     * <p>The signature source. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: The full name or abbreviation of an enterprise or institution. <strong>(Recommended)</strong></li>
     * <li><strong>5</strong>: The full name or abbreviation of a trademark.</li>
     * <li><strong>2</strong>: The full name or abbreviation of an app. <strong>(Not recommended)</strong></li>
     * </ul>
     * <p>For detailed descriptions of signature sources, see <a href="~~108076#section-fow-bfu-wo9~~">Signature sources</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("SignSource")
    public Integer signSource;

    /**
     * <p>The signature type. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Verification code.</li>
     * <li><strong>1</strong>: General (default).</li>
     * </ul>
     * <p>Use the default value: <strong>General</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SignType")
    public Integer signType;

    /**
     * <p>The signature usage. Valid values:</p>
     * <ul>
     * <li><p>false: Self-use (default). The signature is the enterprise, website, or product name that has passed the real-name verification of the current account.</p>
     * </li>
     * <li><p>true: Third-party use. The signature is an enterprise, website, or product name that has not passed the real-name verification of the current account.</p>
     * <blockquote>
     * <p>Notice: If the signature is for self-use, select a self-use qualification ID. If the signature is for third-party use, select a third-party use qualification ID.</notice></p>
     * </blockquote>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ThirdParty")
    public Boolean thirdParty;

    /**
     * <p>The ID of the trademark entity.</p>
     * <blockquote>
     * <ul>
     * <li>If SignSource is set to 5, you must pass the trademark entity ID.</li>
     * <li>You can obtain the trademark entity ID by calling the <a href="~~CreateSmsTrademark~~">CreateSmsTrademark</a> API operation.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1000009081***</p>
     */
    @NameInMap("TrademarkId")
    public Long trademarkId;

    public static UpdateSmsSignShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateSmsSignShrinkRequest self = new UpdateSmsSignShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateSmsSignShrinkRequest setAppIcpRecordId(Long appIcpRecordId) {
        this.appIcpRecordId = appIcpRecordId;
        return this;
    }
    public Long getAppIcpRecordId() {
        return this.appIcpRecordId;
    }

    public UpdateSmsSignShrinkRequest setApplySceneContent(String applySceneContent) {
        this.applySceneContent = applySceneContent;
        return this;
    }
    public String getApplySceneContent() {
        return this.applySceneContent;
    }

    public UpdateSmsSignShrinkRequest setAuthorizationLetterId(Long authorizationLetterId) {
        this.authorizationLetterId = authorizationLetterId;
        return this;
    }
    public Long getAuthorizationLetterId() {
        return this.authorizationLetterId;
    }

    public UpdateSmsSignShrinkRequest setMoreDataShrink(String moreDataShrink) {
        this.moreDataShrink = moreDataShrink;
        return this;
    }
    public String getMoreDataShrink() {
        return this.moreDataShrink;
    }

    public UpdateSmsSignShrinkRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public UpdateSmsSignShrinkRequest setQualificationId(Long qualificationId) {
        this.qualificationId = qualificationId;
        return this;
    }
    public Long getQualificationId() {
        return this.qualificationId;
    }

    public UpdateSmsSignShrinkRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public UpdateSmsSignShrinkRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public UpdateSmsSignShrinkRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public UpdateSmsSignShrinkRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

    public UpdateSmsSignShrinkRequest setSignSource(Integer signSource) {
        this.signSource = signSource;
        return this;
    }
    public Integer getSignSource() {
        return this.signSource;
    }

    public UpdateSmsSignShrinkRequest setSignType(Integer signType) {
        this.signType = signType;
        return this;
    }
    public Integer getSignType() {
        return this.signType;
    }

    public UpdateSmsSignShrinkRequest setThirdParty(Boolean thirdParty) {
        this.thirdParty = thirdParty;
        return this;
    }
    public Boolean getThirdParty() {
        return this.thirdParty;
    }

    public UpdateSmsSignShrinkRequest setTrademarkId(Long trademarkId) {
        this.trademarkId = trademarkId;
        return this;
    }
    public Long getTrademarkId() {
        return this.trademarkId;
    }

}

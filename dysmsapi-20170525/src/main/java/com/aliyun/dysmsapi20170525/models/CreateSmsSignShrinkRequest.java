// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class CreateSmsSignShrinkRequest extends TeaModel {
    /**
     * <p>The ID of the app ICP filing entity.</p>
     * <blockquote>
     * <ul>
     * <li>When SignSource is 2, the ICP filing entity ID is required.</li>
     * <li>You can obtain the ICP filing entity ID by calling the <a href="~~CreateSmsAppIcpRecord~~">Create an ICP filing entity</a> API operation.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>10000****029</p>
     */
    @NameInMap("AppIcpRecordId")
    public Long appIcpRecordId;

    /**
     * <blockquote>
     * <p>Notice: Signatures from launched apps are no longer supported.
     * The app store link. If the signature source is &quot;Launched App&quot;, which means the value of SignSource is 2, enter an app store link starting with http:// or https://, and ensure that the app is launched.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.aliyun.com/">http://www.aliyun.com/</a></p>
     */
    @NameInMap("ApplySceneContent")
    public String applySceneContent;

    /**
     * <p>The ID of the letter of authorization. When the signature is for third-party use, the letter of authorization ID cannot be empty, otherwise the signature review will fail. The unified social credit code in the letter of authorization must be consistent with the unified social credit code field in the qualification information bound to the signature, otherwise the signature creation fails.</p>
     * 
     * <strong>example:</strong>
     * <p>1000********1234</p>
     */
    @NameInMap("AuthorizationLetterId")
    public Long authorizationLetterId;

    /**
     * <p>Additional materials. Upload supplementary business proof documents or business screenshots to help reviewers understand your business details. For more information, see <a href="~~108076#section-xup-k46-yi4~~">Signature application materials</a> to upload relevant materials.</p>
     */
    @NameInMap("MoreData")
    public String moreDataShrink;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The ID of the approved qualification.</p>
     * <blockquote>
     * <ul>
     * <li>Before applying for a text message signature, <a href="https://help.aliyun.com/document_detail/2539801.html">apply for a qualification</a> first.</li>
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
     * <p>The scenario description of the text message signature. This is one of the reference information for signature review. The length cannot exceed 200 characters.</p>
     * <blockquote>
     * <ul>
     * <li>You can provide the usage scenarios of launched services and provide website links or app store download links of the actual services.</li>
     * <li>You can provide a complete text message example to reflect your business scenario.</li>
     * <li>You can provide the parameter passing content of variables to describe the business usage scenarios and the reasons for choosing this variable attribute in detail.</li>
     * <li>If the signature involves government or enterprise institutions, note the fixed telephone number of the institution.</li>
     * </ul>
     * </blockquote>
     * <p>Complete application descriptions improve the review efficiency of signatures and templates. Failure to fill in or filling in incorrectly according to the specifications may affect the approval of your signature review.</p>
     * 
     * <strong>example:</strong>
     * <p>Use verification codes for logon scenarios</p>
     */
    @NameInMap("Remark")
    public String remark;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The name of the signature. The signature name must comply with the <a href="~~108076#section-0p8-qn8-mmy~~">Signature specifications</a>:</p>
     * <ul>
     * <li><p>The length is limited to 2 to 18 characters. Words such as &quot;test&quot; are not supported.</p>
     * </li>
     * <li><p>Symbols such as [], (), and [] are not supported. Special characters such as enumeration commas, commas, periods, and spaces are not supported.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>The signature name is case-sensitive. For example, [Aliyun Communication] and [aliyun Communication] are considered two different signatures.</li>
     * <li>If your verification code signature and general signature have the same name, the system uses the general signature to send text messages by default.</li>
     * </ul>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud Verification Code</p>
     */
    @NameInMap("SignName")
    public String signName;

    /**
     * <p>The source of the signature. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: The full name or abbreviation of an enterprise or institution. <strong>(Recommended)</strong></li>
     * <li><strong>5</strong>: The full name or abbreviation of a trademark.</li>
     * <li><strong>2</strong>: The full name or abbreviation of an app. <strong>(Not recommended)</strong></li>
     * </ul>
     * <p>For detailed descriptions of signature sources, see <a href="~~108076#section-fow-bfu-wo9~~">Signature sources</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("SignSource")
    public Integer signSource;

    /**
     * <p>The type of the signature. Valid values:</p>
     * <ul>
     * <li><p><strong>0</strong>: Verification code.</p>
     * </li>
     * <li><p><strong>1</strong>: General (default).</p>
     * </li>
     * </ul>
     * <p>Use the default value: <strong>General</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SignType")
    public Integer signType;

    /**
     * <p>The purpose of the signature. Valid values:</p>
     * <ul>
     * <li><p>false: Self-use (default). The signature is the enterprise, website, or product name verified under the current account.</p>
     * </li>
     * <li><p>true: Third-party use. The signature is an enterprise, website, or product name not verified under the current account.</p>
     * <blockquote>
     * <p>Notice: When the signature is for self-use, select a self-use qualification ID. When the signature is for third-party use, select a third-party qualification ID.</p>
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
     * <li><ol>
     * <li>When SignSource is 5, the trademark entity ID is required.</li>
     * </ol>
     * </li>
     * <li><ol start="2">
     * <li>You can obtain the trademark entity ID by calling the <a href="~~CreateSmsTrademark~~">Create a trademark entity</a> API operation.</li>
     * </ol>
     * </li>
     * <li><ol start="3">
     * <li>According to the real-name registration and reporting regulatory requirements of operators, you must transmit the relevant field information. Otherwise, the probability of review failure or operator reporting failure will significantly increase.</li>
     * </ol>
     * </li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1000009081***</p>
     */
    @NameInMap("TrademarkId")
    public Long trademarkId;

    public static CreateSmsSignShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSmsSignShrinkRequest self = new CreateSmsSignShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateSmsSignShrinkRequest setAppIcpRecordId(Long appIcpRecordId) {
        this.appIcpRecordId = appIcpRecordId;
        return this;
    }
    public Long getAppIcpRecordId() {
        return this.appIcpRecordId;
    }

    public CreateSmsSignShrinkRequest setApplySceneContent(String applySceneContent) {
        this.applySceneContent = applySceneContent;
        return this;
    }
    public String getApplySceneContent() {
        return this.applySceneContent;
    }

    public CreateSmsSignShrinkRequest setAuthorizationLetterId(Long authorizationLetterId) {
        this.authorizationLetterId = authorizationLetterId;
        return this;
    }
    public Long getAuthorizationLetterId() {
        return this.authorizationLetterId;
    }

    public CreateSmsSignShrinkRequest setMoreDataShrink(String moreDataShrink) {
        this.moreDataShrink = moreDataShrink;
        return this;
    }
    public String getMoreDataShrink() {
        return this.moreDataShrink;
    }

    public CreateSmsSignShrinkRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public CreateSmsSignShrinkRequest setQualificationId(Long qualificationId) {
        this.qualificationId = qualificationId;
        return this;
    }
    public Long getQualificationId() {
        return this.qualificationId;
    }

    public CreateSmsSignShrinkRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public CreateSmsSignShrinkRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public CreateSmsSignShrinkRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public CreateSmsSignShrinkRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

    public CreateSmsSignShrinkRequest setSignSource(Integer signSource) {
        this.signSource = signSource;
        return this;
    }
    public Integer getSignSource() {
        return this.signSource;
    }

    public CreateSmsSignShrinkRequest setSignType(Integer signType) {
        this.signType = signType;
        return this;
    }
    public Integer getSignType() {
        return this.signType;
    }

    public CreateSmsSignShrinkRequest setThirdParty(Boolean thirdParty) {
        this.thirdParty = thirdParty;
        return this;
    }
    public Boolean getThirdParty() {
        return this.thirdParty;
    }

    public CreateSmsSignShrinkRequest setTrademarkId(Long trademarkId) {
        this.trademarkId = trademarkId;
        return this;
    }
    public Long getTrademarkId() {
        return this.trademarkId;
    }

}

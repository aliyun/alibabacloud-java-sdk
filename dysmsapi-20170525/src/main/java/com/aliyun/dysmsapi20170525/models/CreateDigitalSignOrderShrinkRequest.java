// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class CreateDigitalSignOrderShrinkRequest extends TeaModel {
    /**
     * <p>Optional.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("ExtendMessage")
    public String extendMessage;

    /**
     * <p>The qualification information. This parameter is required when you create a signature. It is also required when you update a signature and need to change the qualification information.</p>
     * <ul>
     * <li>qualificationCompanyName: the enterprise name. Only the middle dot (·), Chinese brackets ([], ()), English parentheses (()), and spaces are supported. Other symbols or pure numbers are not allowed. The length cannot exceed 150 characters.</li>
     * <li>qualificationOrganizationCode: the unified social credit code of the enterprise (18 digits). Only the 18-digit code consisting of numbers and uppercase or lowercase English letters is supported.</li>
     * <li>qualificationAdminName: the name of the handler (in Chinese) or the legal representative.</li>
     * <li>qualificationAdminIDCard: the ID card number of the handler (18 digits). Only ID cards are supported. The data validation format is the ID card format (18 digits consisting of numbers and letters).</li>
     * <li>qualificationLegalPersonName: the name of the legal representative or the handler.</li>
     * <li>qualificationLegalPersonIDCard: the ID card number (18 digits). Only ID cards are supported. The data validation format is the ID card format (18 digits consisting of numbers and letters).</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{
     *   &quot;qualificationCompanyName&quot;: &quot;Alibaba&quot;,
     *   &quot;qualificationOrganizationCode&quot;: &quot;91330106MA2A0XABCD&quot;,
     *   &quot;qualificationLegalPersonName&quot;: &quot;Zhang San&quot;,
     *   &quot;qualificationLegalPersonIDCard&quot;: &quot;110105199001011234&quot;,
     *   &quot;qualificationAdminName&quot;: &quot;Li Si&quot;,
     *   &quot;qualificationAdminIDCard&quot;: &quot;11010519900101****&quot;
     * }</p>
     */
    @NameInMap("OrderContext")
    public String orderContextShrink;

    /**
     * <p>Required. The request type. Specifies the operation to perform on the signature based on the enumerated values. Valid values:</p>
     * <ul>
     * <li>UPDATE_DIGITALSMS_SIGN: Updates the signature.</li>
     * <li>DELETE_DIGITALSMS_SIGN: Deletes the signature.</li>
     * <li>CREATE_DIGITALSMS_SIGN: Creates the signature.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CREATE_DIGITALSMS_SIGN</p>
     */
    @NameInMap("OrderType")
    public String orderType;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>Optional.</p>
     * 
     * <strong>example:</strong>
     * <p>41</p>
     */
    @NameInMap("QualificationId")
    public Long qualificationId;

    /**
     * <p>Optional.</p>
     * 
     * <strong>example:</strong>
     * <p>49</p>
     */
    @NameInMap("QualificationVersion")
    public Long qualificationVersion;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The signature ID, which is the unique identifier of the signature in the system.</p>
     * 
     * <strong>example:</strong>
     * <p>80</p>
     */
    @NameInMap("SignId")
    public Long signId;

    /**
     * <p>The industry type. This parameter is required when you create or update a signature, and is optional when you delete a signature. Valid values:</p>
     * <ul>
     * <li>0: GENERAL.</li>
     * <li>1: ECOMMERCE.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("SignIndustry")
    public Long signIndustry;

    /**
     * <p>The signature name. This parameter is required when you create, update, or delete a signature.</p>
     * <ol>
     * <li><p>Only pure Chinese, Chinese and English, Chinese and numbers, or English and numbers are supported. The length must be 2 to 16 characters.</p>
     * </li>
     * <li><p>Input limits:</p>
     * </li>
     * </ol>
     * <ul>
     * <li>Special characters are not allowed, including but not limited to &quot;$, &amp;, %, #, @, !, ^, *, (, ), _, +, -, =, {, }, [, ], |, , :, &quot;, &quot;, &lt;, &gt;, ,, ., /, ?, ~, semicolon, and `&quot;.</li>
     * <li>Pure English letters are not supported.</li>
     * <li>Pure numbers are not supported. Spaces are strictly prohibited, whether single or multiple consecutive spaces.</li>
     * <li>Emojis are not allowed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud Mall</p>
     */
    @NameInMap("SignName")
    public String signName;

    /**
     * <p>The signature source. This parameter is required when you create or update a signature, and is optional when you delete a signature. Valid values:</p>
     * <ul>
     * <li>0: enterprise or institution.</li>
     * <li>2: app.</li>
     * <li>4: e-commerce or flagship store.</li>
     * <li>5: trademark name.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("SignSource")
    public Long signSource;

    /**
     * <p>Optional.</p>
     * 
     * <strong>example:</strong>
     * <p>110000001750080</p>
     */
    @NameInMap("Submitter")
    public String submitter;

    public static CreateDigitalSignOrderShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateDigitalSignOrderShrinkRequest self = new CreateDigitalSignOrderShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateDigitalSignOrderShrinkRequest setExtendMessage(String extendMessage) {
        this.extendMessage = extendMessage;
        return this;
    }
    public String getExtendMessage() {
        return this.extendMessage;
    }

    public CreateDigitalSignOrderShrinkRequest setOrderContextShrink(String orderContextShrink) {
        this.orderContextShrink = orderContextShrink;
        return this;
    }
    public String getOrderContextShrink() {
        return this.orderContextShrink;
    }

    public CreateDigitalSignOrderShrinkRequest setOrderType(String orderType) {
        this.orderType = orderType;
        return this;
    }
    public String getOrderType() {
        return this.orderType;
    }

    public CreateDigitalSignOrderShrinkRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public CreateDigitalSignOrderShrinkRequest setQualificationId(Long qualificationId) {
        this.qualificationId = qualificationId;
        return this;
    }
    public Long getQualificationId() {
        return this.qualificationId;
    }

    public CreateDigitalSignOrderShrinkRequest setQualificationVersion(Long qualificationVersion) {
        this.qualificationVersion = qualificationVersion;
        return this;
    }
    public Long getQualificationVersion() {
        return this.qualificationVersion;
    }

    public CreateDigitalSignOrderShrinkRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public CreateDigitalSignOrderShrinkRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public CreateDigitalSignOrderShrinkRequest setSignId(Long signId) {
        this.signId = signId;
        return this;
    }
    public Long getSignId() {
        return this.signId;
    }

    public CreateDigitalSignOrderShrinkRequest setSignIndustry(Long signIndustry) {
        this.signIndustry = signIndustry;
        return this;
    }
    public Long getSignIndustry() {
        return this.signIndustry;
    }

    public CreateDigitalSignOrderShrinkRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

    public CreateDigitalSignOrderShrinkRequest setSignSource(Long signSource) {
        this.signSource = signSource;
        return this;
    }
    public Long getSignSource() {
        return this.signSource;
    }

    public CreateDigitalSignOrderShrinkRequest setSubmitter(String submitter) {
        this.submitter = submitter;
        return this;
    }
    public String getSubmitter() {
        return this.submitter;
    }

}

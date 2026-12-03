// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dypnsapi20170525.models;

import com.aliyun.tea.*;

public class SendSmsVerifyCodeRequest extends TeaModel {
    /**
     * <p>Specifies whether to automatically replace the signature and retry. This feature is enabled by default. Valid values:</p>
     * <ul>
     * <li><p>1: Enable automatic retry. After this feature is enabled, if the carrier returns a clear failure status within the validity period of the verification code, Alibaba Cloud tries to use other methods to send the verification code to improve the delivery success rate. Other methods include but are not limited to retrying through other carriers and replacing the signature.</p>
     * </li>
     * <li><p>0: Disable automatic retry.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("AutoRetry")
    public Long autoRetry;

    /**
     * <p>The length of the verification code. Valid values: 4 to 8. Default value: 4.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("CodeLength")
    public Long codeLength;

    /**
     * <p>The type of the generated verification code. This parameter is required when a placeholder is passed for the TemplateParam parameter. The system generates the verification code based on the specified rule. Valid values:</p>
     * <ul>
     * <li>1: Digits only (default).</li>
     * <li>2: Uppercase letters only.</li>
     * <li>3: Lowercase letters only.</li>
     * <li>4: Mixed uppercase and lowercase letters.</li>
     * <li>5: Mixed digits and uppercase letters.</li>
     * <li>6: Mixed digits and lowercase letters.</li>
     * <li>7: Mixed digits, uppercase letters, and lowercase letters.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("CodeType")
    public Long codeType;

    /**
     * <p>The country code of the phone number. Default value: 86. Currently, only domestic phone numbers are supported.</p>
     * 
     * <strong>example:</strong>
     * <p>86</p>
     */
    @NameInMap("CountryCode")
    public String countryCode;

    /**
     * <p>The verification rule that specifies how to handle old verification codes when duplicate verification codes are sent to the same phone number in the same scenario within the validity period. Valid values:</p>
     * <ul>
     * <li><p>1: Overwrite (default). The old verification code becomes invalid.</p>
     * </li>
     * <li><p>2: Retain. Multiple verification codes remain valid and can be verified within their validity periods.</p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("DuplicatePolicy")
    public Long duplicatePolicy;

    /**
     * <p>The time interval for sending verification codes. Unit: seconds. This parameter is used for frequency control. Default value: 60.</p>
     * 
     * <strong>example:</strong>
     * <p>60</p>
     */
    @NameInMap("Interval")
    public Long interval;

    /**
     * <p>The external serial number.</p>
     * 
     * <strong>example:</strong>
     * <p>External serial number (pass-through)</p>
     */
    @NameInMap("OutId")
    public String outId;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The phone number of the SMS recipient.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>130****0000</p>
     */
    @NameInMap("PhoneNumber")
    public String phoneNumber;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>Specifies whether to return the verification code. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Return the verification code.</li>
     * <li><strong>false</strong>: Do not return the verification code.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ReturnVerifyCode")
    public Boolean returnVerifyCode;

    /**
     * <p>The scheme name. If you do not specify this parameter, the default value &quot;Default Scheme&quot; is used. The name can be up to 20 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>Test scheme</p>
     */
    @NameInMap("SchemeName")
    public String schemeName;

    /**
     * <p>The signature name. Custom signatures are not supported. Use a complimentary signature provided by the system. You can select the signature to be delivered on the <a href="https://dypns.console.aliyun.com/smsCertParamsConfig/sign">Complimentary Signature Configuration</a> page.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Hengchuanglianzhong</p>
     */
    @NameInMap("SignName")
    public String signName;

    /**
     * <p>The extension code for upstream SMS messages. Upstream SMS messages are sent to communication service providers to customize services, complete queries, or handle business operations. These messages are charged based on the standard SMS rates of carriers.</p>
     * <blockquote>
     * <p>The extension code is automatically generated by the system when a signature is created and cannot be manually specified. Ignore this field unless you have special requirements. To use this field, contact your account manager.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1213123</p>
     */
    @NameInMap("SmsUpExtendCode")
    public String smsUpExtendCode;

    /**
     * <p>The SMS template code. If you select a complimentary signature for the <code>SignName</code> parameter, you must use a complimentary template to send the SMS. You can select a template that suits your business scenario on the <a href="https://dypns.console.aliyun.com/smsCertParamsConfig/template">Complimentary Template Configuration</a> page.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>100001</p>
     */
    @NameInMap("TemplateCode")
    public String templateCode;

    /**
     * <p>The SMS template parameters. You can pass values for the verification code position in two ways:</p>
     * <ul>
     * <li>Use &quot;##code##&quot; as a placeholder and specify the verification code generation rule by using the CodeType parameter.</li>
     * <li>Pass a specific verification code value to send it directly to the recipient.</li>
     * </ul>
     * <p>Example: If the template content is &quot;Your verification code is ${code}. It is valid for ${min} minutes. Do not disclose it to others.&quot;.
     * <notice>Replace code in the preceding text with the actual parameter name in your applied verification code template.</notice></p>
     * <ul>
     * <li><p>You can pass <code>{&quot;code&quot;:&quot;##code##&quot;,&quot;min&quot;:&quot;5&quot;}</code> for this field to let the system generate a verification code based on the rule.</p>
     * </li>
     * <li><p>Alternatively, you can pass a specific verification code value such as <code>{&quot;code&quot;:&quot;123456&quot;,&quot;min&quot;:&quot;5&quot;}</code>.</p>
     * </li>
     * </ul>
     * <blockquote>
     * <ul>
     * <li>For <code>{&quot;code&quot;:&quot;##code##&quot;,&quot;min&quot;:&quot;5&quot;}</code>, the verification code is dynamically generated by the API and can be verified by Alibaba Cloud API operations.</li>
     * <li>For <code>{&quot;code&quot;:&quot;123456&quot;,&quot;min&quot;:&quot;5&quot;}</code>, the verification code is configured by the user and not dynamically generated by the API. Alibaba Cloud API operations cannot verify it.</li>
     * </ul>
     * </blockquote>
     * <blockquote>
     * <ul>
     * <li>If you need to include line breaks in the JSON string, handle them according to the standard JSON protocol.</li>
     * <li>For template variable specifications, refer to <a href="https://help.aliyun.com/document_detail/108253.html">SMS template specifications</a>.</li>
     * </ul>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;code&quot;:&quot;##code##&quot;,&quot;min&quot;:&quot;5&quot;}</p>
     */
    @NameInMap("TemplateParam")
    public String templateParam;

    /**
     * <p>The validity period of the verification code. Unit: seconds. Default value: 300.</p>
     * 
     * <strong>example:</strong>
     * <p>300</p>
     */
    @NameInMap("ValidTime")
    public Long validTime;

    public static SendSmsVerifyCodeRequest build(java.util.Map<String, ?> map) throws Exception {
        SendSmsVerifyCodeRequest self = new SendSmsVerifyCodeRequest();
        return TeaModel.build(map, self);
    }

    public SendSmsVerifyCodeRequest setAutoRetry(Long autoRetry) {
        this.autoRetry = autoRetry;
        return this;
    }
    public Long getAutoRetry() {
        return this.autoRetry;
    }

    public SendSmsVerifyCodeRequest setCodeLength(Long codeLength) {
        this.codeLength = codeLength;
        return this;
    }
    public Long getCodeLength() {
        return this.codeLength;
    }

    public SendSmsVerifyCodeRequest setCodeType(Long codeType) {
        this.codeType = codeType;
        return this;
    }
    public Long getCodeType() {
        return this.codeType;
    }

    public SendSmsVerifyCodeRequest setCountryCode(String countryCode) {
        this.countryCode = countryCode;
        return this;
    }
    public String getCountryCode() {
        return this.countryCode;
    }

    public SendSmsVerifyCodeRequest setDuplicatePolicy(Long duplicatePolicy) {
        this.duplicatePolicy = duplicatePolicy;
        return this;
    }
    public Long getDuplicatePolicy() {
        return this.duplicatePolicy;
    }

    public SendSmsVerifyCodeRequest setInterval(Long interval) {
        this.interval = interval;
        return this;
    }
    public Long getInterval() {
        return this.interval;
    }

    public SendSmsVerifyCodeRequest setOutId(String outId) {
        this.outId = outId;
        return this;
    }
    public String getOutId() {
        return this.outId;
    }

    public SendSmsVerifyCodeRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public SendSmsVerifyCodeRequest setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
        return this;
    }
    public String getPhoneNumber() {
        return this.phoneNumber;
    }

    public SendSmsVerifyCodeRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public SendSmsVerifyCodeRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public SendSmsVerifyCodeRequest setReturnVerifyCode(Boolean returnVerifyCode) {
        this.returnVerifyCode = returnVerifyCode;
        return this;
    }
    public Boolean getReturnVerifyCode() {
        return this.returnVerifyCode;
    }

    public SendSmsVerifyCodeRequest setSchemeName(String schemeName) {
        this.schemeName = schemeName;
        return this;
    }
    public String getSchemeName() {
        return this.schemeName;
    }

    public SendSmsVerifyCodeRequest setSignName(String signName) {
        this.signName = signName;
        return this;
    }
    public String getSignName() {
        return this.signName;
    }

    public SendSmsVerifyCodeRequest setSmsUpExtendCode(String smsUpExtendCode) {
        this.smsUpExtendCode = smsUpExtendCode;
        return this;
    }
    public String getSmsUpExtendCode() {
        return this.smsUpExtendCode;
    }

    public SendSmsVerifyCodeRequest setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
        return this;
    }
    public String getTemplateCode() {
        return this.templateCode;
    }

    public SendSmsVerifyCodeRequest setTemplateParam(String templateParam) {
        this.templateParam = templateParam;
        return this;
    }
    public String getTemplateParam() {
        return this.templateParam;
    }

    public SendSmsVerifyCodeRequest setValidTime(Long validTime) {
        this.validTime = validTime;
        return this;
    }
    public Long getValidTime() {
        return this.validTime;
    }

}

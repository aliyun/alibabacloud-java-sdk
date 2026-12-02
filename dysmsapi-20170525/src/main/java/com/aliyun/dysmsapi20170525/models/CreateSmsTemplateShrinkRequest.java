// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class CreateSmsTemplateShrinkRequest extends TeaModel {
    /**
     * <p>The business scenario.</p>
     * <ul>
     * <li>If the scenarios of the SMS signature associated with the template is &quot;Online app&quot;, <code>ApplySceneContent</code> must be an app link starting with <code>http://</code> or <code>https://</code>.</li>
     * <li>If the scenarios of the SMS signature associated with the template is &quot;Registered trademark name&quot; or &quot;Enterprise or public institution name&quot;, <code>ApplySceneContent</code> is required.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.aliyun.com/">http://www.aliyun.com/</a></p>
     */
    @NameInMap("ApplySceneContent")
    public String applySceneContent;

    /**
     * <p>The international/Hong Kong (China), Macao (China), and Taiwan (China) template type. This parameter is required when the <strong>TemplateType</strong> parameter is set to <strong>3</strong>. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: SMS notification.</li>
     * <li><strong>1</strong>: Promotional SMS.</li>
     * <li><strong>2</strong>: Verification code.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("IntlType")
    public Integer intlType;

    /**
     * <p>Additional materials. You can upload business proof files or business screenshots to help reviewers understand your business details. If you are applying for a promotional SMS template (TemplateType is 2), upload user authorization proof materials. For specifications, see <a href="https://help.aliyun.com/document_detail/312341.html">User authorization proof material upload specifications</a>.</p>
     */
    @NameInMap("MoreData")
    public String moreDataShrink;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The signature name to associate with the template. The associated SMS signature must be an approved signature.</p>
     * <notice>
     * 
     * <ul>
     * <li><p>This parameter is required when the TemplateType parameter is set to <strong>0</strong>, <strong>1</strong>, or <strong>2</strong>.</p>
     * </li>
     * <li><p>Associating a signature can improve the review efficiency. The signature associated here is not related to the signature selected when sending SMS messages.</notice></p>
     * </li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Verification code signature</p>
     */
    @NameInMap("RelatedSignName")
    public String relatedSignName;

    /**
     * <p>Describe your SMS business scenario or provide an online link to the business scenario, and provide a complete SMS example with variable values filled in. Complete information helps improve the template approval rate. Failure to follow the specifications or leaving this field empty may affect the template review result.</p>
     * 
     * <strong>example:</strong>
     * <p>Apply for verification code SMS</p>
     */
    @NameInMap("Remark")
    public String remark;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The Short Message Service specification code. Only verification code type templates support selecting an SMS service specification.</p>
     */
    @NameInMap("SaleSkuCode")
    public String saleSkuCode;

    /**
     * <p>The template content. The content can be up to 500 characters in length.</p>
     * <p>The template content and variable content must comply with the <a href="https://help.aliyun.com/document_detail/463161.html">SMS template specifications</a>. Otherwise, the template will fail the review. You can also view common template examples on the <a href="https://dysms.console.aliyun.com/domestic/text/template/add">Apply for template</a> page. Using example templates can improve the review efficiency and approval rate. For variable specifications, see <a href="https://help.aliyun.com/document_detail/2806243.html">TemplateContent parameter variable specifications</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>You are registering a mobile phone number. The verification code is ${code}, valid for 5 minutes</p>
     */
    @NameInMap("TemplateContent")
    public String templateContent;

    /**
     * <p>The template name. The name can be up to 30 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Verification code</p>
     */
    @NameInMap("TemplateName")
    public String templateName;

    /**
     * <p>The template variable rules. For how to fill in variable rules, see the <a href="https://help.aliyun.com/document_detail/2806243.html">example documentation</a>.</p>
     * <blockquote>
     * <ul>
     * <li>This field is required if the SMS template contains variables.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>{&quot;code&quot;:&quot;characterWithNumber2&quot;}</p>
     */
    @NameInMap("TemplateRule")
    public String templateRule;

    /**
     * <p>The SMS type. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Verification code.</li>
     * <li><strong>1</strong>: SMS notification.</li>
     * <li><strong>2</strong>: Promotional SMS.</li>
     * <li><strong>3</strong>: International/Hong Kong (China), Macao (China), and Taiwan (China) message.</li>
     * </ul>
     * <blockquote>
     * <p>Only users that have completed enterprise identity authentication can apply for promotional SMS and international/Hong Kong (China), Macao (China), and Taiwan (China) messages. For details about the differences between individual and enterprise user privileges, see <a href="https://www.alibabacloud.com/help/en/sms/user-guide/usage-notes">Usage notes</a>.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("TemplateType")
    public Integer templateType;

    /**
     * <blockquote>
     * <p>Warning: 
     * To manage SMS content security, SMS content that contains traffic-driving information such as phone numbers and links may be blocked by carriers, resulting in delivery failures. Avoid including such information in SMS templates to reduce the risk of delivery failures.</p>
     * </blockquote>
     * <p>The JSON string of the traffic-driving information list.</p>
     * <blockquote>
     * <p>Notice: Pass the value as a JSON string.</p>
     * </blockquote>
     * <h3>1. Field description:</h3>
     * <p>{
     *     &quot;trafficDrivingType&quot;:&quot;Traffic-driving type&quot;,
     *     &quot;trafficDrivingContent&quot;:&quot;Traffic-driving content&quot;,
     *     &quot;variableName&quot;:&quot;Variable name&quot;,
     *     &quot;companyName&quot;:&quot;Enterprise or public institution name&quot;,
     *     &quot;organizationCode&quot;:&quot;Unified social credit code&quot;,
     *     &quot;icpNo&quot;:&quot;ICP filing/license number&quot;,
     *     &quot;icpPicOssKey&quot;:&quot;ICP filing screenshot OssKey&quot;,
     *     &quot;companyDifferentFromSignQuaReason&quot;:&quot;Reason why the enterprise name differs from the signature qualification&quot;
     * }</p>
     * <h3>2. Precautions:</h3>
     * <ul>
     * <li><p>If the content is not a variable, do not pass variableName.</p>
     * </li>
     * <li><p>If the enterprise or public institution name differs from the enterprise name in the signature qualification, pass companyDifferentFromSignQuaReason.</p>
     * </li>
     * <li><p>If trafficDrivingType=DOMAIN, pass all parameters.</p>
     * </li>
     * <li><p>If trafficDrivingType is set to other values, pass trafficDrivingType, trafficDrivingContent, variableName (as needed), companyName, organizationCode, and companyDifferentFromSignQuaReason (as needed).</p>
     * </li>
     * </ul>
     * <h3>3. Enumerated values for trafficDrivingType:</h3>
     * <blockquote>
     * <p>Warning: Due to regulatory requirements, mobile phone numbers are not supported.</p>
     * </blockquote>
     * <ul>
     * <li>DOMAIN: domain name link.</li>
     * <li>FIXED_PHONE: landline phone number.</li>
     * <li>400_PHONE: phone number starting with 400.</li>
     * <li>800_PHONE: phone number starting with 800.</li>
     * <li>95_PHONE: phone number starting with 95.</li>
     * <li>96_PHONE: phone number starting with 96.</li>
     * <li>1_PHONE: phone number starting with 1, 3 to 8 digits.</li>
     * <li>OTHER_PHONE: other phone number.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;trafficDrivingType&quot;:&quot;DOMAIN&quot;,&quot;trafficDrivingContent&quot;:&quot;aliyun.com&quot;,&quot;companyName&quot;:&quot;Alibaba Cloud Computing Co., Ltd.&quot;,&quot;organizationCode&quot;:&quot;91330<strong><strong>73959654P&quot;,&quot;icpNo&quot;:&quot;ZheB2-20</strong></strong>01-4&quot;,&quot;icpPicOssKey&quot;:&quot;db7784d8-cb0c-498f-<strong><strong>-295f1ad6d665_mf29l7nf.png&quot;, &quot;companyDifferentFromSignQuaReason&quot;:&quot;This is an explanation&quot;},{&quot;trafficDrivingType&quot;:&quot;1_PHONE&quot;,&quot;trafficDrivingContent&quot;:&quot;1</strong>86&quot;,&quot;variableName&quot;:&quot;my1Phone&quot;,&quot;companyName&quot;:&quot;Alibaba Cloud Computing Co., Ltd.&quot;,&quot;organizationCode&quot;:&quot;91330**</strong>73959654P&quot;,&quot;companyDifferentFromSignQuaReason&quot;:&quot;This is an explanation&quot;}]</p>
     */
    @NameInMap("TrafficDriving")
    public String trafficDriving;

    public static CreateSmsTemplateShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSmsTemplateShrinkRequest self = new CreateSmsTemplateShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateSmsTemplateShrinkRequest setApplySceneContent(String applySceneContent) {
        this.applySceneContent = applySceneContent;
        return this;
    }
    public String getApplySceneContent() {
        return this.applySceneContent;
    }

    public CreateSmsTemplateShrinkRequest setIntlType(Integer intlType) {
        this.intlType = intlType;
        return this;
    }
    public Integer getIntlType() {
        return this.intlType;
    }

    public CreateSmsTemplateShrinkRequest setMoreDataShrink(String moreDataShrink) {
        this.moreDataShrink = moreDataShrink;
        return this;
    }
    public String getMoreDataShrink() {
        return this.moreDataShrink;
    }

    public CreateSmsTemplateShrinkRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public CreateSmsTemplateShrinkRequest setRelatedSignName(String relatedSignName) {
        this.relatedSignName = relatedSignName;
        return this;
    }
    public String getRelatedSignName() {
        return this.relatedSignName;
    }

    public CreateSmsTemplateShrinkRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public CreateSmsTemplateShrinkRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public CreateSmsTemplateShrinkRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public CreateSmsTemplateShrinkRequest setSaleSkuCode(String saleSkuCode) {
        this.saleSkuCode = saleSkuCode;
        return this;
    }
    public String getSaleSkuCode() {
        return this.saleSkuCode;
    }

    public CreateSmsTemplateShrinkRequest setTemplateContent(String templateContent) {
        this.templateContent = templateContent;
        return this;
    }
    public String getTemplateContent() {
        return this.templateContent;
    }

    public CreateSmsTemplateShrinkRequest setTemplateName(String templateName) {
        this.templateName = templateName;
        return this;
    }
    public String getTemplateName() {
        return this.templateName;
    }

    public CreateSmsTemplateShrinkRequest setTemplateRule(String templateRule) {
        this.templateRule = templateRule;
        return this;
    }
    public String getTemplateRule() {
        return this.templateRule;
    }

    public CreateSmsTemplateShrinkRequest setTemplateType(Integer templateType) {
        this.templateType = templateType;
        return this;
    }
    public Integer getTemplateType() {
        return this.templateType;
    }

    public CreateSmsTemplateShrinkRequest setTrafficDriving(String trafficDriving) {
        this.trafficDriving = trafficDriving;
        return this;
    }
    public String getTrafficDriving() {
        return this.trafficDriving;
    }

}

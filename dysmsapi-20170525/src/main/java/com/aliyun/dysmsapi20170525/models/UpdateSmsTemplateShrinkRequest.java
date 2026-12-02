// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class UpdateSmsTemplateShrinkRequest extends TeaModel {
    /**
     * <p>The business scenario.</p>
     * <ul>
     * <li>If the scenario of the SMS signature associated with the template is &quot;Online APP&quot;, <code>ApplySceneContent</code> must be an app link that starts with <code>http://</code> or <code>https://</code>.</li>
     * <li>If the scenario of the SMS signature associated with the template is &quot;Registered trademark name&quot; or &quot;Enterprise or public institution name&quot;, <code>ApplySceneContent</code> is required.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p><a href="http://www.aliyun.com/">http://www.aliyun.com/</a></p>
     */
    @NameInMap("ApplySceneContent")
    public String applySceneContent;

    /**
     * <p>The international or Chinese Hong Kong, Chinese Macao, or Chinese Taiwan template type. When the <strong>TemplateType</strong> parameter is set to <strong>3</strong>, set this parameter for international or Chinese Hong Kong, Chinese Macao, or Chinese Taiwan templates. Valid values:</p>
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
     * <p>Additional materials. You can upload supplementary business proof files or business screenshots to help reviewers understand your business details. If the SMS template you are applying for is a promotional SMS (TemplateType is 2), upload user authorization proof materials. For details, see <a href="https://help.aliyun.com/document_detail/312341.html">User authorization proof material upload specifications</a>.</p>
     */
    @NameInMap("MoreData")
    public String moreDataShrink;

    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The SMS signature associated with the template application.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud</p>
     */
    @NameInMap("RelatedSignName")
    public String relatedSignName;

    /**
     * <p>Describe the business scenario in which you use SMS or provide an online link to the business scenario. Provide a complete SMS example with variable content filled in. Complete information helps improve the template review pass rate. If you do not fill in the information as required or leave it empty, the template review may be affected.</p>
     * 
     * <strong>example:</strong>
     * <p>Verification code for login scenario</p>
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
     * <p>The code of the template that failed the review. You can view the codes of templates that failed the review on the <a href="https://dysms.console.aliyun.com/domestic/text/template">China Mainland Messages &gt; Template Management</a> tab in the console. You can also call the <a href="~~QuerySmsTemplateList~~">QuerySmsTemplateList</a> operation to query the codes of templates that failed the review.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SMS_152550****</p>
     */
    @NameInMap("TemplateCode")
    public String templateCode;

    /**
     * <p>The template content. The content can be up to 500 characters in length.</p>
     * <p>The template content and variable content must comply with the <a href="https://help.aliyun.com/document_detail/463161.html">SMS template specifications</a>. Otherwise, the template will fail the review. You can also view common template examples on the <a href="https://dysms.console.aliyun.com/domestic/text/template/add">Apply for Template</a> page. Using example templates can improve the review efficiency and success rate. For variable specifications, see <a href="https://help.aliyun.com/document_detail/2806243.html">TemplateContent parameter variable specifications</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>You are applying for mobile registration. The verification code is ${code}, valid for 5 minutes!</p>
     */
    @NameInMap("TemplateContent")
    public String templateContent;

    /**
     * <p>The template name. The name can be up to 30 characters in length. You can view the names of templates that failed the review on the <a href="https://dysms.console.aliyun.com/domestic/text/template">China Mainland Messages &gt; Template Management</a> tab in the console. You can also call the <a href="~~QuerySmsTemplateList~~">QuerySmsTemplateList</a> operation to query the names of SMS templates that failed the review.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Verification code template</p>
     */
    @NameInMap("TemplateName")
    public String templateName;

    /**
     * <p>The template variable rules. For information about how to fill in variable rules, see the <a href="https://help.aliyun.com/document_detail/2806243.html">example documentation</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;code&quot;:&quot;characterWithNumber&quot;}</p>
     */
    @NameInMap("TemplateRule")
    public String templateRule;

    /**
     * <p>The SMS type. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Verification code.</li>
     * <li><strong>1</strong>: SMS notification.</li>
     * <li><strong>2</strong>: Promotional SMS.</li>
     * <li><strong>3</strong>: International or Chinese Hong Kong, Chinese Macao, or Chinese Taiwan message.</li>
     * </ul>
     * <blockquote>
     * <p>Only enterprise-authenticated users can apply for promotional SMS and international or Chinese Hong Kong, Chinese Macao, or Chinese Taiwan messages. For details about the differences between individual and enterprise user privileges, see <a href="https://www.alibabacloud.com/help/en/sms/user-guide/usage-notes">Usage notes</a>.</p>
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
     * <p>Notice: The value is in JSON format. Convert it to a string before passing it in.</p>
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
     *     &quot;companyDifferentFromSignQuaReason&quot;:&quot;Reason why the enterprise or public institution name differs from the signature qualification&quot;
     * }</p>
     * <h3>2. Precautions:</h3>
     * <ul>
     * <li><p>If the value is not a variable, do not pass in variableName.</p>
     * </li>
     * <li><p>If the enterprise or public institution name differs from the enterprise or public institution name in the signature qualification, pass in companyDifferentFromSignQuaReason.</p>
     * </li>
     * <li><p>If trafficDrivingType=DOMAIN, pass in all parameters.</p>
     * </li>
     * <li><p>If trafficDrivingType is set to other values, pass in trafficDrivingType, trafficDrivingContent, variableName (as needed), companyName, organizationCode, and companyDifferentFromSignQuaReason (as needed).</p>
     * </li>
     * </ul>
     * <h3>3. Enumeration values for trafficDrivingType:</h3>
     * <blockquote>
     * <p>Warning: Due to regulatory requirements, mobile phone numbers are not supported.</p>
     * </blockquote>
     * <ul>
     * <li>DOMAIN: Domain name link.</li>
     * <li>FIXED_PHONE: Landline phone number.</li>
     * <li>400_PHONE: Phone number starting with 400.</li>
     * <li>800_PHONE: Phone number starting with 800.</li>
     * <li>95_PHONE: Phone number starting with 95.</li>
     * <li>96_PHONE: Phone number starting with 96.</li>
     * <li>1_PHONE: Phone number starting with 1, 3 to 8 digits.</li>
     * <li>OTHER_PHONE: Other phone numbers.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;trafficDrivingType&quot;:&quot;DOMAIN&quot;,&quot;trafficDrivingContent&quot;:&quot;aliyun.com&quot;,&quot;companyName&quot;:&quot;Alibaba Cloud Computing Co., Ltd.&quot;,&quot;organizationCode&quot;:&quot;91330<strong><strong>73959654P&quot;,&quot;icpNo&quot;:&quot;ZheB2-20</strong></strong>01-4&quot;,&quot;icpPicOssKey&quot;:&quot;db7784d8-cb0c-498f-<strong><strong>-295f1ad6d665_mf29l7nf.png&quot;,&quot;companyDifferentFromSignQuaReason&quot;:&quot;This is an explanatory note&quot;},{&quot;trafficDrivingType&quot;:&quot;1_PHONE&quot;,&quot;trafficDrivingContent&quot;:&quot;1</strong>86&quot;,&quot;variableName&quot;:&quot;my1Phone&quot;,&quot;companyName&quot;:&quot;Alibaba Cloud Computing Co., Ltd.&quot;,&quot;organizationCode&quot;:&quot;91330**</strong>73959654P&quot;,&quot;companyDifferentFromSignQuaReason&quot;:&quot;This is an explanatory note&quot;}]</p>
     */
    @NameInMap("TrafficDriving")
    public String trafficDriving;

    public static UpdateSmsTemplateShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateSmsTemplateShrinkRequest self = new UpdateSmsTemplateShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateSmsTemplateShrinkRequest setApplySceneContent(String applySceneContent) {
        this.applySceneContent = applySceneContent;
        return this;
    }
    public String getApplySceneContent() {
        return this.applySceneContent;
    }

    public UpdateSmsTemplateShrinkRequest setIntlType(Integer intlType) {
        this.intlType = intlType;
        return this;
    }
    public Integer getIntlType() {
        return this.intlType;
    }

    public UpdateSmsTemplateShrinkRequest setMoreDataShrink(String moreDataShrink) {
        this.moreDataShrink = moreDataShrink;
        return this;
    }
    public String getMoreDataShrink() {
        return this.moreDataShrink;
    }

    public UpdateSmsTemplateShrinkRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public UpdateSmsTemplateShrinkRequest setRelatedSignName(String relatedSignName) {
        this.relatedSignName = relatedSignName;
        return this;
    }
    public String getRelatedSignName() {
        return this.relatedSignName;
    }

    public UpdateSmsTemplateShrinkRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public UpdateSmsTemplateShrinkRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public UpdateSmsTemplateShrinkRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public UpdateSmsTemplateShrinkRequest setSaleSkuCode(String saleSkuCode) {
        this.saleSkuCode = saleSkuCode;
        return this;
    }
    public String getSaleSkuCode() {
        return this.saleSkuCode;
    }

    public UpdateSmsTemplateShrinkRequest setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
        return this;
    }
    public String getTemplateCode() {
        return this.templateCode;
    }

    public UpdateSmsTemplateShrinkRequest setTemplateContent(String templateContent) {
        this.templateContent = templateContent;
        return this;
    }
    public String getTemplateContent() {
        return this.templateContent;
    }

    public UpdateSmsTemplateShrinkRequest setTemplateName(String templateName) {
        this.templateName = templateName;
        return this;
    }
    public String getTemplateName() {
        return this.templateName;
    }

    public UpdateSmsTemplateShrinkRequest setTemplateRule(String templateRule) {
        this.templateRule = templateRule;
        return this;
    }
    public String getTemplateRule() {
        return this.templateRule;
    }

    public UpdateSmsTemplateShrinkRequest setTemplateType(Integer templateType) {
        this.templateType = templateType;
        return this;
    }
    public Integer getTemplateType() {
        return this.templateType;
    }

    public UpdateSmsTemplateShrinkRequest setTrafficDriving(String trafficDriving) {
        this.trafficDriving = trafficDriving;
        return this;
    }
    public String getTrafficDriving() {
        return this.trafficDriving;
    }

}

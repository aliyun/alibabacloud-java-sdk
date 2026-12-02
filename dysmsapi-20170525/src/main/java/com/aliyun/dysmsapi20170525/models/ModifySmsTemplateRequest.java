// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class ModifySmsTemplateRequest extends TeaModel {
    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The application description for the SMS template. The description can be up to 100 characters in length.</p>
     * <p>This is reference information for template review. A complete application description helps reviewers understand your business scenarios and improves review efficiency. Guidelines:</p>
     * <ul>
     * <li>You can provide the usage scenarios of your launched business.</li>
     * <li>You can provide SMS examples in real scenarios to reflect your business scenarios.</li>
     * <li>You can provide the parameter passing content of variables to describe the business usage scenarios in detail and explain the reasons for choosing the variable attributes.</li>
     * <li>You can provide website links, ICP-filed domain names, or app store download links for your actual business.</li>
     * <li>For logon scenarios, you can provide a test account and password.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Mobile phone registration and logon</p>
     */
    @NameInMap("Remark")
    public String remark;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The code of the SMS template that failed the review.</p>
     * <ul>
     * <li>Call the <a href="https://help.aliyun.com/document_detail/419288.html">QuerySmsTemplateList</a> API operation to obtain the code of the SMS template that failed the review.</li>
     * <li>View the code of the SMS template that failed the review on the <a href="https://dysms.console.aliyun.com/domestic/text/template">Template Management</a> page.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SMS_15255****</p>
     */
    @NameInMap("TemplateCode")
    public String templateCode;

    /**
     * <p>The template content. The content can be up to 500 characters in length.</p>
     * <p>The template content and variable content must comply with the <a href="https://help.aliyun.com/document_detail/463161.html">SMS template specifications</a>. Otherwise, the template fails the review. You can also view common template examples on the <a href="https://dysms.console.aliyun.com/domestic/text/template/add">Apply for Template</a> page. Using example templates can improve review efficiency and success rate. For variable specifications, see <a href="https://help.aliyun.com/document_detail/2806243.html">Variable specifications for the TemplateContent parameter</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>You are applying for mobile phone registration. The verification code is: ${code}. It is valid for 5 minutes!</p>
     */
    @NameInMap("TemplateContent")
    public String templateContent;

    /**
     * <p>The template name. The name must be 1 to 30 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Verification code template</p>
     */
    @NameInMap("TemplateName")
    public String templateName;

    /**
     * <p>The SMS type. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: Verification code.</li>
     * <li><strong>1</strong>: SMS notification.</li>
     * <li><strong>2</strong>: Promotional SMS.</li>
     * <li><strong>3</strong>: International, Hong Kong, Macao, and Taiwan messages.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("TemplateType")
    public Integer templateType;

    public static ModifySmsTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifySmsTemplateRequest self = new ModifySmsTemplateRequest();
        return TeaModel.build(map, self);
    }

    public ModifySmsTemplateRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public ModifySmsTemplateRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public ModifySmsTemplateRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public ModifySmsTemplateRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public ModifySmsTemplateRequest setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
        return this;
    }
    public String getTemplateCode() {
        return this.templateCode;
    }

    public ModifySmsTemplateRequest setTemplateContent(String templateContent) {
        this.templateContent = templateContent;
        return this;
    }
    public String getTemplateContent() {
        return this.templateContent;
    }

    public ModifySmsTemplateRequest setTemplateName(String templateName) {
        this.templateName = templateName;
        return this;
    }
    public String getTemplateName() {
        return this.templateName;
    }

    public ModifySmsTemplateRequest setTemplateType(Integer templateType) {
        this.templateType = templateType;
        return this;
    }
    public Integer getTemplateType() {
        return this.templateType;
    }

}

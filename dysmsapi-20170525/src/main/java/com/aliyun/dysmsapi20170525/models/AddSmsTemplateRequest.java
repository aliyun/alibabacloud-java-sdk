// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class AddSmsTemplateRequest extends TeaModel {
    @NameInMap("OwnerId")
    public Long ownerId;

    /**
     * <p>The description of the SMS template application. The description can be up to 100 characters in length.</p>
     * <p>The description serves as reference information for template review. A complete description helps reviewers understand your business scenario and improves review efficiency. Guidelines:</p>
     * <ul>
     * <li>Provide the usage scenario of your launched business.</li>
     * <li>Provide real-scenario SMS examples that reflect your business scenario.</li>
     * <li>Provide the parameter values of variables and describe the business scenario and the reason for selecting the variable attributes in detail.</li>
     * <li>Provide the website link, ICP-filed domain name, or app marketplace download link of your actual business.</li>
     * <li>For logon scenarios, provide a test account and password.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Apply for verification code SMS.</p>
     */
    @NameInMap("Remark")
    public String remark;

    @NameInMap("ResourceOwnerAccount")
    public String resourceOwnerAccount;

    @NameInMap("ResourceOwnerId")
    public Long resourceOwnerId;

    /**
     * <p>The template content. The content can be up to 500 characters in length.</p>
     * <p>The template content and variable content must comply with the <a href="https://help.aliyun.com/document_detail/463161.html">SMS template specifications</a>. Otherwise, the template will fail the review. You can also view common template examples on the <a href="https://dysms.console.aliyun.com/domestic/text/template/add">Apply for template</a> page. Using example templates can improve the review efficiency and approval rate. For more information about variable specifications, see <a href="https://help.aliyun.com/document_detail/2806243.html">TemplateContent parameter variable specifications</a>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>You are applying for mobile registration. The verification code is ${code}, valid for 5 minutes.</p>
     */
    @NameInMap("TemplateContent")
    public String templateContent;

    /**
     * <p>The template name. The name can be up to 30 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Verification code.</p>
     */
    @NameInMap("TemplateName")
    public String templateName;

    /**
     * <p>The SMS type. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: authenticate.</li>
     * <li><strong>1</strong>: SMS notification.</li>
     * <li><strong>2</strong>: promotional SMS.</li>
     * <li><strong>3</strong>: international/Hong Kong, Macao, and Taiwan message.</li>
     * </ul>
     * <blockquote>
     * <p>Only users who verify your identity - Enterprise account can apply for promotional SMS messages and international/Hong Kong, Macao, and Taiwan messages. For details about the differences between individual and enterprise user privileges, see <a href="https://help.aliyun.com/document_detail/55324.html">Before you begin</a>.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("TemplateType")
    public Integer templateType;

    public static AddSmsTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        AddSmsTemplateRequest self = new AddSmsTemplateRequest();
        return TeaModel.build(map, self);
    }

    public AddSmsTemplateRequest setOwnerId(Long ownerId) {
        this.ownerId = ownerId;
        return this;
    }
    public Long getOwnerId() {
        return this.ownerId;
    }

    public AddSmsTemplateRequest setRemark(String remark) {
        this.remark = remark;
        return this;
    }
    public String getRemark() {
        return this.remark;
    }

    public AddSmsTemplateRequest setResourceOwnerAccount(String resourceOwnerAccount) {
        this.resourceOwnerAccount = resourceOwnerAccount;
        return this;
    }
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    public AddSmsTemplateRequest setResourceOwnerId(Long resourceOwnerId) {
        this.resourceOwnerId = resourceOwnerId;
        return this;
    }
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    public AddSmsTemplateRequest setTemplateContent(String templateContent) {
        this.templateContent = templateContent;
        return this;
    }
    public String getTemplateContent() {
        return this.templateContent;
    }

    public AddSmsTemplateRequest setTemplateName(String templateName) {
        this.templateName = templateName;
        return this;
    }
    public String getTemplateName() {
        return this.templateName;
    }

    public AddSmsTemplateRequest setTemplateType(Integer templateType) {
        this.templateType = templateType;
        return this;
    }
    public Integer getTemplateType() {
        return this.templateType;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dysmsapi20170525.models;

import com.aliyun.tea.*;

public class CreateRCSTemplateRequest extends TeaModel {
    /**
     * <p>The message signature name.</p>
     * <ul>
     * <li><p>Text template: You can specify multiple signatures. Separate multiple signatures with commas (,).</p>
     * </li>
     * <li><p>Rich media template: You can specify only one signature.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Alibaba Cloud 1,Alibaba Cloud 2</p>
     */
    @NameInMap("RelatedSignNames")
    public String relatedSignNames;

    /**
     * <p>The template content.</p>
     * <ul>
     * <li><p>For a plain text template, the value is a string.</p>
     * </li>
     * <li><p>For a rich media template, the value is in JSON format or the full variable mode ${Content}. The rich media JSON structure includes a Cards array and a Layout object. For more information, see the TemplateContent rich media template JSON structure below.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Dear user ${username}, your account ${account} has reached the daily sending limit today</p>
     */
    @NameInMap("TemplateContent")
    public String templateContent;

    /**
     * <p>The templatetype. Valid values:</p>
     * <ul>
     * <li><strong>PLAIN_TEXT</strong>: plain text template.</li>
     * <li><strong>RICH_MEDIA</strong>: rich media template.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>RICH_MEDIA</p>
     */
    @NameInMap("TemplateFormat")
    public String templateFormat;

    /**
     * <p>The floating menu in JSON format. You must pass the complete floating menu JSON with suggestions as the root field, such as {&quot;suggestions&quot;:[...]}. For the specific structure and field constraints, see the TemplateMenu floating menu syntax description in the supplementary description of request parameters.</p>
     * <ul>
     * <li>The full variable mode is supported. That is, TemplateMenu is set to ${param_key}. The variable type must be MENU_ANY, and the variable must exclusively occupy the entire value of TemplateMenu. Concatenation is not allowed.</li>
     * <li>The embedded menu Cards[].CardMenu within a card also supports the MENU_ANY full variable.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;suggestions&quot;:[{&quot;action&quot;:{&quot;dialerAction&quot;:{&quot;dialPhoneNumber&quot;:{&quot;phoneNumber&quot;:&quot;+8617928222350&quot;}},&quot;displayText&quot;:&quot;Call a phone number&quot;,&quot;postback&quot;:{&quot;data&quot;:&quot;set_by_chatbot_open_dialer&quot;}}}]}</p>
     */
    @NameInMap("TemplateMenu")
    public String templateMenu;

    /**
     * <p>The template name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SMS threshold alert template</p>
     */
    @NameInMap("TemplateName")
    public String templateName;

    /**
     * <p>The template variable rules in JSON format. The rules must correspond one-to-one with the variables in the template content. The format is {&quot;Variable name 1&quot;:&quot;Variable type 1&quot;,&quot;Variable name 2&quot;:&quot;Variable type 2&quot;}. Valid values for the variable type:</p>
     * <ul>
     * <li><strong>ANY</strong>: any text variable. Used for Card.Title, Card.Description, or plain text template content. It can be concatenated with constants or other variables.</li>
     * <li><strong>MEDIA</strong>: asset code variable. It must exclusively occupy the entire value of the MediaCode field and cannot be concatenated. The value is the asset code (assetCode).</li>
     * <li><strong>MENU_ANY</strong>: floating menu full variable. It must exclusively occupy the entire value of TemplateMenu or CardMenu within a card. For example, if TemplateMenu is set to ${menu}, it cannot be concatenated. You must pass the complete menu JSON when sending the message.</li>
     * <li><strong>RCS_ANY</strong>: rich media full variable. It must exclusively occupy the entire TemplateContent. That is, TemplateContent is set to ${Content} and cannot be concatenated.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>{&quot;title&quot;:&quot;ANY&quot;,&quot;mediaCode&quot;:&quot;MEDIA&quot;,&quot;menu&quot;:&quot;MENU_ANY&quot;}</p>
     */
    @NameInMap("TemplateRule")
    public String templateRule;

    /**
     * <p>The message type. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: verification code.</li>
     * <li><strong>1</strong>: notification message.</li>
     * <li><strong>2</strong>: promotional message.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("TemplateType")
    public Long templateType;

    public static CreateRCSTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateRCSTemplateRequest self = new CreateRCSTemplateRequest();
        return TeaModel.build(map, self);
    }

    public CreateRCSTemplateRequest setRelatedSignNames(String relatedSignNames) {
        this.relatedSignNames = relatedSignNames;
        return this;
    }
    public String getRelatedSignNames() {
        return this.relatedSignNames;
    }

    public CreateRCSTemplateRequest setTemplateContent(String templateContent) {
        this.templateContent = templateContent;
        return this;
    }
    public String getTemplateContent() {
        return this.templateContent;
    }

    public CreateRCSTemplateRequest setTemplateFormat(String templateFormat) {
        this.templateFormat = templateFormat;
        return this;
    }
    public String getTemplateFormat() {
        return this.templateFormat;
    }

    public CreateRCSTemplateRequest setTemplateMenu(String templateMenu) {
        this.templateMenu = templateMenu;
        return this;
    }
    public String getTemplateMenu() {
        return this.templateMenu;
    }

    public CreateRCSTemplateRequest setTemplateName(String templateName) {
        this.templateName = templateName;
        return this;
    }
    public String getTemplateName() {
        return this.templateName;
    }

    public CreateRCSTemplateRequest setTemplateRule(String templateRule) {
        this.templateRule = templateRule;
        return this;
    }
    public String getTemplateRule() {
        return this.templateRule;
    }

    public CreateRCSTemplateRequest setTemplateType(Long templateType) {
        this.templateType = templateType;
        return this;
    }
    public Long getTemplateType() {
        return this.templateType;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ApplyAlertRuleTemplateRequest extends TeaModel {
    /**
     * <p>Specifies whether to execute the task in the background. Valid values: <code>true</code>: Submits the task for background execution and immediately returns the initial processing result. <code>false</code>: Executes the task synchronously and returns the current processing result. Default value: <code>false</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("async")
    public String async;

    /**
     * <p>The call source for delivering the alert rule. For example, <code>health</code> indicates the health service.</p>
     * 
     * <strong>example:</strong>
     * <p>health</p>
     */
    @NameInMap("bizType")
    public String bizType;

    /**
     * <p>The location and filter conditions of the Runbook template, specified as a JSON string. <code>runbookSetName</code> is the required name of the rule set, and <code>runbookDomain</code> is the domain of the rule set. You can use <code>runbookTemplateName</code> and <code>runbookRuleName</code> to filter templates or rules. To specify multiple rules, use <code>runbookRuleNameList</code>. A single rule name takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;runbookDomain&quot;:&quot;acs&quot;,&quot;runbookSetName&quot;:&quot;acs.cms.demo.health&quot;}</p>
     */
    @NameInMap("body")
    public String body;

    /**
     * <p>Specifies the language for the display name, summary, and description of the alert rule. Valid values: <code>zh</code> for Chinese and <code>en</code> for English. Default value: <code>zh</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("lang")
    public String lang;

    /**
     * <p>The source type of the alert rule template. Set this parameter to <code>Runbook</code> when applying a Runbook template.</p>
     * 
     * <strong>example:</strong>
     * <p>Runbook</p>
     */
    @NameInMap("sourceType")
    public String sourceType;

    /**
     * <p>The UUID of the alert rule template. Omit this parameter when applying a template through Runbook.</p>
     * 
     * <strong>example:</strong>
     * <p>template-6f3a2d10-9c48-4b7e-8a63-5d2c0e71f924</p>
     */
    @NameInMap("uuid")
    public String uuid;

    /**
     * <p>The target workspace to which the alert rule template is applied.</p>
     * 
     * <strong>example:</strong>
     * <p>example-cms-0000000000000000-cn-shanghai</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ApplyAlertRuleTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        ApplyAlertRuleTemplateRequest self = new ApplyAlertRuleTemplateRequest();
        return TeaModel.build(map, self);
    }

    public ApplyAlertRuleTemplateRequest setAsync(String async) {
        this.async = async;
        return this;
    }
    public String getAsync() {
        return this.async;
    }

    public ApplyAlertRuleTemplateRequest setBizType(String bizType) {
        this.bizType = bizType;
        return this;
    }
    public String getBizType() {
        return this.bizType;
    }

    public ApplyAlertRuleTemplateRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public ApplyAlertRuleTemplateRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public ApplyAlertRuleTemplateRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public ApplyAlertRuleTemplateRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

    public ApplyAlertRuleTemplateRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}

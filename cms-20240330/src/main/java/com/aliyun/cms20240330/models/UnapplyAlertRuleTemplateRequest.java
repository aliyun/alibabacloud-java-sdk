// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UnapplyAlertRuleTemplateRequest extends TeaModel {
    /**
     * <p>Specifies whether to execute the operation asynchronously. If you set this parameter to <code>true</code>, the initial result is returned immediately and the cancellation is executed in the background. If you set this parameter to <code>false</code>, the system waits for the processing to complete and returns the result.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("async")
    public String async;

    /**
     * <p>The call source identifier. For the health service, pass <code>health</code>.</p>
     * 
     * <strong>example:</strong>
     * <p>health</p>
     */
    @NameInMap("bizType")
    public String bizType;

    /**
     * <p>The parameters for canceling the application of a Runbook, passed as a JSON object string. runbookSetName is a required key that indicates the Runbook set name. You can use runbookDomain, runbookTemplateName, and runbookRuleName to limit the scope. When specifying multiple rules, omit runbookRuleName and pass a string array of rule names through runbookRuleNameList.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;runbookSetName&quot;:&quot;demo-runbook&quot;,&quot;runbookTemplateName&quot;:&quot;demo-template&quot;,&quot;runbookRuleName&quot;:&quot;demo-rule&quot;}</p>
     */
    @NameInMap("body")
    public String body;

    /**
     * <p>The request language identifier. <code>zh</code> indicates Chinese, and <code>en</code> indicates English.</p>
     * 
     * <strong>example:</strong>
     * <p>zh</p>
     */
    @NameInMap("lang")
    public String lang;

    /**
     * <p>The source type of the alert rule template. When canceling the application by Runbook, pass <code>Runbook</code> and leave uuid empty.</p>
     * 
     * <strong>example:</strong>
     * <p>Runbook</p>
     */
    @NameInMap("sourceType")
    public String sourceType;

    /**
     * <p>The historical identifier of the alert rule template. The method of directly canceling the application by identifier is deprecated. The field example is only used to identify the format of the historical identifier. For current requests, omit uuid, set sourceType to <code>Runbook</code>, and specify the scope of the cancellation through body.</p>
     * 
     * <strong>example:</strong>
     * <p>template-6f3a2d10-9c48-4b7e-8a63-5d2c0e71f924</p>
     */
    @NameInMap("uuid")
    public String uuid;

    /**
     * <p>The name of the CloudMonitor workspace where the alert rules to be deleted are located.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-workspace</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static UnapplyAlertRuleTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        UnapplyAlertRuleTemplateRequest self = new UnapplyAlertRuleTemplateRequest();
        return TeaModel.build(map, self);
    }

    public UnapplyAlertRuleTemplateRequest setAsync(String async) {
        this.async = async;
        return this;
    }
    public String getAsync() {
        return this.async;
    }

    public UnapplyAlertRuleTemplateRequest setBizType(String bizType) {
        this.bizType = bizType;
        return this;
    }
    public String getBizType() {
        return this.bizType;
    }

    public UnapplyAlertRuleTemplateRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public UnapplyAlertRuleTemplateRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public UnapplyAlertRuleTemplateRequest setSourceType(String sourceType) {
        this.sourceType = sourceType;
        return this;
    }
    public String getSourceType() {
        return this.sourceType;
    }

    public UnapplyAlertRuleTemplateRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

    public UnapplyAlertRuleTemplateRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}

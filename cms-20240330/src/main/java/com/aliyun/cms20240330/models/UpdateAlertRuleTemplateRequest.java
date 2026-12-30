// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateAlertRuleTemplateRequest extends TeaModel {
    /**
     * <p>The flat request body.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;uuid&quot;:&quot;template-fe802a16-663a-4d63-bade-2b2a9908f2f7&quot;,&quot;description&quot;:&quot;CPU usage alert template description&quot;}</p>
     */
    @NameInMap("body")
    public String body;

    /**
     * <p>The business source (monitoring type). Valid values:</p>
     * <ul>
     * <li>CI: CloudInsight.</li>
     * <li>CMS_ENT: Hybrid Cloud Monitoring.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CMS_ENT</p>
     */
    @NameInMap("lang")
    public String lang;

    /**
     * <p>The structured request body.</p>
     */
    @NameInMap("templateBody")
    public AlertRuleTemplateBody templateBody;

    /**
     * <p>The unique identifier of the custom alert rule template to update. If uuid is also provided in the request body, the value of this query parameter takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>template-fe802a16-663a-4d63-bade-2b2a9908f2f7</p>
     */
    @NameInMap("uuid")
    public String uuid;

    public static UpdateAlertRuleTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAlertRuleTemplateRequest self = new UpdateAlertRuleTemplateRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAlertRuleTemplateRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public UpdateAlertRuleTemplateRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public UpdateAlertRuleTemplateRequest setTemplateBody(AlertRuleTemplateBody templateBody) {
        this.templateBody = templateBody;
        return this;
    }
    public AlertRuleTemplateBody getTemplateBody() {
        return this.templateBody;
    }

    public UpdateAlertRuleTemplateRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}

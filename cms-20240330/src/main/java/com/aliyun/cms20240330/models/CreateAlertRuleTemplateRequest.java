// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateAlertRuleTemplateRequest extends TeaModel {
    /**
     * <p>The flat request body.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;templateName&quot;:&quot;prometheus-target-down&quot;,&quot;schemaVersion&quot;:&quot;v2&quot;,&quot;ruleConfigs&quot;:&quot;{&quot;datasourceConfig&quot;:{&quot;type&quot;:&quot;PROMETHEUS&quot;,&quot;regionId&quot;:&quot;cn-hangzhou&quot;},&quot;queryConfig&quot;:{&quot;type&quot;:&quot;PROMETHEUS_SINGLE_QUERY&quot;,&quot;expr&quot;:&quot;up == 0&quot;}}&quot;}</p>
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

    public static CreateAlertRuleTemplateRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAlertRuleTemplateRequest self = new CreateAlertRuleTemplateRequest();
        return TeaModel.build(map, self);
    }

    public CreateAlertRuleTemplateRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

    public CreateAlertRuleTemplateRequest setLang(String lang) {
        this.lang = lang;
        return this;
    }
    public String getLang() {
        return this.lang;
    }

    public CreateAlertRuleTemplateRequest setTemplateBody(AlertRuleTemplateBody templateBody) {
        this.templateBody = templateBody;
        return this;
    }
    public AlertRuleTemplateBody getTemplateBody() {
        return this.templateBody;
    }

}

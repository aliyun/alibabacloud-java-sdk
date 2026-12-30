// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertRuleTemplateBody extends TeaModel {
    /**
     * <p>The template description.</p>
     * 
     * <strong>example:</strong>
     * <p>Alert template for CPU usage consistently exceeding 80%</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>Business-level key-value labels, represented as a JSON object string, such as {&quot;env&quot;:&quot;prod&quot;}. The default value is an empty object. An empty string is equivalent to not passing this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;env&quot;:&quot;prod&quot;}</p>
     */
    @NameInMap("labels")
    public String labels;

    /**
     * <p>Supported only for custom v2 templates. You can specify a resource group when creating a template, which must be confirmed through pre-authentication. If omitted, it is determined by pre-checks. When updating an existing template, you can only omit this parameter or pass the original resource group. To migrate a resource group, use ChangeResourceGroup. You cannot set or modify the resource group through labels.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-example</p>
     */
    @NameInMap("resourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The rule configuration, represented as a v2 wire JSON object string. The top level must contain datasourceConfig.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;datasourceConfig&quot;:{&quot;type&quot;:&quot;PROMETHEUS&quot;,&quot;regionId&quot;:&quot;cn-hangzhou&quot;},&quot;queryConfig&quot;:{&quot;type&quot;:&quot;PROMQL_QUERY&quot;,&quot;expr&quot;:&quot;up == 0&quot;}}</p>
     */
    @NameInMap("ruleConfigs")
    public String ruleConfigs;

    /**
     * <p>Scenario tags, represented as a JSON array string, such as [&quot;Runbook&quot;]. The default value is an empty array. An empty string is equivalent to not passing this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;Runbook&quot;]</p>
     */
    @NameInMap("scenes")
    public String scenes;

    /**
     * <p>The schema version of the template. The default value is v2. v1 is rejected by the backend.</p>
     * 
     * <strong>example:</strong>
     * <p>v2</p>
     */
    @NameInMap("schemaVersion")
    public String schemaVersion;

    /**
     * <p>The enabling status of the template. Valid values:</p>
     * <ul>
     * <li>1: Enabled.</li>
     * <li>0: Disabled.
     * Default value: 1.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("status")
    public Integer status;

    /**
     * <p>Supported only for custom v2 templates. If omitted, user tags are not additionally replaced. An empty array clears user tags. A non-empty array replaces the entire set of user tags. If a key has different values in tags and labels, a parameter error is returned. A maximum of 20 tags are allowed. The key and value can be up to 64 characters in length. The key cannot be empty, duplicate, start with an underscore (_), or be acs:rm:rgId. Internal tags and resource group fields are not returned as user tags.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;key&quot;:&quot;env&quot;,&quot;value&quot;:&quot;prod&quot;}]</p>
     */
    @NameInMap("tags")
    public java.util.List<Tag> tags;

    /**
     * <p>The template name.</p>
     * 
     * <strong>example:</strong>
     * <p>prod-cpu-high-template</p>
     */
    @NameInMap("templateName")
    public String templateName;

    public static AlertRuleTemplateBody build(java.util.Map<String, ?> map) throws Exception {
        AlertRuleTemplateBody self = new AlertRuleTemplateBody();
        return TeaModel.build(map, self);
    }

    public AlertRuleTemplateBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public AlertRuleTemplateBody setLabels(String labels) {
        this.labels = labels;
        return this;
    }
    public String getLabels() {
        return this.labels;
    }

    public AlertRuleTemplateBody setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public AlertRuleTemplateBody setRuleConfigs(String ruleConfigs) {
        this.ruleConfigs = ruleConfigs;
        return this;
    }
    public String getRuleConfigs() {
        return this.ruleConfigs;
    }

    public AlertRuleTemplateBody setScenes(String scenes) {
        this.scenes = scenes;
        return this;
    }
    public String getScenes() {
        return this.scenes;
    }

    public AlertRuleTemplateBody setSchemaVersion(String schemaVersion) {
        this.schemaVersion = schemaVersion;
        return this;
    }
    public String getSchemaVersion() {
        return this.schemaVersion;
    }

    public AlertRuleTemplateBody setStatus(Integer status) {
        this.status = status;
        return this;
    }
    public Integer getStatus() {
        return this.status;
    }

    public AlertRuleTemplateBody setTags(java.util.List<Tag> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<Tag> getTags() {
        return this.tags;
    }

    public AlertRuleTemplateBody setTemplateName(String templateName) {
        this.templateName = templateName;
        return this;
    }
    public String getTemplateName() {
        return this.templateName;
    }

}

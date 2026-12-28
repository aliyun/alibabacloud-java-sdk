// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertRuleTemplateBody extends TeaModel {
    /**
     * <p>模板描述</p>
     * 
     * <strong>example:</strong>
     * <p>CPU 使用率持续高于 80% 的告警模板</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>业务级 key-value 标签，JSON 对象字符串，如 {&quot;env&quot;:&quot;prod&quot;}，缺省为空对象；空串等价于不传</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;env&quot;:&quot;prod&quot;}</p>
     */
    @NameInMap("labels")
    public String labels;

    /**
     * <p>仅自定义 v2 模板支持。创建时可指定资源组，须通过前置鉴权确认；省略时由前置检查确定。更新已有模板时仅允许省略或传入原资源组，迁移资源组请使用 ChangeResourceGroup。不能通过 labels 设置或修改资源组。</p>
     * 
     * <strong>example:</strong>
     * <p>rg-example</p>
     */
    @NameInMap("resourceGroupId")
    public String resourceGroupId;

    /**
     * <p>规则配置，v2 wire JSON 对象字符串，顶层必须包含 datasourceConfig</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;datasourceConfig&quot;:{&quot;type&quot;:&quot;PROMETHEUS&quot;,&quot;regionId&quot;:&quot;cn-hangzhou&quot;},&quot;queryConfig&quot;:{&quot;type&quot;:&quot;PROMQL_QUERY&quot;,&quot;expr&quot;:&quot;up == 0&quot;}}</p>
     */
    @NameInMap("ruleConfigs")
    public String ruleConfigs;

    /**
     * <p>场景标签，JSON 数组字符串，如 [&quot;Runbook&quot;]，缺省为空数组；空串等价于不传</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;Runbook&quot;]</p>
     */
    @NameInMap("scenes")
    public String scenes;

    /**
     * <p>模板 schema 版本，缺省为 v2；v1 已被后端拒绝</p>
     * 
     * <strong>example:</strong>
     * <p>v2</p>
     */
    @NameInMap("schemaVersion")
    public String schemaVersion;

    /**
     * <p>模板启用状态：1 启用，0 禁用；缺省为 1</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("status")
    public Integer status;

    /**
     * <p>仅自定义 v2 模板支持。省略时不额外替换用户标签；空数组清空用户标签；非空数组替换整个用户标签集合。与 labels 同键不同值时返回参数错误。最多 20 个标签，key/value 最长 64 个字符；key 不得为空、重复、以 _ 开头或为 acs:rm:rgId。内部标签与资源组字段不作为用户标签返回。</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;key&quot;:&quot;env&quot;,&quot;value&quot;:&quot;prod&quot;}]</p>
     */
    @NameInMap("tags")
    public java.util.List<Tag> tags;

    /**
     * <p>模板名称</p>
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

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class AuditRuleConfig extends TeaModel {
    /**
     * <p>整条规则的总开关。关闭时保留专属配置。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("enabled")
    public Boolean enabled;

    /**
     * <p>空间内唯一且稳定的业务标识。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>instruction_risk_detection</p>
     */
    @NameInMap("id")
    public String id;

    /**
     * <p>展示名称，长度为 1～80 个字符。内置规则名称由目录提供。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>指令风险检测</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>服务端维护的版本号，尚未保存的内置规则为 0。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("revision")
    public Long revision;

    /**
     * <p>规则的展示分组。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>InstructionSecurity</p>
     */
    @NameInMap("ruleGroup")
    public String ruleGroup;

    /**
     * <p>开放的 JSON 对象。成员名、嵌套结构和业务校验由对应规则模块定义，接口按原有层级传递。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;sources&quot;:[&quot;user_input&quot;,&quot;tool_result&quot;]}</p>
     */
    @NameInMap("ruleJson")
    public java.util.Map<String, ?> ruleJson;

    /**
     * <p>由服务端返回。builtIn 为内置规则，custom 为自定义规则。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>builtIn</p>
     */
    @NameInMap("ruleKind")
    public String ruleKind;

    public static AuditRuleConfig build(java.util.Map<String, ?> map) throws Exception {
        AuditRuleConfig self = new AuditRuleConfig();
        return TeaModel.build(map, self);
    }

    public AuditRuleConfig setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public AuditRuleConfig setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public AuditRuleConfig setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public AuditRuleConfig setRevision(Long revision) {
        this.revision = revision;
        return this;
    }
    public Long getRevision() {
        return this.revision;
    }

    public AuditRuleConfig setRuleGroup(String ruleGroup) {
        this.ruleGroup = ruleGroup;
        return this;
    }
    public String getRuleGroup() {
        return this.ruleGroup;
    }

    public AuditRuleConfig setRuleJson(java.util.Map<String, ?> ruleJson) {
        this.ruleJson = ruleJson;
        return this;
    }
    public java.util.Map<String, ?> getRuleJson() {
        return this.ruleJson;
    }

    public AuditRuleConfig setRuleKind(String ruleKind) {
        this.ruleKind = ruleKind;
        return this;
    }
    public String getRuleKind() {
        return this.ruleKind;
    }

}

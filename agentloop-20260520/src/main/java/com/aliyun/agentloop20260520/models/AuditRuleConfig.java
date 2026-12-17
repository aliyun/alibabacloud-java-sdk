// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class AuditRuleConfig extends TeaModel {
    /**
     * <p>Specifies whether the entire policy is enabled. When disabled, the specific configuration is retained.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("enabled")
    public Boolean enabled;

    /**
     * <p>The unique and stable business identifier within the workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>instruction_risk_detection</p>
     */
    @NameInMap("id")
    public String id;

    /**
     * <p>The display name, which must be 1 to 80 characters in length. The names of built-in policies are provided by the folder.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Command risk detection</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The version number maintained by the server. The value is 0 for unsaved built-in policies.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("revision")
    public Long revision;

    /**
     * <p>The display group of the policy.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>InstructionSecurity</p>
     */
    @NameInMap("ruleGroup")
    public String ruleGroup;

    /**
     * <p>The open JSON object. Member names, nested structures, and business validations are defined by the corresponding policy module, and the API transmits them based on the original hierarchy.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;sources&quot;:[&quot;user_input&quot;,&quot;tool_result&quot;]}</p>
     */
    @NameInMap("ruleJson")
    public java.util.Map<String, ?> ruleJson;

    /**
     * <p>The policy type returned by the server. Valid values: builtIn: built-in policy, custom: custom policy.</p>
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

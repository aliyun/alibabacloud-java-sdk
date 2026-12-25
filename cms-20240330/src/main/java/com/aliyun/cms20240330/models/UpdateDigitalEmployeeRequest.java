// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateDigitalEmployeeRequest extends TeaModel {
    @NameInMap("attributes")
    public java.util.Map<String, String> attributes;

    /**
     * <p>The default rule.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("defaultRule")
    public String defaultRule;

    /**
     * <p>The description.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The display name of the digital employee.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("displayName")
    public String displayName;

    /**
     * <p>The list of knowledge bases.</p>
     */
    @NameInMap("knowledges")
    public UpdateDigitalEmployeeRequestKnowledges knowledges;

    /**
     * <p>The ARN of the role.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::12345678912:role/testrole</p>
     */
    @NameInMap("roleArn")
    public String roleArn;

    /**
     * <p>数字员工沙箱网络 ACL 策略配置。</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;allowFqdns&quot;:[&quot;api.example.com&quot;],&quot;allowCidrs&quot;:[&quot;1.2.3.0/24&quot;,&quot;8.8.8.8&quot;],&quot;enableAcl&quot;:false}</p>
     */
    @NameInMap("sandboxNetworkPolicy")
    public UpdateDigitalEmployeeRequestSandboxNetworkPolicy sandboxNetworkPolicy;

    /**
     * <p>数字员工工具调用安全策略配置。</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;aliyun&quot;:{&quot;enable&quot;:true,&quot;denyPolicy&quot;:[&quot;ecs:RunCommand&quot;,&quot;ecs:Delete*&quot;],&quot;autoPassPolicy&quot;:[&quot;log:Get*&quot;,&quot;log:List*&quot;],&quot;statements&quot;:[{&quot;decision&quot;:&quot;user_ack&quot;,&quot;product&quot;:&quot;Sls&quot;,&quot;apiVersion&quot;:&quot;2020-12-30&quot;,&quot;actions&quot;:[&quot;log:GetProject&quot;,&quot;log:CreateDashboard&quot;]}]}}</p>
     */
    @NameInMap("toolPolicy")
    public UpdateDigitalEmployeeRequestToolPolicy toolPolicy;

    public static UpdateDigitalEmployeeRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateDigitalEmployeeRequest self = new UpdateDigitalEmployeeRequest();
        return TeaModel.build(map, self);
    }

    public UpdateDigitalEmployeeRequest setAttributes(java.util.Map<String, String> attributes) {
        this.attributes = attributes;
        return this;
    }
    public java.util.Map<String, String> getAttributes() {
        return this.attributes;
    }

    public UpdateDigitalEmployeeRequest setDefaultRule(String defaultRule) {
        this.defaultRule = defaultRule;
        return this;
    }
    public String getDefaultRule() {
        return this.defaultRule;
    }

    public UpdateDigitalEmployeeRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateDigitalEmployeeRequest setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public UpdateDigitalEmployeeRequest setKnowledges(UpdateDigitalEmployeeRequestKnowledges knowledges) {
        this.knowledges = knowledges;
        return this;
    }
    public UpdateDigitalEmployeeRequestKnowledges getKnowledges() {
        return this.knowledges;
    }

    public UpdateDigitalEmployeeRequest setRoleArn(String roleArn) {
        this.roleArn = roleArn;
        return this;
    }
    public String getRoleArn() {
        return this.roleArn;
    }

    public UpdateDigitalEmployeeRequest setSandboxNetworkPolicy(UpdateDigitalEmployeeRequestSandboxNetworkPolicy sandboxNetworkPolicy) {
        this.sandboxNetworkPolicy = sandboxNetworkPolicy;
        return this;
    }
    public UpdateDigitalEmployeeRequestSandboxNetworkPolicy getSandboxNetworkPolicy() {
        return this.sandboxNetworkPolicy;
    }

    public UpdateDigitalEmployeeRequest setToolPolicy(UpdateDigitalEmployeeRequestToolPolicy toolPolicy) {
        this.toolPolicy = toolPolicy;
        return this;
    }
    public UpdateDigitalEmployeeRequestToolPolicy getToolPolicy() {
        return this.toolPolicy;
    }

    public static class UpdateDigitalEmployeeRequestKnowledgesBailian extends TeaModel {
        /**
         * <p>The knowledge base attributes.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("attributes")
        public String attributes;

        /**
         * <p>The Model Studio index ID.</p>
         * 
         * <strong>example:</strong>
         * <p>index-xxxx</p>
         */
        @NameInMap("indexId")
        public String indexId;

        /**
         * <p>The region of the Model Studio knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        @NameInMap("region")
        public String region;

        /**
         * <p>The Model Studio workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>llm-xxxx</p>
         */
        @NameInMap("workspaceId")
        public String workspaceId;

        public static UpdateDigitalEmployeeRequestKnowledgesBailian build(java.util.Map<String, ?> map) throws Exception {
            UpdateDigitalEmployeeRequestKnowledgesBailian self = new UpdateDigitalEmployeeRequestKnowledgesBailian();
            return TeaModel.build(map, self);
        }

        public UpdateDigitalEmployeeRequestKnowledgesBailian setAttributes(String attributes) {
            this.attributes = attributes;
            return this;
        }
        public String getAttributes() {
            return this.attributes;
        }

        public UpdateDigitalEmployeeRequestKnowledgesBailian setIndexId(String indexId) {
            this.indexId = indexId;
            return this;
        }
        public String getIndexId() {
            return this.indexId;
        }

        public UpdateDigitalEmployeeRequestKnowledgesBailian setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public UpdateDigitalEmployeeRequestKnowledgesBailian setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

    public static class UpdateDigitalEmployeeRequestKnowledges extends TeaModel {
        /**
         * <p>The list of Model Studio knowledge bases.</p>
         */
        @NameInMap("bailian")
        public java.util.List<UpdateDigitalEmployeeRequestKnowledgesBailian> bailian;

        /**
         * <p>The list of SOP knowledge bases.</p>
         */
        @NameInMap("sop")
        public java.util.List<java.util.Map<String, ?>> sop;

        public static UpdateDigitalEmployeeRequestKnowledges build(java.util.Map<String, ?> map) throws Exception {
            UpdateDigitalEmployeeRequestKnowledges self = new UpdateDigitalEmployeeRequestKnowledges();
            return TeaModel.build(map, self);
        }

        public UpdateDigitalEmployeeRequestKnowledges setBailian(java.util.List<UpdateDigitalEmployeeRequestKnowledgesBailian> bailian) {
            this.bailian = bailian;
            return this;
        }
        public java.util.List<UpdateDigitalEmployeeRequestKnowledgesBailian> getBailian() {
            return this.bailian;
        }

        public UpdateDigitalEmployeeRequestKnowledges setSop(java.util.List<java.util.Map<String, ?>> sop) {
            this.sop = sop;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getSop() {
            return this.sop;
        }

    }

    public static class UpdateDigitalEmployeeRequestSandboxNetworkPolicy extends TeaModel {
        /**
         * <p>允许访问的 CIDR 或 IP 列表，最多 50 个。</p>
         */
        @NameInMap("allowCidrs")
        public java.util.List<String> allowCidrs;

        /**
         * <p>允许访问的 FQDN 列表，最多 50 个。</p>
         */
        @NameInMap("allowFqdns")
        public java.util.List<String> allowFqdns;

        /**
         * <p>是否启用沙箱网络 ACL。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enableAcl")
        public Boolean enableAcl;

        public static UpdateDigitalEmployeeRequestSandboxNetworkPolicy build(java.util.Map<String, ?> map) throws Exception {
            UpdateDigitalEmployeeRequestSandboxNetworkPolicy self = new UpdateDigitalEmployeeRequestSandboxNetworkPolicy();
            return TeaModel.build(map, self);
        }

        public UpdateDigitalEmployeeRequestSandboxNetworkPolicy setAllowCidrs(java.util.List<String> allowCidrs) {
            this.allowCidrs = allowCidrs;
            return this;
        }
        public java.util.List<String> getAllowCidrs() {
            return this.allowCidrs;
        }

        public UpdateDigitalEmployeeRequestSandboxNetworkPolicy setAllowFqdns(java.util.List<String> allowFqdns) {
            this.allowFqdns = allowFqdns;
            return this;
        }
        public java.util.List<String> getAllowFqdns() {
            return this.allowFqdns;
        }

        public UpdateDigitalEmployeeRequestSandboxNetworkPolicy setEnableAcl(Boolean enableAcl) {
            this.enableAcl = enableAcl;
            return this;
        }
        public Boolean getEnableAcl() {
            return this.enableAcl;
        }

    }

    public static class UpdateDigitalEmployeeRequestToolPolicyAliyunStatements extends TeaModel {
        /**
         * <p>Aliyun OpenAPI Action 列表，格式为 product:ApiName、product:Prefix* 或 product:*。</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;log:GetProject&quot;,&quot;log:CreateDashboard&quot;]</p>
         */
        @NameInMap("actions")
        public java.util.List<String> actions;

        /**
         * <p>本条语句对应的 Aliyun OpenAPI API 版本。</p>
         * 
         * <strong>example:</strong>
         * <p>2020-12-30</p>
         */
        @NameInMap("apiVersion")
        @Deprecated
        public String apiVersion;

        /**
         * <p>命中该 API 后的执行策略。</p>
         * 
         * <strong>example:</strong>
         * <p>user_ack</p>
         */
        @NameInMap("decision")
        public String decision;

        /**
         * <p>本条语句对应的 Aliyun OpenAPI 产品名。</p>
         * 
         * <strong>example:</strong>
         * <p>Sls</p>
         */
        @NameInMap("product")
        public String product;

        public static UpdateDigitalEmployeeRequestToolPolicyAliyunStatements build(java.util.Map<String, ?> map) throws Exception {
            UpdateDigitalEmployeeRequestToolPolicyAliyunStatements self = new UpdateDigitalEmployeeRequestToolPolicyAliyunStatements();
            return TeaModel.build(map, self);
        }

        public UpdateDigitalEmployeeRequestToolPolicyAliyunStatements setActions(java.util.List<String> actions) {
            this.actions = actions;
            return this;
        }
        public java.util.List<String> getActions() {
            return this.actions;
        }

        @Deprecated
        public UpdateDigitalEmployeeRequestToolPolicyAliyunStatements setApiVersion(String apiVersion) {
            this.apiVersion = apiVersion;
            return this;
        }
        public String getApiVersion() {
            return this.apiVersion;
        }

        public UpdateDigitalEmployeeRequestToolPolicyAliyunStatements setDecision(String decision) {
            this.decision = decision;
            return this;
        }
        public String getDecision() {
            return this.decision;
        }

        public UpdateDigitalEmployeeRequestToolPolicyAliyunStatements setProduct(String product) {
            this.product = product;
            return this;
        }
        public String getProduct() {
            return this.product;
        }

    }

    public static class UpdateDigitalEmployeeRequestToolPolicyAliyun extends TeaModel {
        /**
         * <p>自动放行策略。条目为 RAM Action 字符串，格式为 product:ApiName、product:Prefix* 或 product:<em>。命中则自动放行，不走人工确认。为空或不配置时内置只读（Get</em>、List*、Describe*）自动放行；未命中一律走人工确认（HIL）。</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;log:Get*&quot;,&quot;log:List*&quot;]</p>
         */
        @NameInMap("autoPassPolicy")
        public java.util.List<String> autoPassPolicy;

        /**
         * <p>显式拒绝策略，优先级最高。条目为 RAM Action 字符串，格式为 product:ApiName、product:Prefix* 或 product:*。为空或不配置时不主动拒绝任何操作。STAROps 命中直接拒绝；Pop 侧再做二次兜底。</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;ecs:RunCommand&quot;,&quot;ecs:Delete*&quot;]</p>
         */
        @NameInMap("denyPolicy")
        public java.util.List<String> denyPolicy;

        /**
         * <p>是否启用 Aliyun MCP 工具策略。缺省为启用，仅显式设置为 false 时关闭。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enable")
        public Boolean enable;

        /**
         * <p>已废弃，请改用 denyPolicy 与 autoPassPolicy。过渡期仍会回读。 原说明：Aliyun OpenAPI 工具策略语句列表。</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;decision&quot;:&quot;user_ack&quot;,&quot;product&quot;:&quot;Sls&quot;,&quot;apiVersion&quot;:&quot;2020-12-30&quot;,&quot;actions&quot;:[&quot;log:GetProject&quot;,&quot;log:CreateDashboard&quot;]}]</p>
         */
        @NameInMap("statements")
        @Deprecated
        public java.util.List<UpdateDigitalEmployeeRequestToolPolicyAliyunStatements> statements;

        public static UpdateDigitalEmployeeRequestToolPolicyAliyun build(java.util.Map<String, ?> map) throws Exception {
            UpdateDigitalEmployeeRequestToolPolicyAliyun self = new UpdateDigitalEmployeeRequestToolPolicyAliyun();
            return TeaModel.build(map, self);
        }

        public UpdateDigitalEmployeeRequestToolPolicyAliyun setAutoPassPolicy(java.util.List<String> autoPassPolicy) {
            this.autoPassPolicy = autoPassPolicy;
            return this;
        }
        public java.util.List<String> getAutoPassPolicy() {
            return this.autoPassPolicy;
        }

        public UpdateDigitalEmployeeRequestToolPolicyAliyun setDenyPolicy(java.util.List<String> denyPolicy) {
            this.denyPolicy = denyPolicy;
            return this;
        }
        public java.util.List<String> getDenyPolicy() {
            return this.denyPolicy;
        }

        public UpdateDigitalEmployeeRequestToolPolicyAliyun setEnable(Boolean enable) {
            this.enable = enable;
            return this;
        }
        public Boolean getEnable() {
            return this.enable;
        }

        @Deprecated
        public UpdateDigitalEmployeeRequestToolPolicyAliyun setStatements(java.util.List<UpdateDigitalEmployeeRequestToolPolicyAliyunStatements> statements) {
            this.statements = statements;
            return this;
        }
        public java.util.List<UpdateDigitalEmployeeRequestToolPolicyAliyunStatements> getStatements() {
            return this.statements;
        }

    }

    public static class UpdateDigitalEmployeeRequestToolPolicyGlobal extends TeaModel {
        /**
         * <p>自动放行规则列表。每项对应 SessionApprovalOptions 的一个选择：version 必填，fullCommand 与 commandPrefix 必须且只能选择一个；commandPrefix 仅包含一个选中的命令前缀。</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;version&quot;:&quot;v1.0.0&quot;,&quot;fullCommand&quot;:&quot;starops tool list&quot;},{&quot;version&quot;:&quot;v1.0.0&quot;,&quot;commandPrefix&quot;:[&quot;starops sls&quot;]}]</p>
         */
        @NameInMap("autoPassPolicy")
        public java.util.List<AutoPassPolicy> autoPassPolicy;

        public static UpdateDigitalEmployeeRequestToolPolicyGlobal build(java.util.Map<String, ?> map) throws Exception {
            UpdateDigitalEmployeeRequestToolPolicyGlobal self = new UpdateDigitalEmployeeRequestToolPolicyGlobal();
            return TeaModel.build(map, self);
        }

        public UpdateDigitalEmployeeRequestToolPolicyGlobal setAutoPassPolicy(java.util.List<AutoPassPolicy> autoPassPolicy) {
            this.autoPassPolicy = autoPassPolicy;
            return this;
        }
        public java.util.List<AutoPassPolicy> getAutoPassPolicy() {
            return this.autoPassPolicy;
        }

    }

    public static class UpdateDigitalEmployeeRequestToolPolicy extends TeaModel {
        /**
         * <p>Aliyun MCP 工具调用安全策略配置。</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;enable&quot;:true,&quot;denyPolicy&quot;:[&quot;ecs:RunCommand&quot;,&quot;ecs:Delete*&quot;],&quot;autoPassPolicy&quot;:[&quot;log:Get*&quot;,&quot;log:List*&quot;],&quot;statements&quot;:[{&quot;decision&quot;:&quot;user_ack&quot;,&quot;product&quot;:&quot;Sls&quot;,&quot;apiVersion&quot;:&quot;2020-12-30&quot;,&quot;actions&quot;:[&quot;log:GetProject&quot;,&quot;log:CreateDashboard&quot;]}]}</p>
         */
        @NameInMap("aliyun")
        public UpdateDigitalEmployeeRequestToolPolicyAliyun aliyun;

        /**
         * <p>数字员工全局工具自动放行策略配置。</p>
         */
        @NameInMap("global")
        public UpdateDigitalEmployeeRequestToolPolicyGlobal global;

        /**
         * <p>完整的 Hook 配置列表，按数组顺序加载和执行；每个 Hook 配置一个处理器和一个事件，仅启用且匹配 scope、event 和工具名称时执行。同名 Hook 独立执行。空数组表示不加载数字员工 Hook。</p>
         */
        @NameInMap("hooks")
        public java.util.List<Hook> hooks;

        public static UpdateDigitalEmployeeRequestToolPolicy build(java.util.Map<String, ?> map) throws Exception {
            UpdateDigitalEmployeeRequestToolPolicy self = new UpdateDigitalEmployeeRequestToolPolicy();
            return TeaModel.build(map, self);
        }

        public UpdateDigitalEmployeeRequestToolPolicy setAliyun(UpdateDigitalEmployeeRequestToolPolicyAliyun aliyun) {
            this.aliyun = aliyun;
            return this;
        }
        public UpdateDigitalEmployeeRequestToolPolicyAliyun getAliyun() {
            return this.aliyun;
        }

        public UpdateDigitalEmployeeRequestToolPolicy setGlobal(UpdateDigitalEmployeeRequestToolPolicyGlobal global) {
            this.global = global;
            return this;
        }
        public UpdateDigitalEmployeeRequestToolPolicyGlobal getGlobal() {
            return this.global;
        }

        public UpdateDigitalEmployeeRequestToolPolicy setHooks(java.util.List<Hook> hooks) {
            this.hooks = hooks;
            return this;
        }
        public java.util.List<Hook> getHooks() {
            return this.hooks;
        }

    }

}

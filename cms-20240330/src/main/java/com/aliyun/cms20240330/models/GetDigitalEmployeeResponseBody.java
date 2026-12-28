// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetDigitalEmployeeResponseBody extends TeaModel {
    /**
     * <p>The attributes.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;findingsEnabled&quot;:&quot;true&quot;}</p>
     */
    @NameInMap("attributes")
    public java.util.Map<String, String> attributes;

    /**
     * <p>The channel type of the digital employee.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("channel")
    public String channel;

    /**
     * <p>The creation time.</p>
     * <p>Use the UTC time format: yyyy-MM-ddTHH:mm:ssZ</p>
     * 
     * <strong>example:</strong>
     * <p>2025-03-11T08:21:58Z</p>
     */
    @NameInMap("createTime")
    public String createTime;

    /**
     * <p>The default rule.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("defaultRule")
    public String defaultRule;

    /**
     * <p>The description of the digital employee.</p>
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
     * <p>The type of the digital employee.</p>
     * 
     * <strong>example:</strong>
     * <p>custom</p>
     */
    @NameInMap("employeeType")
    public String employeeType;

    /**
     * <p>The list of knowledge bases.</p>
     */
    @NameInMap("knowledges")
    public GetDigitalEmployeeResponseBodyKnowledges knowledges;

    /**
     * <p>The name of the digital employee.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The region ID.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("regionId")
    public String regionId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0B9377D9-C56B-5C2E-A8A4-************</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-ae******ey</p>
     */
    @NameInMap("resourceGroupId")
    public String resourceGroupId;

    /**
     * <p>The ARN of the role.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::12345678912:role/testrole</p>
     */
    @NameInMap("roleArn")
    public String roleArn;

    /**
     * <p>The sandbox network ACL policy configuration for the digital employee.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;allowFqdns&quot;:[&quot;api.example.com&quot;],&quot;allowCidrs&quot;:[&quot;1.2.3.0/24&quot;,&quot;8.8.8.8&quot;],&quot;enableAcl&quot;:false}</p>
     */
    @NameInMap("sandboxNetworkPolicy")
    public GetDigitalEmployeeResponseBodySandboxNetworkPolicy sandboxNetworkPolicy;

    /**
     * <p>The status of the digital employee. Valid values:</p>
     * <ul>
     * <li>0: Normal.</li>
     * <li>1: Disabled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("status")
    public Integer status;

    /**
     * <p>The tags.</p>
     */
    @NameInMap("tags")
    public java.util.List<Tag> tags;

    /**
     * <p>The security policy configuration for tool invocation by the digital employee.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;aliyun&quot;:{&quot;enable&quot;:true,&quot;denyPolicy&quot;:[&quot;ecs:RunCommand&quot;,&quot;ecs:Delete*&quot;],&quot;autoPassPolicy&quot;:[&quot;log:Get*&quot;,&quot;log:List*&quot;],&quot;statements&quot;:[{&quot;decision&quot;:&quot;user_ack&quot;,&quot;product&quot;:&quot;Sls&quot;,&quot;apiVersion&quot;:&quot;2020-12-30&quot;,&quot;actions&quot;:[&quot;log:GetProject&quot;,&quot;log:CreateDashboard&quot;]}]}}</p>
     */
    @NameInMap("toolPolicy")
    public GetDigitalEmployeeResponseBodyToolPolicy toolPolicy;

    /**
     * <p>The update time.</p>
     * <p>Use the UTC time format: yyyy-MM-ddTHH:mm:ssZ</p>
     * 
     * <strong>example:</strong>
     * <p>2025-02-18T02:25:06Z</p>
     */
    @NameInMap("updateTime")
    public String updateTime;

    public static GetDigitalEmployeeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetDigitalEmployeeResponseBody self = new GetDigitalEmployeeResponseBody();
        return TeaModel.build(map, self);
    }

    public GetDigitalEmployeeResponseBody setAttributes(java.util.Map<String, String> attributes) {
        this.attributes = attributes;
        return this;
    }
    public java.util.Map<String, String> getAttributes() {
        return this.attributes;
    }

    public GetDigitalEmployeeResponseBody setChannel(String channel) {
        this.channel = channel;
        return this;
    }
    public String getChannel() {
        return this.channel;
    }

    public GetDigitalEmployeeResponseBody setCreateTime(String createTime) {
        this.createTime = createTime;
        return this;
    }
    public String getCreateTime() {
        return this.createTime;
    }

    public GetDigitalEmployeeResponseBody setDefaultRule(String defaultRule) {
        this.defaultRule = defaultRule;
        return this;
    }
    public String getDefaultRule() {
        return this.defaultRule;
    }

    public GetDigitalEmployeeResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public GetDigitalEmployeeResponseBody setDisplayName(String displayName) {
        this.displayName = displayName;
        return this;
    }
    public String getDisplayName() {
        return this.displayName;
    }

    public GetDigitalEmployeeResponseBody setEmployeeType(String employeeType) {
        this.employeeType = employeeType;
        return this;
    }
    public String getEmployeeType() {
        return this.employeeType;
    }

    public GetDigitalEmployeeResponseBody setKnowledges(GetDigitalEmployeeResponseBodyKnowledges knowledges) {
        this.knowledges = knowledges;
        return this;
    }
    public GetDigitalEmployeeResponseBodyKnowledges getKnowledges() {
        return this.knowledges;
    }

    public GetDigitalEmployeeResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public GetDigitalEmployeeResponseBody setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public GetDigitalEmployeeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetDigitalEmployeeResponseBody setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    public GetDigitalEmployeeResponseBody setRoleArn(String roleArn) {
        this.roleArn = roleArn;
        return this;
    }
    public String getRoleArn() {
        return this.roleArn;
    }

    public GetDigitalEmployeeResponseBody setSandboxNetworkPolicy(GetDigitalEmployeeResponseBodySandboxNetworkPolicy sandboxNetworkPolicy) {
        this.sandboxNetworkPolicy = sandboxNetworkPolicy;
        return this;
    }
    public GetDigitalEmployeeResponseBodySandboxNetworkPolicy getSandboxNetworkPolicy() {
        return this.sandboxNetworkPolicy;
    }

    public GetDigitalEmployeeResponseBody setStatus(Integer status) {
        this.status = status;
        return this;
    }
    public Integer getStatus() {
        return this.status;
    }

    public GetDigitalEmployeeResponseBody setTags(java.util.List<Tag> tags) {
        this.tags = tags;
        return this;
    }
    public java.util.List<Tag> getTags() {
        return this.tags;
    }

    public GetDigitalEmployeeResponseBody setToolPolicy(GetDigitalEmployeeResponseBodyToolPolicy toolPolicy) {
        this.toolPolicy = toolPolicy;
        return this;
    }
    public GetDigitalEmployeeResponseBodyToolPolicy getToolPolicy() {
        return this.toolPolicy;
    }

    public GetDigitalEmployeeResponseBody setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
        return this;
    }
    public String getUpdateTime() {
        return this.updateTime;
    }

    public static class GetDigitalEmployeeResponseBodyKnowledgesBailian extends TeaModel {
        /**
         * <p>The attributes of the knowledge base.</p>
         * 
         * <strong>example:</strong>
         * <p>test</p>
         */
        @NameInMap("attributes")
        public String attributes;

        /**
         * <p>The ID of the Model Studio index.</p>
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
         * <p>The ID of the Model Studio workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>llm-xxxxx</p>
         */
        @NameInMap("workspaceId")
        public String workspaceId;

        public static GetDigitalEmployeeResponseBodyKnowledgesBailian build(java.util.Map<String, ?> map) throws Exception {
            GetDigitalEmployeeResponseBodyKnowledgesBailian self = new GetDigitalEmployeeResponseBodyKnowledgesBailian();
            return TeaModel.build(map, self);
        }

        public GetDigitalEmployeeResponseBodyKnowledgesBailian setAttributes(String attributes) {
            this.attributes = attributes;
            return this;
        }
        public String getAttributes() {
            return this.attributes;
        }

        public GetDigitalEmployeeResponseBodyKnowledgesBailian setIndexId(String indexId) {
            this.indexId = indexId;
            return this;
        }
        public String getIndexId() {
            return this.indexId;
        }

        public GetDigitalEmployeeResponseBodyKnowledgesBailian setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public GetDigitalEmployeeResponseBodyKnowledgesBailian setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

    public static class GetDigitalEmployeeResponseBodyKnowledges extends TeaModel {
        /**
         * <p>The list of Model Studio knowledge bases.</p>
         */
        @NameInMap("bailian")
        public java.util.List<GetDigitalEmployeeResponseBodyKnowledgesBailian> bailian;

        /**
         * <p>The list of SOP knowledge bases.</p>
         */
        @NameInMap("sop")
        public java.util.List<java.util.Map<String, ?>> sop;

        public static GetDigitalEmployeeResponseBodyKnowledges build(java.util.Map<String, ?> map) throws Exception {
            GetDigitalEmployeeResponseBodyKnowledges self = new GetDigitalEmployeeResponseBodyKnowledges();
            return TeaModel.build(map, self);
        }

        public GetDigitalEmployeeResponseBodyKnowledges setBailian(java.util.List<GetDigitalEmployeeResponseBodyKnowledgesBailian> bailian) {
            this.bailian = bailian;
            return this;
        }
        public java.util.List<GetDigitalEmployeeResponseBodyKnowledgesBailian> getBailian() {
            return this.bailian;
        }

        public GetDigitalEmployeeResponseBodyKnowledges setSop(java.util.List<java.util.Map<String, ?>> sop) {
            this.sop = sop;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getSop() {
            return this.sop;
        }

    }

    public static class GetDigitalEmployeeResponseBodySandboxNetworkPolicy extends TeaModel {
        /**
         * <p>The list of CIDR blocks or IP addresses that are allowed to be accessed. A maximum of 50 entries are supported.</p>
         */
        @NameInMap("allowCidrs")
        public java.util.List<String> allowCidrs;

        /**
         * <p>The list of FQDNs that are allowed to be accessed. A maximum of 50 FQDNs are supported.</p>
         */
        @NameInMap("allowFqdns")
        public java.util.List<String> allowFqdns;

        /**
         * <p>Specifies whether to enable the sandbox network ACL.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enableAcl")
        public Boolean enableAcl;

        public static GetDigitalEmployeeResponseBodySandboxNetworkPolicy build(java.util.Map<String, ?> map) throws Exception {
            GetDigitalEmployeeResponseBodySandboxNetworkPolicy self = new GetDigitalEmployeeResponseBodySandboxNetworkPolicy();
            return TeaModel.build(map, self);
        }

        public GetDigitalEmployeeResponseBodySandboxNetworkPolicy setAllowCidrs(java.util.List<String> allowCidrs) {
            this.allowCidrs = allowCidrs;
            return this;
        }
        public java.util.List<String> getAllowCidrs() {
            return this.allowCidrs;
        }

        public GetDigitalEmployeeResponseBodySandboxNetworkPolicy setAllowFqdns(java.util.List<String> allowFqdns) {
            this.allowFqdns = allowFqdns;
            return this;
        }
        public java.util.List<String> getAllowFqdns() {
            return this.allowFqdns;
        }

        public GetDigitalEmployeeResponseBodySandboxNetworkPolicy setEnableAcl(Boolean enableAcl) {
            this.enableAcl = enableAcl;
            return this;
        }
        public Boolean getEnableAcl() {
            return this.enableAcl;
        }

    }

    public static class GetDigitalEmployeeResponseBodyToolPolicyAliyunStatements extends TeaModel {
        /**
         * <p>The list of Alibaba Cloud OpenAPI actions. The format is product:ApiName, product:Prefix*, or product:*.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;log:GetProject&quot;,&quot;log:CreateDashboard&quot;]</p>
         */
        @NameInMap("actions")
        public java.util.List<String> actions;

        /**
         * <p>The Alibaba Cloud OpenAPI version corresponding to this statement.</p>
         * 
         * <strong>example:</strong>
         * <p>2020-12-30</p>
         */
        @NameInMap("apiVersion")
        @Deprecated
        public String apiVersion;

        /**
         * <p>The execution policy after the API is matched.</p>
         * 
         * <strong>example:</strong>
         * <p>user_ack</p>
         */
        @NameInMap("decision")
        public String decision;

        /**
         * <p>The Alibaba Cloud OpenAPI product name corresponding to this statement.</p>
         * 
         * <strong>example:</strong>
         * <p>Sls</p>
         */
        @NameInMap("product")
        public String product;

        public static GetDigitalEmployeeResponseBodyToolPolicyAliyunStatements build(java.util.Map<String, ?> map) throws Exception {
            GetDigitalEmployeeResponseBodyToolPolicyAliyunStatements self = new GetDigitalEmployeeResponseBodyToolPolicyAliyunStatements();
            return TeaModel.build(map, self);
        }

        public GetDigitalEmployeeResponseBodyToolPolicyAliyunStatements setActions(java.util.List<String> actions) {
            this.actions = actions;
            return this;
        }
        public java.util.List<String> getActions() {
            return this.actions;
        }

        @Deprecated
        public GetDigitalEmployeeResponseBodyToolPolicyAliyunStatements setApiVersion(String apiVersion) {
            this.apiVersion = apiVersion;
            return this;
        }
        public String getApiVersion() {
            return this.apiVersion;
        }

        public GetDigitalEmployeeResponseBodyToolPolicyAliyunStatements setDecision(String decision) {
            this.decision = decision;
            return this;
        }
        public String getDecision() {
            return this.decision;
        }

        public GetDigitalEmployeeResponseBodyToolPolicyAliyunStatements setProduct(String product) {
            this.product = product;
            return this;
        }
        public String getProduct() {
            return this.product;
        }

    }

    public static class GetDigitalEmployeeResponseBodyToolPolicyAliyun extends TeaModel {
        /**
         * <p>The auto-pass policy. Each entry is a RAM action string in the format of product:ApiName, product:Prefix*, or product:<em>. If an operation is matched, it is automatically allowed without manual confirmation. If this field is empty or not configured, built-in read-only actions (Get</em>, List*, and Describe*) are automatically allowed. Unmatched operations require human-in-the-loop (HIL) confirmation.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;log:Get*&quot;,&quot;log:List*&quot;]</p>
         */
        @NameInMap("autoPassPolicy")
        public java.util.List<String> autoPassPolicy;

        /**
         * <p>The explicit deny policy, which has the highest priority. Each entry is a RAM action string in the format of product:ApiName, product:Prefix*, or product:*. If this field is empty or not configured, no operations are actively denied. If a STAROps operation is matched, it is directly denied. The POP side provides a secondary fallback.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;ecs:RunCommand&quot;,&quot;ecs:Delete*&quot;]</p>
         */
        @NameInMap("denyPolicy")
        public java.util.List<String> denyPolicy;

        /**
         * <p>Specifies whether to enable the Alibaba Cloud MCP tool policy. Default value: true. The policy is disabled only when explicitly set to false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enable")
        public Boolean enable;

        /**
         * <p><strong>[Deprecated]</strong> Use denyPolicy and autoPassPolicy instead. This field is still read during the transition period. Original description: The list of Alibaba Cloud OpenAPI tool policy statements.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;decision&quot;:&quot;user_ack&quot;,&quot;product&quot;:&quot;Sls&quot;,&quot;apiVersion&quot;:&quot;2020-12-30&quot;,&quot;actions&quot;:[&quot;log:GetProject&quot;,&quot;log:CreateDashboard&quot;]}]</p>
         */
        @NameInMap("statements")
        @Deprecated
        public java.util.List<GetDigitalEmployeeResponseBodyToolPolicyAliyunStatements> statements;

        public static GetDigitalEmployeeResponseBodyToolPolicyAliyun build(java.util.Map<String, ?> map) throws Exception {
            GetDigitalEmployeeResponseBodyToolPolicyAliyun self = new GetDigitalEmployeeResponseBodyToolPolicyAliyun();
            return TeaModel.build(map, self);
        }

        public GetDigitalEmployeeResponseBodyToolPolicyAliyun setAutoPassPolicy(java.util.List<String> autoPassPolicy) {
            this.autoPassPolicy = autoPassPolicy;
            return this;
        }
        public java.util.List<String> getAutoPassPolicy() {
            return this.autoPassPolicy;
        }

        public GetDigitalEmployeeResponseBodyToolPolicyAliyun setDenyPolicy(java.util.List<String> denyPolicy) {
            this.denyPolicy = denyPolicy;
            return this;
        }
        public java.util.List<String> getDenyPolicy() {
            return this.denyPolicy;
        }

        public GetDigitalEmployeeResponseBodyToolPolicyAliyun setEnable(Boolean enable) {
            this.enable = enable;
            return this;
        }
        public Boolean getEnable() {
            return this.enable;
        }

        @Deprecated
        public GetDigitalEmployeeResponseBodyToolPolicyAliyun setStatements(java.util.List<GetDigitalEmployeeResponseBodyToolPolicyAliyunStatements> statements) {
            this.statements = statements;
            return this;
        }
        public java.util.List<GetDigitalEmployeeResponseBodyToolPolicyAliyunStatements> getStatements() {
            return this.statements;
        }

    }

    public static class GetDigitalEmployeeResponseBodyToolPolicyGlobal extends TeaModel {
        /**
         * <p>The CLI operations that are automatically allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;version&quot;:&quot;v1.0.0&quot;,&quot;fullCommand&quot;:&quot;starops tool list&quot;},{&quot;version&quot;:&quot;v1.0.0&quot;,&quot;commandPrefix&quot;:[&quot;starops sls&quot;]}]</p>
         */
        @NameInMap("autoPassPolicy")
        public java.util.List<AutoPassPolicy> autoPassPolicy;

        public static GetDigitalEmployeeResponseBodyToolPolicyGlobal build(java.util.Map<String, ?> map) throws Exception {
            GetDigitalEmployeeResponseBodyToolPolicyGlobal self = new GetDigitalEmployeeResponseBodyToolPolicyGlobal();
            return TeaModel.build(map, self);
        }

        public GetDigitalEmployeeResponseBodyToolPolicyGlobal setAutoPassPolicy(java.util.List<AutoPassPolicy> autoPassPolicy) {
            this.autoPassPolicy = autoPassPolicy;
            return this;
        }
        public java.util.List<AutoPassPolicy> getAutoPassPolicy() {
            return this.autoPassPolicy;
        }

    }

    public static class GetDigitalEmployeeResponseBodyToolPolicy extends TeaModel {
        /**
         * <p>The security policy configuration for Alibaba Cloud MCP tool invocation.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;enable&quot;:true,&quot;denyPolicy&quot;:[&quot;ecs:RunCommand&quot;,&quot;ecs:Delete*&quot;],&quot;autoPassPolicy&quot;:[&quot;log:Get*&quot;,&quot;log:List*&quot;],&quot;statements&quot;:[{&quot;decision&quot;:&quot;user_ack&quot;,&quot;product&quot;:&quot;Sls&quot;,&quot;apiVersion&quot;:&quot;2020-12-30&quot;,&quot;actions&quot;:[&quot;log:GetProject&quot;,&quot;log:CreateDashboard&quot;]}]}</p>
         */
        @NameInMap("aliyun")
        public GetDigitalEmployeeResponseBodyToolPolicyAliyun aliyun;

        /**
         * <p>The global CLI auto-pass information.</p>
         */
        @NameInMap("global")
        public GetDigitalEmployeeResponseBodyToolPolicyGlobal global;

        /**
         * <p>The hook configuration.</p>
         */
        @NameInMap("hooks")
        public java.util.List<Hook> hooks;

        public static GetDigitalEmployeeResponseBodyToolPolicy build(java.util.Map<String, ?> map) throws Exception {
            GetDigitalEmployeeResponseBodyToolPolicy self = new GetDigitalEmployeeResponseBodyToolPolicy();
            return TeaModel.build(map, self);
        }

        public GetDigitalEmployeeResponseBodyToolPolicy setAliyun(GetDigitalEmployeeResponseBodyToolPolicyAliyun aliyun) {
            this.aliyun = aliyun;
            return this;
        }
        public GetDigitalEmployeeResponseBodyToolPolicyAliyun getAliyun() {
            return this.aliyun;
        }

        public GetDigitalEmployeeResponseBodyToolPolicy setGlobal(GetDigitalEmployeeResponseBodyToolPolicyGlobal global) {
            this.global = global;
            return this;
        }
        public GetDigitalEmployeeResponseBodyToolPolicyGlobal getGlobal() {
            return this.global;
        }

        public GetDigitalEmployeeResponseBodyToolPolicy setHooks(java.util.List<Hook> hooks) {
            this.hooks = hooks;
            return this;
        }
        public java.util.List<Hook> getHooks() {
            return this.hooks;
        }

    }

}

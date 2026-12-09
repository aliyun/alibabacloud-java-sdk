// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateExternalAgentRequest extends TeaModel {
    /**
     * <p>The request body.</p>
     */
    @NameInMap("body")
    public CreateExternalAgentRequestBody body;

    /**
     * <p>The reserved query parameter. Currently, the backend does not provide idempotency guarantees for deduplication or restoration of the original acceptance result based on this identifier.</p>
     * 
     * <strong>example:</strong>
     * <p>client-token-1</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static CreateExternalAgentRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateExternalAgentRequest self = new CreateExternalAgentRequest();
        return TeaModel.build(map, self);
    }

    public CreateExternalAgentRequest setBody(CreateExternalAgentRequestBody body) {
        this.body = body;
        return this;
    }
    public CreateExternalAgentRequestBody getBody() {
        return this.body;
    }

    public CreateExternalAgentRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public static class CreateExternalAgentRequestBodyEnvironmentCredentialReferences extends TeaModel {
        /**
         * <p>Required when a credential reference item is passed. Verified by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>cred-example</p>
         */
        @NameInMap("credentialId")
        public String credentialId;

        public static CreateExternalAgentRequestBodyEnvironmentCredentialReferences build(java.util.Map<String, ?> map) throws Exception {
            CreateExternalAgentRequestBodyEnvironmentCredentialReferences self = new CreateExternalAgentRequestBodyEnvironmentCredentialReferences();
            return TeaModel.build(map, self);
        }

        public CreateExternalAgentRequestBodyEnvironmentCredentialReferences setCredentialId(String credentialId) {
            this.credentialId = credentialId;
            return this;
        }
        public String getCredentialId() {
            return this.credentialId;
        }

    }

    public static class CreateExternalAgentRequestBodyEnvironment extends TeaModel {
        /**
         * <p>This list must be explicitly provided and cannot be null when the environment object is passed. The list is replaced as a whole. If environment is not passed during an update, the original binding is retained. If an empty list is passed or environment is null, the binding is cleared. Only the credential ID is passed, not the actual key.</p>
         */
        @NameInMap("credentialReferences")
        public java.util.List<CreateExternalAgentRequestBodyEnvironmentCredentialReferences> credentialReferences;

        public static CreateExternalAgentRequestBodyEnvironment build(java.util.Map<String, ?> map) throws Exception {
            CreateExternalAgentRequestBodyEnvironment self = new CreateExternalAgentRequestBodyEnvironment();
            return TeaModel.build(map, self);
        }

        public CreateExternalAgentRequestBodyEnvironment setCredentialReferences(java.util.List<CreateExternalAgentRequestBodyEnvironmentCredentialReferences> credentialReferences) {
            this.credentialReferences = credentialReferences;
            return this;
        }
        public java.util.List<CreateExternalAgentRequestBodyEnvironmentCredentialReferences> getCredentialReferences() {
            return this.credentialReferences;
        }

    }

    public static class CreateExternalAgentRequestBodyModelQuota extends TeaModel {
        /**
         * <p>Specifies whether to enable the token quota. If this parameter is not specified, the default value is true. If you set this parameter to false, the quota is disabled and existing quota rules are deleted.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The quota limit type. This parameter is required and verified by the backend when the quota is enabled. Fixed value: token.</p>
         * 
         * <strong>example:</strong>
         * <p>token</p>
         */
        @NameInMap("limitType")
        public String limitType;

        /**
         * <p>The quota statistical period. This parameter is required and verified by the backend when the quota is enabled. Valid values: day (daily) and month (monthly).</p>
         * 
         * <strong>example:</strong>
         * <p>day</p>
         */
        @NameInMap("periodType")
        public String periodType;

        /**
         * <p>The maximum number of tokens allowed to be consumed in a single period. This parameter is required and verified by the backend when the quota is enabled. The value must be greater than 0.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000</p>
         */
        @NameInMap("usageLimit")
        public Long usageLimit;

        public static CreateExternalAgentRequestBodyModelQuota build(java.util.Map<String, ?> map) throws Exception {
            CreateExternalAgentRequestBodyModelQuota self = new CreateExternalAgentRequestBodyModelQuota();
            return TeaModel.build(map, self);
        }

        public CreateExternalAgentRequestBodyModelQuota setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CreateExternalAgentRequestBodyModelQuota setLimitType(String limitType) {
            this.limitType = limitType;
            return this;
        }
        public String getLimitType() {
            return this.limitType;
        }

        public CreateExternalAgentRequestBodyModelQuota setPeriodType(String periodType) {
            this.periodType = periodType;
            return this;
        }
        public String getPeriodType() {
            return this.periodType;
        }

        public CreateExternalAgentRequestBodyModelQuota setUsageLimit(Long usageLimit) {
            this.usageLimit = usageLimit;
            return this;
        }
        public Long getUsageLimit() {
            return this.usageLimit;
        }

    }

    public static class CreateExternalAgentRequestBodyModel extends TeaModel {
        /**
         * <p>The model connection ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>mc-1</p>
         */
        @NameInMap("modelConnectionId")
        public String modelConnectionId;

        /**
         * <p>The upstream model name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen-max</p>
         */
        @NameInMap("modelName")
        public String modelName;

        /**
         * <p>The model token quota configuration. If this parameter is not passed, no quota is configured.</p>
         */
        @NameInMap("quota")
        public CreateExternalAgentRequestBodyModelQuota quota;

        public static CreateExternalAgentRequestBodyModel build(java.util.Map<String, ?> map) throws Exception {
            CreateExternalAgentRequestBodyModel self = new CreateExternalAgentRequestBodyModel();
            return TeaModel.build(map, self);
        }

        public CreateExternalAgentRequestBodyModel setModelConnectionId(String modelConnectionId) {
            this.modelConnectionId = modelConnectionId;
            return this;
        }
        public String getModelConnectionId() {
            return this.modelConnectionId;
        }

        public CreateExternalAgentRequestBodyModel setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public CreateExternalAgentRequestBodyModel setQuota(CreateExternalAgentRequestBodyModelQuota quota) {
            this.quota = quota;
            return this;
        }
        public CreateExternalAgentRequestBodyModelQuota getQuota() {
            return this.quota;
        }

    }

    public static class CreateExternalAgentRequestBodySkillsVersionSelector extends TeaModel {
        /**
         * <p>The version selector type. LABEL selects by tag. VERSION selects by specific version.</p>
         * 
         * <strong>example:</strong>
         * <p>LABEL</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The selector value. For LABEL, it is the tag name, such as latest. For VERSION, it is the specific version number.</p>
         * 
         * <strong>example:</strong>
         * <p>latest</p>
         */
        @NameInMap("value")
        public String value;

        public static CreateExternalAgentRequestBodySkillsVersionSelector build(java.util.Map<String, ?> map) throws Exception {
            CreateExternalAgentRequestBodySkillsVersionSelector self = new CreateExternalAgentRequestBodySkillsVersionSelector();
            return TeaModel.build(map, self);
        }

        public CreateExternalAgentRequestBodySkillsVersionSelector setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public CreateExternalAgentRequestBodySkillsVersionSelector setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateExternalAgentRequestBodySkills extends TeaModel {
        /**
         * <p>The skill name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>code-analysis</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The skill source type. REFERENCE references the AI registry. STATIC is statically provided with the deployment artifact.</p>
         * 
         * <strong>example:</strong>
         * <p>REFERENCE</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        /**
         * <p>The skill version field compatible with legacy requests. New requests use sourceType and versionSelector, and this parameter is not submitted in combination with sourceType.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("version")
        public String version;

        /**
         * <p>The skill reference version selector, which supports the LABEL tag and the specific VERSION. If omitted, LABEL/latest is used. STATIC sources do not provide a selector.</p>
         */
        @NameInMap("versionSelector")
        public CreateExternalAgentRequestBodySkillsVersionSelector versionSelector;

        public static CreateExternalAgentRequestBodySkills build(java.util.Map<String, ?> map) throws Exception {
            CreateExternalAgentRequestBodySkills self = new CreateExternalAgentRequestBodySkills();
            return TeaModel.build(map, self);
        }

        public CreateExternalAgentRequestBodySkills setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateExternalAgentRequestBodySkills setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public CreateExternalAgentRequestBodySkills setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

        public CreateExternalAgentRequestBodySkills setVersionSelector(CreateExternalAgentRequestBodySkillsVersionSelector versionSelector) {
            this.versionSelector = versionSelector;
            return this;
        }
        public CreateExternalAgentRequestBodySkillsVersionSelector getVersionSelector() {
            return this.versionSelector;
        }

    }

    public static class CreateExternalAgentRequestBodyTemplateAiRegistry extends TeaModel {
        /**
         * <p>The name of the template in the AI registry.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>code-review-template</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The version of the template in the AI registry.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("version")
        public String version;

        public static CreateExternalAgentRequestBodyTemplateAiRegistry build(java.util.Map<String, ?> map) throws Exception {
            CreateExternalAgentRequestBodyTemplateAiRegistry self = new CreateExternalAgentRequestBodyTemplateAiRegistry();
            return TeaModel.build(map, self);
        }

        public CreateExternalAgentRequestBodyTemplateAiRegistry setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateExternalAgentRequestBodyTemplateAiRegistry setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class CreateExternalAgentRequestBodyTemplate extends TeaModel {
        /**
         * <p>The AI registry template configuration.</p>
         */
        @NameInMap("aiRegistry")
        public CreateExternalAgentRequestBodyTemplateAiRegistry aiRegistry;

        public static CreateExternalAgentRequestBodyTemplate build(java.util.Map<String, ?> map) throws Exception {
            CreateExternalAgentRequestBodyTemplate self = new CreateExternalAgentRequestBodyTemplate();
            return TeaModel.build(map, self);
        }

        public CreateExternalAgentRequestBodyTemplate setAiRegistry(CreateExternalAgentRequestBodyTemplateAiRegistry aiRegistry) {
            this.aiRegistry = aiRegistry;
            return this;
        }
        public CreateExternalAgentRequestBodyTemplateAiRegistry getAiRegistry() {
            return this.aiRegistry;
        }

    }

    public static class CreateExternalAgentRequestBodyTools extends TeaModel {
        /**
         * <p>The tool name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>code-reviewer</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The tool type. Valid values: MCP (MCP tool).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>MCP</p>
         */
        @NameInMap("type")
        public String type;

        public static CreateExternalAgentRequestBodyTools build(java.util.Map<String, ?> map) throws Exception {
            CreateExternalAgentRequestBodyTools self = new CreateExternalAgentRequestBodyTools();
            return TeaModel.build(map, self);
        }

        public CreateExternalAgentRequestBodyTools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateExternalAgentRequestBodyTools setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateExternalAgentRequestBody extends TeaModel {
        /**
         * <p>The managed runtime. workbuddy and qwen-work-cn use the collection-only mode. claude-code, openclaw, qodercli, codex, pi, dsh, hermes, and opencode use standard management. Null or empty strings are not accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>codex</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("adoptRuntime")
        public String adoptRuntime;

        /**
         * <p>The legacy client compatibility field. If omitted, it is derived from adoptRuntime. The explicit value must match the derived result. Null or empty strings are not accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>CONNECTED</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("adoptionMode")
        public String adoptionMode;

        /**
         * <p>The description of the managed agent.</p>
         * 
         * <strong>example:</strong>
         * <p>A code review agent that runs in the user environment</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>Optional. Credentials can be bound to both PLATFORM and RUNTIME model sources. When passing this object, you must explicitly provide a non-null credentialReferences list. Common environment variables are not supported.</p>
         */
        @NameInMap("environment")
        public CreateExternalAgentRequestBodyEnvironment environment;

        /**
         * <p>The agent instruction, which is used to guide the behavior of the agent.</p>
         * 
         * <strong>example:</strong>
         * <p>You are a code review assistant</p>
         */
        @NameInMap("instruction")
        public String instruction;

        /**
         * <p>The model configuration. This parameter is available only when modelSource is set to PLATFORM.</p>
         */
        @NameInMap("model")
        public CreateExternalAgentRequestBodyModel model;

        /**
         * <p>The source of the model configuration. PLATFORM indicates that the platform parses and delivers the model configuration. RUNTIME indicates that the external runtime manages the model independently, and the model parameter cannot be passed at the same time. Valid values: PLATFORM (platform model) and RUNTIME (runtime model).</p>
         * 
         * <strong>example:</strong>
         * <p>PLATFORM</p>
         */
        @NameInMap("modelSource")
        public String modelSource;

        /**
         * <p>The name of the managed agent.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>my-external-agent</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The managed operating system, such as linux-macos or windows. It must be provided or omitted together with adoptRuntime. Null or empty strings are not accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>linux-macos</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("operatingSystem")
        public String operatingSystem;

        /**
         * <p>The list of skill configurations.</p>
         */
        @NameInMap("skills")
        public java.util.List<CreateExternalAgentRequestBodySkills> skills;

        /**
         * <p>The agent template configuration.</p>
         */
        @NameInMap("template")
        public CreateExternalAgentRequestBodyTemplate template;

        /**
         * <p>The list of tool configurations.</p>
         */
        @NameInMap("tools")
        public java.util.List<CreateExternalAgentRequestBodyTools> tools;

        public static CreateExternalAgentRequestBody build(java.util.Map<String, ?> map) throws Exception {
            CreateExternalAgentRequestBody self = new CreateExternalAgentRequestBody();
            return TeaModel.build(map, self);
        }

        public CreateExternalAgentRequestBody setAdoptRuntime(String adoptRuntime) {
            this.adoptRuntime = adoptRuntime;
            return this;
        }
        public String getAdoptRuntime() {
            return this.adoptRuntime;
        }

        public CreateExternalAgentRequestBody setAdoptionMode(String adoptionMode) {
            this.adoptionMode = adoptionMode;
            return this;
        }
        public String getAdoptionMode() {
            return this.adoptionMode;
        }

        public CreateExternalAgentRequestBody setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateExternalAgentRequestBody setEnvironment(CreateExternalAgentRequestBodyEnvironment environment) {
            this.environment = environment;
            return this;
        }
        public CreateExternalAgentRequestBodyEnvironment getEnvironment() {
            return this.environment;
        }

        public CreateExternalAgentRequestBody setInstruction(String instruction) {
            this.instruction = instruction;
            return this;
        }
        public String getInstruction() {
            return this.instruction;
        }

        public CreateExternalAgentRequestBody setModel(CreateExternalAgentRequestBodyModel model) {
            this.model = model;
            return this;
        }
        public CreateExternalAgentRequestBodyModel getModel() {
            return this.model;
        }

        public CreateExternalAgentRequestBody setModelSource(String modelSource) {
            this.modelSource = modelSource;
            return this;
        }
        public String getModelSource() {
            return this.modelSource;
        }

        public CreateExternalAgentRequestBody setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateExternalAgentRequestBody setOperatingSystem(String operatingSystem) {
            this.operatingSystem = operatingSystem;
            return this;
        }
        public String getOperatingSystem() {
            return this.operatingSystem;
        }

        public CreateExternalAgentRequestBody setSkills(java.util.List<CreateExternalAgentRequestBodySkills> skills) {
            this.skills = skills;
            return this;
        }
        public java.util.List<CreateExternalAgentRequestBodySkills> getSkills() {
            return this.skills;
        }

        public CreateExternalAgentRequestBody setTemplate(CreateExternalAgentRequestBodyTemplate template) {
            this.template = template;
            return this;
        }
        public CreateExternalAgentRequestBodyTemplate getTemplate() {
            return this.template;
        }

        public CreateExternalAgentRequestBody setTools(java.util.List<CreateExternalAgentRequestBodyTools> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<CreateExternalAgentRequestBodyTools> getTools() {
            return this.tools;
        }

    }

}

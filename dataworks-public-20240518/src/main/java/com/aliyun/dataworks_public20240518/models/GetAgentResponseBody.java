// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetAgentResponseBody extends TeaModel {
    /**
     * <p>The details of the agent.</p>
     */
    @NameInMap("Agent")
    public GetAgentResponseBodyAgent agent;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>824F80BA-1778-5D8A-BAFF-668A4D9C4CC7</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetAgentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAgentResponseBody self = new GetAgentResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAgentResponseBody setAgent(GetAgentResponseBodyAgent agent) {
        this.agent = agent;
        return this;
    }
    public GetAgentResponseBodyAgent getAgent() {
        return this.agent;
    }

    public GetAgentResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAgentResponseBodyAgentCallableAgents extends TeaModel {
        /**
         * <p>The sub-agent display name.</p>
         * 
         * <strong>example:</strong>
         * <p>Sub-assistant</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The sub-agent name.</p>
         * 
         * <strong>example:</strong>
         * <p>sub-agent</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The sub-agent source.</p>
         * 
         * <strong>example:</strong>
         * <p>custom</p>
         */
        @NameInMap("Source")
        public String source;

        /**
         * <p>The sub-agent version number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Version")
        public Integer version;

        public static GetAgentResponseBodyAgentCallableAgents build(java.util.Map<String, ?> map) throws Exception {
            GetAgentResponseBodyAgentCallableAgents self = new GetAgentResponseBodyAgentCallableAgents();
            return TeaModel.build(map, self);
        }

        public GetAgentResponseBodyAgentCallableAgents setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetAgentResponseBodyAgentCallableAgents setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetAgentResponseBodyAgentCallableAgents setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public GetAgentResponseBodyAgentCallableAgents setVersion(Integer version) {
            this.version = version;
            return this;
        }
        public Integer getVersion() {
            return this.version;
        }

    }

    public static class GetAgentResponseBodyAgentExpertSuites extends TeaModel {
        /**
         * <p>If the suite is deleted, the published snapshot is missing, or the caller does not have permission to view it, the suite summary is not returned, and only the ID and version number are retained.</p>
         * 
         * <strong>example:</strong>
         * <p>Data analytics expert capability set</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The display name of the bound version.</p>
         * 
         * <strong>example:</strong>
         * <p>Data analytics expert suite</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The suite name of the bound version.</p>
         * 
         * <strong>example:</strong>
         * <p>analysis-suite</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Returns the fixed official artifact version when explicitly querying a published version of the agent. Not returned when querying a draft or a custom suite.</p>
         * 
         * <strong>example:</strong>
         * <p>0.1.0.202610211408</p>
         */
        @NameInMap("PackageVersion")
        public String packageVersion;

        /**
         * <p>An optional suite summary field. Not returned by current new DataAgent applications. A missing value does not indicate version 0. This field cannot be used as the Version parameter for UpdateAgent and must be omitted during write-back. For the fixed version of an official artifact, read PackageVersion.</p>
         * 
         * <strong>example:</strong>
         * <p>1.2.0</p>
         */
        @NameInMap("SemanticVersion")
        public String semanticVersion;

        /**
         * <p>OFFICIAL indicates an official catalog resource. Omitted or DB indicates a personal or enterprise resource.</p>
         * 
         * <strong>example:</strong>
         * <p>OFFICIAL</p>
         */
        @NameInMap("Source")
        public String source;

        /**
         * <p>The expert suite ID.</p>
         * 
         * <strong>example:</strong>
         * <p>suite_example</p>
         */
        @NameInMap("SuiteId")
        public String suiteId;

        /**
         * <p>Returned only for personal or enterprise suites when a fixed integer version is explicitly specified. Not returned for official suites. An unreturned value does not mean 0. If the SDK initializes the default integer to 0, it must be omitted during write-back. For official items, only Source and SuiteId are written back. Do not pass Version, VersionSelector, SemanticVersion, or PackageVersion.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("Version")
        public Integer version;

        /**
         * <p>Returned only for personal or enterprise resources to indicate the saved version selection policy. This parameter is mutually exclusive with the fixed integer Version and does not represent the specific revision actually loaded in a session. Not returned for official resources.</p>
         * 
         * <strong>example:</strong>
         * <p>^1.2.3</p>
         */
        @NameInMap("VersionSelector")
        public String versionSelector;

        public static GetAgentResponseBodyAgentExpertSuites build(java.util.Map<String, ?> map) throws Exception {
            GetAgentResponseBodyAgentExpertSuites self = new GetAgentResponseBodyAgentExpertSuites();
            return TeaModel.build(map, self);
        }

        public GetAgentResponseBodyAgentExpertSuites setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetAgentResponseBodyAgentExpertSuites setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetAgentResponseBodyAgentExpertSuites setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetAgentResponseBodyAgentExpertSuites setPackageVersion(String packageVersion) {
            this.packageVersion = packageVersion;
            return this;
        }
        public String getPackageVersion() {
            return this.packageVersion;
        }

        public GetAgentResponseBodyAgentExpertSuites setSemanticVersion(String semanticVersion) {
            this.semanticVersion = semanticVersion;
            return this;
        }
        public String getSemanticVersion() {
            return this.semanticVersion;
        }

        public GetAgentResponseBodyAgentExpertSuites setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public GetAgentResponseBodyAgentExpertSuites setSuiteId(String suiteId) {
            this.suiteId = suiteId;
            return this;
        }
        public String getSuiteId() {
            return this.suiteId;
        }

        public GetAgentResponseBodyAgentExpertSuites setVersion(Integer version) {
            this.version = version;
            return this;
        }
        public Integer getVersion() {
            return this.version;
        }

        public GetAgentResponseBodyAgentExpertSuites setVersionSelector(String versionSelector) {
            this.versionSelector = versionSelector;
            return this;
        }
        public String getVersionSelector() {
            return this.versionSelector;
        }

    }

    public static class GetAgentResponseBodyAgentInitialConfigOptions extends TeaModel {
        /**
         * <p>The default execution mode.</p>
         * 
         * <strong>example:</strong>
         * <p>plan</p>
         */
        @NameInMap("Mode")
        public String mode;

        /**
         * <p>The default model identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen4-max</p>
         */
        @NameInMap("Model")
        public String model;

        /**
         * <p>The default reasoning effort.</p>
         * 
         * <strong>example:</strong>
         * <p>high</p>
         */
        @NameInMap("ReasoningEffort")
        public String reasoningEffort;

        public static GetAgentResponseBodyAgentInitialConfigOptions build(java.util.Map<String, ?> map) throws Exception {
            GetAgentResponseBodyAgentInitialConfigOptions self = new GetAgentResponseBodyAgentInitialConfigOptions();
            return TeaModel.build(map, self);
        }

        public GetAgentResponseBodyAgentInitialConfigOptions setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public GetAgentResponseBodyAgentInitialConfigOptions setModel(String model) {
            this.model = model;
            return this;
        }
        public String getModel() {
            return this.model;
        }

        public GetAgentResponseBodyAgentInitialConfigOptions setReasoningEffort(String reasoningEffort) {
            this.reasoningEffort = reasoningEffort;
            return this;
        }
        public String getReasoningEffort() {
            return this.reasoningEffort;
        }

    }

    public static class GetAgentResponseBodyAgentModel extends TeaModel {
        /**
         * <p>The additional configuration for the model.</p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("Config")
        public java.util.Map<String, ?> config;

        /**
         * <p>The maximum number of output tokens per request.</p>
         * 
         * <strong>example:</strong>
         * <p>8192</p>
         */
        @NameInMap("MaxTokens")
        public Integer maxTokens;

        /**
         * <p>The model name.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3-max</p>
         */
        @NameInMap("ModelName")
        public String modelName;

        /**
         * <p>Indicates whether streaming output is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Stream")
        public Boolean stream;

        /**
         * <p>The sampling temperature.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Temperature")
        public Double temperature;

        /**
         * <p>The top-P value for nucleus sampling.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TopP")
        public Double topP;

        public static GetAgentResponseBodyAgentModel build(java.util.Map<String, ?> map) throws Exception {
            GetAgentResponseBodyAgentModel self = new GetAgentResponseBodyAgentModel();
            return TeaModel.build(map, self);
        }

        public GetAgentResponseBodyAgentModel setConfig(java.util.Map<String, ?> config) {
            this.config = config;
            return this;
        }
        public java.util.Map<String, ?> getConfig() {
            return this.config;
        }

        public GetAgentResponseBodyAgentModel setMaxTokens(Integer maxTokens) {
            this.maxTokens = maxTokens;
            return this;
        }
        public Integer getMaxTokens() {
            return this.maxTokens;
        }

        public GetAgentResponseBodyAgentModel setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public GetAgentResponseBodyAgentModel setStream(Boolean stream) {
            this.stream = stream;
            return this;
        }
        public Boolean getStream() {
            return this.stream;
        }

        public GetAgentResponseBodyAgentModel setTemperature(Double temperature) {
            this.temperature = temperature;
            return this;
        }
        public Double getTemperature() {
            return this.temperature;
        }

        public GetAgentResponseBodyAgentModel setTopP(Double topP) {
            this.topP = topP;
            return this;
        }
        public Double getTopP() {
            return this.topP;
        }

    }

    public static class GetAgentResponseBodyAgentSkills extends TeaModel {
        /**
         * <p>The skill name.</p>
         * 
         * <strong>example:</strong>
         * <p>my-skill</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Returns the fixed official artifact version when querying a published snapshot by specifying AgentVersion. Not returned when querying a draft or a custom skill.</p>
         * 
         * <strong>example:</strong>
         * <p>0.6.0.202608201110</p>
         */
        @NameInMap("PackageVersion")
        public String packageVersion;

        /**
         * <p>The official skill ID.</p>
         * 
         * <strong>example:</strong>
         * <p>dataworks-semantic</p>
         */
        @NameInMap("SkillId")
        public String skillId;

        /**
         * <p>OFFICIAL indicates an official catalog resource. Omitted or DB indicates an existing personal or enterprise resource.</p>
         * 
         * <strong>example:</strong>
         * <p>OFFICIAL</p>
         */
        @NameInMap("Source")
        public String source;

        /**
         * <p>The skill version number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Version")
        public Integer version;

        /**
         * <p>Returned only for personal or enterprise resources to indicate the saved version selection policy. This parameter is mutually exclusive with the fixed integer Version and does not represent the specific revision actually loaded in a session. Not returned for official resources.</p>
         * 
         * <strong>example:</strong>
         * <p>^1.2.3</p>
         */
        @NameInMap("VersionSelector")
        public String versionSelector;

        public static GetAgentResponseBodyAgentSkills build(java.util.Map<String, ?> map) throws Exception {
            GetAgentResponseBodyAgentSkills self = new GetAgentResponseBodyAgentSkills();
            return TeaModel.build(map, self);
        }

        public GetAgentResponseBodyAgentSkills setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetAgentResponseBodyAgentSkills setPackageVersion(String packageVersion) {
            this.packageVersion = packageVersion;
            return this;
        }
        public String getPackageVersion() {
            return this.packageVersion;
        }

        public GetAgentResponseBodyAgentSkills setSkillId(String skillId) {
            this.skillId = skillId;
            return this;
        }
        public String getSkillId() {
            return this.skillId;
        }

        public GetAgentResponseBodyAgentSkills setSource(String source) {
            this.source = source;
            return this;
        }
        public String getSource() {
            return this.source;
        }

        public GetAgentResponseBodyAgentSkills setVersion(Integer version) {
            this.version = version;
            return this;
        }
        public Integer getVersion() {
            return this.version;
        }

        public GetAgentResponseBodyAgentSkills setVersionSelector(String versionSelector) {
            this.versionSelector = versionSelector;
            return this;
        }
        public String getVersionSelector() {
            return this.versionSelector;
        }

    }

    public static class GetAgentResponseBodyAgentTools extends TeaModel {
        /**
         * <p><strong>The built-in tool name. Valid only when Kind is <code>builtin</code>.</strong></p>
         * 
         * <strong>example:</strong>
         * <p>builtin_sql</p>
         */
        @NameInMap("BuiltinName")
        public String builtinName;

        /**
         * <p><strong>The tool type.</strong></p>
         * 
         * <strong>example:</strong>
         * <p>builtin</p>
         */
        @NameInMap("Kind")
        public String kind;

        /**
         * <p><strong>The selected MCP tool items. Valid only when Kind is <code>mcp</code>.</strong></p>
         */
        @NameInMap("McpItems")
        public java.util.List<String> mcpItems;

        /**
         * <p><strong>The name of the associated MCP server. Valid only when Kind is <code>mcp</code>.</strong></p>
         * 
         * <strong>example:</strong>
         * <p>server-name</p>
         */
        @NameInMap("McpServerName")
        public String mcpServerName;

        public static GetAgentResponseBodyAgentTools build(java.util.Map<String, ?> map) throws Exception {
            GetAgentResponseBodyAgentTools self = new GetAgentResponseBodyAgentTools();
            return TeaModel.build(map, self);
        }

        public GetAgentResponseBodyAgentTools setBuiltinName(String builtinName) {
            this.builtinName = builtinName;
            return this;
        }
        public String getBuiltinName() {
            return this.builtinName;
        }

        public GetAgentResponseBodyAgentTools setKind(String kind) {
            this.kind = kind;
            return this;
        }
        public String getKind() {
            return this.kind;
        }

        public GetAgentResponseBodyAgentTools setMcpItems(java.util.List<String> mcpItems) {
            this.mcpItems = mcpItems;
            return this;
        }
        public java.util.List<String> getMcpItems() {
            return this.mcpItems;
        }

        public GetAgentResponseBodyAgentTools setMcpServerName(String mcpServerName) {
            this.mcpServerName = mcpServerName;
            return this;
        }
        public String getMcpServerName() {
            return this.mcpServerName;
        }

    }

    public static class GetAgentResponseBodyAgentVisibilityScope extends TeaModel {
        /**
         * <p>The list of IDs of projects to which the agent is visible.</p>
         */
        @NameInMap("ProjectIds")
        public java.util.List<String> projectIds;

        /**
         * <p>The list of IDs of users to whom the agent is visible.</p>
         */
        @NameInMap("UserIds")
        public java.util.List<String> userIds;

        public static GetAgentResponseBodyAgentVisibilityScope build(java.util.Map<String, ?> map) throws Exception {
            GetAgentResponseBodyAgentVisibilityScope self = new GetAgentResponseBodyAgentVisibilityScope();
            return TeaModel.build(map, self);
        }

        public GetAgentResponseBodyAgentVisibilityScope setProjectIds(java.util.List<String> projectIds) {
            this.projectIds = projectIds;
            return this;
        }
        public java.util.List<String> getProjectIds() {
            return this.projectIds;
        }

        public GetAgentResponseBodyAgentVisibilityScope setUserIds(java.util.List<String> userIds) {
            this.userIds = userIds;
            return this;
        }
        public java.util.List<String> getUserIds() {
            return this.userIds;
        }

    }

    public static class GetAgentResponseBodyAgent extends TeaModel {
        /**
         * <p>The definition version read in this request. When updating the current definition, use this value as the ExpectedVersion parameter of UpdateAgent to prevent overwriting new versions submitted by other callers. The version read from a historical snapshot does not represent the current version.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("AgentVersion")
        public Integer agentVersion;

        /**
         * <p>The list of callable sub-agents.</p>
         */
        @NameInMap("CallableAgents")
        public java.util.List<GetAgentResponseBodyAgentCallableAgents> callableAgents;

        /**
         * <p>The ID of the creator.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("CreatorId")
        public String creatorId;

        /**
         * <p><strong>The description.</strong></p>
         * 
         * <strong>example:</strong>
         * <p>Data analytics assistant</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p><strong>The display name.</strong></p>
         * 
         * <strong>example:</strong>
         * <p>My assistant</p>
         */
        @NameInMap("DisplayName")
        public String displayName;

        /**
         * <p>The workspace environment variables configured for this version. This field may not be returned if no variables are configured. Both keys and values are strings. Variables are stored in plaintext. Do not store secrets or other sensitive information.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;reportMode&quot;:&quot;compact&quot;}</p>
         */
        @NameInMap("EnvVars")
        public java.util.Map<String, String> envVars;

        /**
         * <p>The expert suites associated with the agent definition, including fixed integer revision numbers or version selection policies. Official resources continue to use PackageVersion to indicate the artifact version.</p>
         */
        @NameInMap("ExpertSuites")
        public java.util.List<GetAgentResponseBodyAgentExpertSuites> expertSuites;

        /**
         * <p>The creation time (millisecond timestamp).</p>
         * 
         * <strong>example:</strong>
         * <p>1780555634000</p>
         */
        @NameInMap("GmtCreateTime")
        public Long gmtCreateTime;

        /**
         * <p>The last modified time (millisecond timestamp).</p>
         * 
         * <strong>example:</strong>
         * <p>1780555634000</p>
         */
        @NameInMap("GmtModifiedTime")
        public Long gmtModifiedTime;

        /**
         * <p>The normalized default values for the agent. Sessions and single-turn prompts can override these values by field.</p>
         */
        @NameInMap("InitialConfigOptions")
        public GetAgentResponseBodyAgentInitialConfigOptions initialConfigOptions;

        /**
         * <p><strong>The extended metadata.</strong></p>
         * 
         * <strong>example:</strong>
         * <p>{}</p>
         */
        @NameInMap("Metadata")
        public java.util.Map<String, ?> metadata;

        /**
         * <p><strong>The model configuration.</strong></p>
         */
        @NameInMap("Model")
        public GetAgentResponseBodyAgentModel model;

        /**
         * <p>The ID of the last modifier.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        @NameInMap("ModifierId")
        public String modifierId;

        /**
         * <p><strong>The agent name.</strong></p>
         * 
         * <strong>example:</strong>
         * <p>my-agent</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The environment dependencies required for runtime.</p>
         */
        @NameInMap("RequiredRuntime")
        public java.util.List<String> requiredRuntime;

        /**
         * <p>The list of skills.</p>
         */
        @NameInMap("Skills")
        public java.util.List<GetAgentResponseBodyAgentSkills> skills;

        /**
         * <p><strong>The system prompt.</strong></p>
         * 
         * <strong>example:</strong>
         * <p>You are a data analytics assistant.</p>
         */
        @NameInMap("SystemPrompt")
        public String systemPrompt;

        /**
         * <p><strong>The list of tools.</strong></p>
         */
        @NameInMap("Tools")
        public java.util.List<GetAgentResponseBodyAgentTools> tools;

        /**
         * <p><strong>The visibility level.</strong></p>
         * 
         * <strong>example:</strong>
         * <p>TENANT</p>
         */
        @NameInMap("Visibility")
        public String visibility;

        /**
         * <p>The visibility scope.</p>
         */
        @NameInMap("VisibilityScope")
        public GetAgentResponseBodyAgentVisibilityScope visibilityScope;

        public static GetAgentResponseBodyAgent build(java.util.Map<String, ?> map) throws Exception {
            GetAgentResponseBodyAgent self = new GetAgentResponseBodyAgent();
            return TeaModel.build(map, self);
        }

        public GetAgentResponseBodyAgent setAgentVersion(Integer agentVersion) {
            this.agentVersion = agentVersion;
            return this;
        }
        public Integer getAgentVersion() {
            return this.agentVersion;
        }

        public GetAgentResponseBodyAgent setCallableAgents(java.util.List<GetAgentResponseBodyAgentCallableAgents> callableAgents) {
            this.callableAgents = callableAgents;
            return this;
        }
        public java.util.List<GetAgentResponseBodyAgentCallableAgents> getCallableAgents() {
            return this.callableAgents;
        }

        public GetAgentResponseBodyAgent setCreatorId(String creatorId) {
            this.creatorId = creatorId;
            return this;
        }
        public String getCreatorId() {
            return this.creatorId;
        }

        public GetAgentResponseBodyAgent setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetAgentResponseBodyAgent setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetAgentResponseBodyAgent setEnvVars(java.util.Map<String, String> envVars) {
            this.envVars = envVars;
            return this;
        }
        public java.util.Map<String, String> getEnvVars() {
            return this.envVars;
        }

        public GetAgentResponseBodyAgent setExpertSuites(java.util.List<GetAgentResponseBodyAgentExpertSuites> expertSuites) {
            this.expertSuites = expertSuites;
            return this;
        }
        public java.util.List<GetAgentResponseBodyAgentExpertSuites> getExpertSuites() {
            return this.expertSuites;
        }

        public GetAgentResponseBodyAgent setGmtCreateTime(Long gmtCreateTime) {
            this.gmtCreateTime = gmtCreateTime;
            return this;
        }
        public Long getGmtCreateTime() {
            return this.gmtCreateTime;
        }

        public GetAgentResponseBodyAgent setGmtModifiedTime(Long gmtModifiedTime) {
            this.gmtModifiedTime = gmtModifiedTime;
            return this;
        }
        public Long getGmtModifiedTime() {
            return this.gmtModifiedTime;
        }

        public GetAgentResponseBodyAgent setInitialConfigOptions(GetAgentResponseBodyAgentInitialConfigOptions initialConfigOptions) {
            this.initialConfigOptions = initialConfigOptions;
            return this;
        }
        public GetAgentResponseBodyAgentInitialConfigOptions getInitialConfigOptions() {
            return this.initialConfigOptions;
        }

        public GetAgentResponseBodyAgent setMetadata(java.util.Map<String, ?> metadata) {
            this.metadata = metadata;
            return this;
        }
        public java.util.Map<String, ?> getMetadata() {
            return this.metadata;
        }

        public GetAgentResponseBodyAgent setModel(GetAgentResponseBodyAgentModel model) {
            this.model = model;
            return this;
        }
        public GetAgentResponseBodyAgentModel getModel() {
            return this.model;
        }

        public GetAgentResponseBodyAgent setModifierId(String modifierId) {
            this.modifierId = modifierId;
            return this;
        }
        public String getModifierId() {
            return this.modifierId;
        }

        public GetAgentResponseBodyAgent setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetAgentResponseBodyAgent setRequiredRuntime(java.util.List<String> requiredRuntime) {
            this.requiredRuntime = requiredRuntime;
            return this;
        }
        public java.util.List<String> getRequiredRuntime() {
            return this.requiredRuntime;
        }

        public GetAgentResponseBodyAgent setSkills(java.util.List<GetAgentResponseBodyAgentSkills> skills) {
            this.skills = skills;
            return this;
        }
        public java.util.List<GetAgentResponseBodyAgentSkills> getSkills() {
            return this.skills;
        }

        public GetAgentResponseBodyAgent setSystemPrompt(String systemPrompt) {
            this.systemPrompt = systemPrompt;
            return this;
        }
        public String getSystemPrompt() {
            return this.systemPrompt;
        }

        public GetAgentResponseBodyAgent setTools(java.util.List<GetAgentResponseBodyAgentTools> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<GetAgentResponseBodyAgentTools> getTools() {
            return this.tools;
        }

        public GetAgentResponseBodyAgent setVisibility(String visibility) {
            this.visibility = visibility;
            return this;
        }
        public String getVisibility() {
            return this.visibility;
        }

        public GetAgentResponseBodyAgent setVisibilityScope(GetAgentResponseBodyAgentVisibilityScope visibilityScope) {
            this.visibilityScope = visibilityScope;
            return this;
        }
        public GetAgentResponseBodyAgentVisibilityScope getVisibilityScope() {
            return this.visibilityScope;
        }

    }

}

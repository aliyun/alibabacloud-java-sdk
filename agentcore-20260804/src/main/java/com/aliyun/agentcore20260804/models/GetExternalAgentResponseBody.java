// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetExternalAgentResponseBody extends TeaModel {
    /**
     * <p>The business status code. The value is SUCCESS for a successful request.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The details of the managed agent.</p>
     */
    @NameInMap("data")
    public GetExternalAgentResponseBodyData data;

    /**
     * <p>The HTTP status code. The value is 200 for a successful request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The request processing result message.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1a2b3c4d-xxxx-xxxx-xxxx-xxxxxxxxxxxx</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static GetExternalAgentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetExternalAgentResponseBody self = new GetExternalAgentResponseBody();
        return TeaModel.build(map, self);
    }

    public GetExternalAgentResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetExternalAgentResponseBody setData(GetExternalAgentResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetExternalAgentResponseBodyData getData() {
        return this.data;
    }

    public GetExternalAgentResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetExternalAgentResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetExternalAgentResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetExternalAgentResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetExternalAgentResponseBodyDataConfiguredSkillsVersionSelector extends TeaModel {
        /**
         * <p>The type of the version selector.</p>
         * 
         * <strong>example:</strong>
         * <p>LABEL</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The value of the version selector. For LABEL, this is the tag name, such as latest. For VERSION, this is the specific version number.</p>
         * 
         * <strong>example:</strong>
         * <p>latest</p>
         */
        @NameInMap("value")
        public String value;

        public static GetExternalAgentResponseBodyDataConfiguredSkillsVersionSelector build(java.util.Map<String, ?> map) throws Exception {
            GetExternalAgentResponseBodyDataConfiguredSkillsVersionSelector self = new GetExternalAgentResponseBodyDataConfiguredSkillsVersionSelector();
            return TeaModel.build(map, self);
        }

        public GetExternalAgentResponseBodyDataConfiguredSkillsVersionSelector setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetExternalAgentResponseBodyDataConfiguredSkillsVersionSelector setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class GetExternalAgentResponseBodyDataConfiguredSkills extends TeaModel {
        /**
         * <p>The name of the skill in the Workspace AI Registry.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>web-search</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The skill source type. REFERENCE indicates referencing AI Registry assets. STATIC indicates static provision with the package. Valid values: REFERENCE and STATIC.</p>
         * 
         * <strong>example:</strong>
         * <p>REFERENCE</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        /**
         * <p>A legacy compatibility field. For new requests, use sourceType and versionSelector.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("version")
        public String version;

        /**
         * <p>The version selector referenced by the skill. Supports LABEL for tags and VERSION for specific versions. Defaults to LABEL/latest when omitted. Selectors are not provided for STATIC sources.</p>
         */
        @NameInMap("versionSelector")
        public GetExternalAgentResponseBodyDataConfiguredSkillsVersionSelector versionSelector;

        public static GetExternalAgentResponseBodyDataConfiguredSkills build(java.util.Map<String, ?> map) throws Exception {
            GetExternalAgentResponseBodyDataConfiguredSkills self = new GetExternalAgentResponseBodyDataConfiguredSkills();
            return TeaModel.build(map, self);
        }

        public GetExternalAgentResponseBodyDataConfiguredSkills setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetExternalAgentResponseBodyDataConfiguredSkills setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public GetExternalAgentResponseBodyDataConfiguredSkills setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

        public GetExternalAgentResponseBodyDataConfiguredSkills setVersionSelector(GetExternalAgentResponseBodyDataConfiguredSkillsVersionSelector versionSelector) {
            this.versionSelector = versionSelector;
            return this;
        }
        public GetExternalAgentResponseBodyDataConfiguredSkillsVersionSelector getVersionSelector() {
            return this.versionSelector;
        }

    }

    public static class GetExternalAgentResponseBodyDataEnvironmentCredentialReferences extends TeaModel {
        /**
         * <p>Required when a credential reference item is passed. Validated by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>cred-example</p>
         */
        @NameInMap("credentialId")
        public String credentialId;

        public static GetExternalAgentResponseBodyDataEnvironmentCredentialReferences build(java.util.Map<String, ?> map) throws Exception {
            GetExternalAgentResponseBodyDataEnvironmentCredentialReferences self = new GetExternalAgentResponseBodyDataEnvironmentCredentialReferences();
            return TeaModel.build(map, self);
        }

        public GetExternalAgentResponseBodyDataEnvironmentCredentialReferences setCredentialId(String credentialId) {
            this.credentialId = credentialId;
            return this;
        }
        public String getCredentialId() {
            return this.credentialId;
        }

    }

    public static class GetExternalAgentResponseBodyDataEnvironment extends TeaModel {
        /**
         * <p>This list must be explicitly provided when the environment object is passed and cannot be null. The entire list is replaced during updates. If the environment object is omitted during an update, the original bindings are retained. If an empty list is passed or the environment object is null, the bindings are cleared. Only the credential ID is passed, not the actual secret.</p>
         */
        @NameInMap("credentialReferences")
        public java.util.List<GetExternalAgentResponseBodyDataEnvironmentCredentialReferences> credentialReferences;

        public static GetExternalAgentResponseBodyDataEnvironment build(java.util.Map<String, ?> map) throws Exception {
            GetExternalAgentResponseBodyDataEnvironment self = new GetExternalAgentResponseBodyDataEnvironment();
            return TeaModel.build(map, self);
        }

        public GetExternalAgentResponseBodyDataEnvironment setCredentialReferences(java.util.List<GetExternalAgentResponseBodyDataEnvironmentCredentialReferences> credentialReferences) {
            this.credentialReferences = credentialReferences;
            return this;
        }
        public java.util.List<GetExternalAgentResponseBodyDataEnvironmentCredentialReferences> getCredentialReferences() {
            return this.credentialReferences;
        }

    }

    public static class GetExternalAgentResponseBodyDataExternalAgentStatus extends TeaModel {
        /**
         * <p>The heartbeat status. ONLINE indicates that the latest heartbeat is within the configured timeout threshold. STALE indicates that the heartbeat has timed out. UNKNOWN indicates that the heartbeat is missing or the format is invalid. Valid values: ONLINE, STALE, and UNKNOWN.</p>
         * 
         * <strong>example:</strong>
         * <p>ONLINE</p>
         */
        @NameInMap("heartbeatStatus")
        public String heartbeatStatus;

        /**
         * <p>The time when the managed agent was last active, in RFC 3339 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01T00:00:00Z</p>
         */
        @NameInMap("lastActiveAt")
        public String lastActiveAt;

        /**
         * <p>The time of the last heartbeat from the managed agent, in RFC 3339 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01T00:00:00Z</p>
         */
        @NameInMap("lastHeartbeat")
        public String lastHeartbeat;

        /**
         * <p>The local IP address reported by the managed agent.</p>
         * 
         * <strong>example:</strong>
         * <p>10.0.0.42</p>
         */
        @NameInMap("localIP")
        public String localIP;

        /**
         * <p>The runtime type reported by the managed agent.</p>
         * 
         * <strong>example:</strong>
         * <p>qwenpaw</p>
         */
        @NameInMap("runtime")
        public String runtime;

        public static GetExternalAgentResponseBodyDataExternalAgentStatus build(java.util.Map<String, ?> map) throws Exception {
            GetExternalAgentResponseBodyDataExternalAgentStatus self = new GetExternalAgentResponseBodyDataExternalAgentStatus();
            return TeaModel.build(map, self);
        }

        public GetExternalAgentResponseBodyDataExternalAgentStatus setHeartbeatStatus(String heartbeatStatus) {
            this.heartbeatStatus = heartbeatStatus;
            return this;
        }
        public String getHeartbeatStatus() {
            return this.heartbeatStatus;
        }

        public GetExternalAgentResponseBodyDataExternalAgentStatus setLastActiveAt(String lastActiveAt) {
            this.lastActiveAt = lastActiveAt;
            return this;
        }
        public String getLastActiveAt() {
            return this.lastActiveAt;
        }

        public GetExternalAgentResponseBodyDataExternalAgentStatus setLastHeartbeat(String lastHeartbeat) {
            this.lastHeartbeat = lastHeartbeat;
            return this;
        }
        public String getLastHeartbeat() {
            return this.lastHeartbeat;
        }

        public GetExternalAgentResponseBodyDataExternalAgentStatus setLocalIP(String localIP) {
            this.localIP = localIP;
            return this;
        }
        public String getLocalIP() {
            return this.localIP;
        }

        public GetExternalAgentResponseBodyDataExternalAgentStatus setRuntime(String runtime) {
            this.runtime = runtime;
            return this;
        }
        public String getRuntime() {
            return this.runtime;
        }

    }

    public static class GetExternalAgentResponseBodyDataModelQuota extends TeaModel {
        /**
         * <p>Indicates whether the quota is enabled. This field is not returned if no quota is configured.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The quota limit type. Currently, only token is supported.</p>
         * 
         * <strong>example:</strong>
         * <p>token</p>
         */
        @NameInMap("limitType")
        public String limitType;

        /**
         * <p>Indicates whether the quota is exceeded in the current cycle. This field is read-only and returned by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("overLimit")
        public Boolean overLimit;

        /**
         * <p>The quota statistical period. Valid values: day and month.</p>
         * 
         * <strong>example:</strong>
         * <p>day</p>
         */
        @NameInMap("periodType")
        public String periodType;

        /**
         * <p>The gateway quota rule status. This field is read-only and returned by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>ACTIVE</p>
         */
        @NameInMap("ruleStatus")
        public String ruleStatus;

        /**
         * <p>The maximum number of tokens allowed to be consumed in a single cycle.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000</p>
         */
        @NameInMap("usageLimit")
        public Long usageLimit;

        /**
         * <p>The number of tokens consumed in the current cycle. This field is read-only and returned by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("usedAmount")
        public Long usedAmount;

        public static GetExternalAgentResponseBodyDataModelQuota build(java.util.Map<String, ?> map) throws Exception {
            GetExternalAgentResponseBodyDataModelQuota self = new GetExternalAgentResponseBodyDataModelQuota();
            return TeaModel.build(map, self);
        }

        public GetExternalAgentResponseBodyDataModelQuota setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetExternalAgentResponseBodyDataModelQuota setLimitType(String limitType) {
            this.limitType = limitType;
            return this;
        }
        public String getLimitType() {
            return this.limitType;
        }

        public GetExternalAgentResponseBodyDataModelQuota setOverLimit(Boolean overLimit) {
            this.overLimit = overLimit;
            return this;
        }
        public Boolean getOverLimit() {
            return this.overLimit;
        }

        public GetExternalAgentResponseBodyDataModelQuota setPeriodType(String periodType) {
            this.periodType = periodType;
            return this;
        }
        public String getPeriodType() {
            return this.periodType;
        }

        public GetExternalAgentResponseBodyDataModelQuota setRuleStatus(String ruleStatus) {
            this.ruleStatus = ruleStatus;
            return this;
        }
        public String getRuleStatus() {
            return this.ruleStatus;
        }

        public GetExternalAgentResponseBodyDataModelQuota setUsageLimit(Long usageLimit) {
            this.usageLimit = usageLimit;
            return this;
        }
        public Long getUsageLimit() {
            return this.usageLimit;
        }

        public GetExternalAgentResponseBodyDataModelQuota setUsedAmount(Long usedAmount) {
            this.usedAmount = usedAmount;
            return this;
        }
        public Long getUsedAmount() {
            return this.usedAmount;
        }

    }

    public static class GetExternalAgentResponseBodyDataModel extends TeaModel {
        /**
         * <p>The model connection ID.</p>
         * 
         * <strong>example:</strong>
         * <p>mc-1</p>
         */
        @NameInMap("modelConnectionId")
        public String modelConnectionId;

        /**
         * <p>The upstream model name.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen-max</p>
         */
        @NameInMap("modelName")
        public String modelName;

        /**
         * <p>The model token quota configuration and the quota usage status in the current cycle. This field is empty if no quota is configured.</p>
         */
        @NameInMap("quota")
        public GetExternalAgentResponseBodyDataModelQuota quota;

        public static GetExternalAgentResponseBodyDataModel build(java.util.Map<String, ?> map) throws Exception {
            GetExternalAgentResponseBodyDataModel self = new GetExternalAgentResponseBodyDataModel();
            return TeaModel.build(map, self);
        }

        public GetExternalAgentResponseBodyDataModel setModelConnectionId(String modelConnectionId) {
            this.modelConnectionId = modelConnectionId;
            return this;
        }
        public String getModelConnectionId() {
            return this.modelConnectionId;
        }

        public GetExternalAgentResponseBodyDataModel setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public GetExternalAgentResponseBodyDataModel setQuota(GetExternalAgentResponseBodyDataModelQuota quota) {
            this.quota = quota;
            return this;
        }
        public GetExternalAgentResponseBodyDataModelQuota getQuota() {
            return this.quota;
        }

    }

    public static class GetExternalAgentResponseBodyDataSkillsVersionSelector extends TeaModel {
        /**
         * <p>The type of the version selector.</p>
         * 
         * <strong>example:</strong>
         * <p>LABEL</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The value of the version selector. For LABEL, this is the tag name, such as latest. For VERSION, this is the specific version number.</p>
         * 
         * <strong>example:</strong>
         * <p>latest</p>
         */
        @NameInMap("value")
        public String value;

        public static GetExternalAgentResponseBodyDataSkillsVersionSelector build(java.util.Map<String, ?> map) throws Exception {
            GetExternalAgentResponseBodyDataSkillsVersionSelector self = new GetExternalAgentResponseBodyDataSkillsVersionSelector();
            return TeaModel.build(map, self);
        }

        public GetExternalAgentResponseBodyDataSkillsVersionSelector setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetExternalAgentResponseBodyDataSkillsVersionSelector setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class GetExternalAgentResponseBodyDataSkills extends TeaModel {
        /**
         * <p>The effective version at runtime. This field is read-only.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("appliedVersion")
        public String appliedVersion;

        /**
         * <p>Indicates whether the skill originates from a fixed template. This field is read-only. Items from templates cannot be removed.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("fromTemplate")
        public Boolean fromTemplate;

        /**
         * <p>The skill name.</p>
         * 
         * <strong>example:</strong>
         * <p>code-analysis</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The current target version. This field is read-only.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("resolvedVersion")
        public String resolvedVersion;

        /**
         * <p>The skill source type. REFERENCE indicates referencing AI Registry assets. STATIC indicates static provision with the package. Valid values: REFERENCE and STATIC.</p>
         * 
         * <strong>example:</strong>
         * <p>REFERENCE</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        /**
         * <p>The current target version for compatibility with legacy clients. New clients use resolvedVersion and determine the effective runtime version based on appliedVersion.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("version")
        public String version;

        /**
         * <p>The version selector referenced by the skill. Supports LABEL for tags and VERSION for specific versions. Defaults to LABEL/latest when omitted. Selectors are not provided for STATIC sources.</p>
         */
        @NameInMap("versionSelector")
        public GetExternalAgentResponseBodyDataSkillsVersionSelector versionSelector;

        public static GetExternalAgentResponseBodyDataSkills build(java.util.Map<String, ?> map) throws Exception {
            GetExternalAgentResponseBodyDataSkills self = new GetExternalAgentResponseBodyDataSkills();
            return TeaModel.build(map, self);
        }

        public GetExternalAgentResponseBodyDataSkills setAppliedVersion(String appliedVersion) {
            this.appliedVersion = appliedVersion;
            return this;
        }
        public String getAppliedVersion() {
            return this.appliedVersion;
        }

        public GetExternalAgentResponseBodyDataSkills setFromTemplate(Boolean fromTemplate) {
            this.fromTemplate = fromTemplate;
            return this;
        }
        public Boolean getFromTemplate() {
            return this.fromTemplate;
        }

        public GetExternalAgentResponseBodyDataSkills setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetExternalAgentResponseBodyDataSkills setResolvedVersion(String resolvedVersion) {
            this.resolvedVersion = resolvedVersion;
            return this;
        }
        public String getResolvedVersion() {
            return this.resolvedVersion;
        }

        public GetExternalAgentResponseBodyDataSkills setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public GetExternalAgentResponseBodyDataSkills setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

        public GetExternalAgentResponseBodyDataSkills setVersionSelector(GetExternalAgentResponseBodyDataSkillsVersionSelector versionSelector) {
            this.versionSelector = versionSelector;
            return this;
        }
        public GetExternalAgentResponseBodyDataSkillsVersionSelector getVersionSelector() {
            return this.versionSelector;
        }

    }

    public static class GetExternalAgentResponseBodyDataTemplateAiRegistry extends TeaModel {
        /**
         * <p>The name of the template in the AI Registry.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>code-review-template</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The version of the template in the AI Registry.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("version")
        public String version;

        public static GetExternalAgentResponseBodyDataTemplateAiRegistry build(java.util.Map<String, ?> map) throws Exception {
            GetExternalAgentResponseBodyDataTemplateAiRegistry self = new GetExternalAgentResponseBodyDataTemplateAiRegistry();
            return TeaModel.build(map, self);
        }

        public GetExternalAgentResponseBodyDataTemplateAiRegistry setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetExternalAgentResponseBodyDataTemplateAiRegistry setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class GetExternalAgentResponseBodyDataTemplate extends TeaModel {
        /**
         * <p>The AI Registry template configuration.</p>
         */
        @NameInMap("aiRegistry")
        public GetExternalAgentResponseBodyDataTemplateAiRegistry aiRegistry;

        public static GetExternalAgentResponseBodyDataTemplate build(java.util.Map<String, ?> map) throws Exception {
            GetExternalAgentResponseBodyDataTemplate self = new GetExternalAgentResponseBodyDataTemplate();
            return TeaModel.build(map, self);
        }

        public GetExternalAgentResponseBodyDataTemplate setAiRegistry(GetExternalAgentResponseBodyDataTemplateAiRegistry aiRegistry) {
            this.aiRegistry = aiRegistry;
            return this;
        }
        public GetExternalAgentResponseBodyDataTemplateAiRegistry getAiRegistry() {
            return this.aiRegistry;
        }

    }

    public static class GetExternalAgentResponseBodyDataTools extends TeaModel {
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
         * <p>The tool type. Valid values: MCP.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>MCP</p>
         */
        @NameInMap("type")
        public String type;

        public static GetExternalAgentResponseBodyDataTools build(java.util.Map<String, ?> map) throws Exception {
            GetExternalAgentResponseBodyDataTools self = new GetExternalAgentResponseBodyDataTools();
            return TeaModel.build(map, self);
        }

        public GetExternalAgentResponseBodyDataTools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetExternalAgentResponseBodyDataTools setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetExternalAgentResponseBodyData extends TeaModel {
        /**
         * <p>The runtime selected during adoption. This field may be omitted in historical records.</p>
         * 
         * <strong>example:</strong>
         * <p>codex</p>
         */
        @NameInMap("adoptRuntime")
        public String adoptRuntime;

        /**
         * <p>The adoption mode, which is determined by the server. Valid values: CONNECTED and COLLECTION_ONLY.</p>
         * 
         * <strong>example:</strong>
         * <p>CONNECTED</p>
         */
        @NameInMap("adoptionMode")
        public String adoptionMode;

        /**
         * <p>The managed agent ID.</p>
         * 
         * <strong>example:</strong>
         * <p>agent-1</p>
         */
        @NameInMap("agentId")
        public String agentId;

        /**
         * <p>The explicitly configured skills.</p>
         */
        @NameInMap("configuredSkills")
        public java.util.List<GetExternalAgentResponseBodyDataConfiguredSkills> configuredSkills;

        /**
         * <p>The creation mode.</p>
         * 
         * <strong>example:</strong>
         * <p>CUSTOM</p>
         */
        @NameInMap("createMode")
        public String createMode;

        /**
         * <p>The creation time in RFC 3339 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01T00:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The deployment type.</p>
         * 
         * <strong>example:</strong>
         * <p>SELF_HOSTED</p>
         */
        @NameInMap("deployType")
        public String deployType;

        /**
         * <p>The description of the managed agent.</p>
         * 
         * <strong>example:</strong>
         * <p>Code review agent running in the user environment</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The credential binding configuration.</p>
         */
        @NameInMap("environment")
        public GetExternalAgentResponseBodyDataEnvironment environment;

        /**
         * <p>The runtime status information reported by the managed agent.</p>
         */
        @NameInMap("externalAgentStatus")
        public GetExternalAgentResponseBodyDataExternalAgentStatus externalAgentStatus;

        /**
         * <p>The agent instruction used to guide the behavior of the agent.</p>
         * 
         * <strong>example:</strong>
         * <p>You are a code review assistant</p>
         */
        @NameInMap("instruction")
        public String instruction;

        /**
         * <p>The latest specification version number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("latestSpecVersion")
        public Long latestSpecVersion;

        /**
         * <p>The processing status of the latest specification version. Valid values: pending, processing, waiting_retry, succeeded, failed, and superseded.</p>
         * 
         * <strong>example:</strong>
         * <p>pending</p>
         */
        @NameInMap("latestVersionStatus")
        public String latestVersionStatus;

        /**
         * <p>The model configuration. This parameter is available only when modelSource is set to PLATFORM.</p>
         */
        @NameInMap("model")
        public GetExternalAgentResponseBodyDataModel model;

        /**
         * <p>The source of the model configuration. PLATFORM indicates that the platform parses and delivers the model configuration. RUNTIME indicates that the external runtime manages the model independently, and the model parameter cannot be passed at the same time. Valid values: PLATFORM and RUNTIME.</p>
         * 
         * <strong>example:</strong>
         * <p>PLATFORM</p>
         */
        @NameInMap("modelSource")
        public String modelSource;

        /**
         * <p>The name of the managed agent.</p>
         * 
         * <strong>example:</strong>
         * <p>my-external-agent</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The managed operating system, such as linux-macos or windows. This field may be omitted in historical records.</p>
         * 
         * <strong>example:</strong>
         * <p>linux-macos</p>
         */
        @NameInMap("operatingSystem")
        public String operatingSystem;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The runtime type reported by the managed agent.</p>
         * 
         * <strong>example:</strong>
         * <p>qwenpaw</p>
         */
        @NameInMap("runtime")
        public String runtime;

        /**
         * <p>The list of skill configurations.</p>
         */
        @NameInMap("skills")
        public java.util.List<GetExternalAgentResponseBodyDataSkills> skills;

        /**
         * <p>The status of the managed agent. Valid values: Creating, Running, Failed, Updating, Deleting, and Deleted.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The agent template configuration.</p>
         */
        @NameInMap("template")
        public GetExternalAgentResponseBodyDataTemplate template;

        /**
         * <p>The list of tool configurations.</p>
         */
        @NameInMap("tools")
        public java.util.List<GetExternalAgentResponseBodyDataTools> tools;

        /**
         * <p>The update time in RFC 3339 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01T00:00:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-1</p>
         */
        @NameInMap("workspaceId")
        public String workspaceId;

        public static GetExternalAgentResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetExternalAgentResponseBodyData self = new GetExternalAgentResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetExternalAgentResponseBodyData setAdoptRuntime(String adoptRuntime) {
            this.adoptRuntime = adoptRuntime;
            return this;
        }
        public String getAdoptRuntime() {
            return this.adoptRuntime;
        }

        public GetExternalAgentResponseBodyData setAdoptionMode(String adoptionMode) {
            this.adoptionMode = adoptionMode;
            return this;
        }
        public String getAdoptionMode() {
            return this.adoptionMode;
        }

        public GetExternalAgentResponseBodyData setAgentId(String agentId) {
            this.agentId = agentId;
            return this;
        }
        public String getAgentId() {
            return this.agentId;
        }

        public GetExternalAgentResponseBodyData setConfiguredSkills(java.util.List<GetExternalAgentResponseBodyDataConfiguredSkills> configuredSkills) {
            this.configuredSkills = configuredSkills;
            return this;
        }
        public java.util.List<GetExternalAgentResponseBodyDataConfiguredSkills> getConfiguredSkills() {
            return this.configuredSkills;
        }

        public GetExternalAgentResponseBodyData setCreateMode(String createMode) {
            this.createMode = createMode;
            return this;
        }
        public String getCreateMode() {
            return this.createMode;
        }

        public GetExternalAgentResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetExternalAgentResponseBodyData setDeployType(String deployType) {
            this.deployType = deployType;
            return this;
        }
        public String getDeployType() {
            return this.deployType;
        }

        public GetExternalAgentResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetExternalAgentResponseBodyData setEnvironment(GetExternalAgentResponseBodyDataEnvironment environment) {
            this.environment = environment;
            return this;
        }
        public GetExternalAgentResponseBodyDataEnvironment getEnvironment() {
            return this.environment;
        }

        public GetExternalAgentResponseBodyData setExternalAgentStatus(GetExternalAgentResponseBodyDataExternalAgentStatus externalAgentStatus) {
            this.externalAgentStatus = externalAgentStatus;
            return this;
        }
        public GetExternalAgentResponseBodyDataExternalAgentStatus getExternalAgentStatus() {
            return this.externalAgentStatus;
        }

        public GetExternalAgentResponseBodyData setInstruction(String instruction) {
            this.instruction = instruction;
            return this;
        }
        public String getInstruction() {
            return this.instruction;
        }

        public GetExternalAgentResponseBodyData setLatestSpecVersion(Long latestSpecVersion) {
            this.latestSpecVersion = latestSpecVersion;
            return this;
        }
        public Long getLatestSpecVersion() {
            return this.latestSpecVersion;
        }

        public GetExternalAgentResponseBodyData setLatestVersionStatus(String latestVersionStatus) {
            this.latestVersionStatus = latestVersionStatus;
            return this;
        }
        public String getLatestVersionStatus() {
            return this.latestVersionStatus;
        }

        public GetExternalAgentResponseBodyData setModel(GetExternalAgentResponseBodyDataModel model) {
            this.model = model;
            return this;
        }
        public GetExternalAgentResponseBodyDataModel getModel() {
            return this.model;
        }

        public GetExternalAgentResponseBodyData setModelSource(String modelSource) {
            this.modelSource = modelSource;
            return this;
        }
        public String getModelSource() {
            return this.modelSource;
        }

        public GetExternalAgentResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetExternalAgentResponseBodyData setOperatingSystem(String operatingSystem) {
            this.operatingSystem = operatingSystem;
            return this;
        }
        public String getOperatingSystem() {
            return this.operatingSystem;
        }

        public GetExternalAgentResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetExternalAgentResponseBodyData setRuntime(String runtime) {
            this.runtime = runtime;
            return this;
        }
        public String getRuntime() {
            return this.runtime;
        }

        public GetExternalAgentResponseBodyData setSkills(java.util.List<GetExternalAgentResponseBodyDataSkills> skills) {
            this.skills = skills;
            return this;
        }
        public java.util.List<GetExternalAgentResponseBodyDataSkills> getSkills() {
            return this.skills;
        }

        public GetExternalAgentResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetExternalAgentResponseBodyData setTemplate(GetExternalAgentResponseBodyDataTemplate template) {
            this.template = template;
            return this;
        }
        public GetExternalAgentResponseBodyDataTemplate getTemplate() {
            return this.template;
        }

        public GetExternalAgentResponseBodyData setTools(java.util.List<GetExternalAgentResponseBodyDataTools> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<GetExternalAgentResponseBodyDataTools> getTools() {
            return this.tools;
        }

        public GetExternalAgentResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public GetExternalAgentResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}

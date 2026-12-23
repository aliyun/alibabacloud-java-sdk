// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateManagedAgentResponseBody extends TeaModel {
    /**
     * <p>The business status code. A value of SUCCESS indicates success.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The details of the managed Harness agent.</p>
     */
    @NameInMap("data")
    public UpdateManagedAgentResponseBodyData data;

    /**
     * <p>The HTTP status code. A value of 200 indicates success.</p>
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
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static UpdateManagedAgentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateManagedAgentResponseBody self = new UpdateManagedAgentResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateManagedAgentResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateManagedAgentResponseBody setData(UpdateManagedAgentResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateManagedAgentResponseBodyData getData() {
        return this.data;
    }

    public UpdateManagedAgentResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public UpdateManagedAgentResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateManagedAgentResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateManagedAgentResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UpdateManagedAgentResponseBodyDataAgenticFsMounts extends TeaModel {
        /**
         * <p>The absolute mount path in the container, such as /data/train. Mount targets cannot be duplicated or form parent-child overwrites, and must avoid platform reserved directories.</p>
         * 
         * <strong>example:</strong>
         * <p>/mnt/agenticfs/data</p>
         */
        @NameInMap("mountPath")
        public String mountPath;

        /**
         * <p>The existing non-empty relative directory under the AccessPoint. Each mount item is verified as required by the backend. Root directories, absolute paths, or parent directory segments are not allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>workspace/data</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>Specifies whether to mount as read-only. If omitted, the default value is false. This is not a RAM role read-only policy.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("readOnly")
        public Boolean readOnly;

        /**
         * <p>The AccessPoint domain name. Each mount item is verified as required by the backend. It does not contain a protocol, port, or path. Use the DomainName from the NAS ListAccessPoints response.</p>
         * 
         * <strong>example:</strong>
         * <p>ap-0123456789abcdef0.0123456789-vlm36.cn-hangzhou.nas.aliyuncs.com</p>
         */
        @NameInMap("server")
        public String server;

        public static UpdateManagedAgentResponseBodyDataAgenticFsMounts build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataAgenticFsMounts self = new UpdateManagedAgentResponseBodyDataAgenticFsMounts();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataAgenticFsMounts setMountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }
        public String getMountPath() {
            return this.mountPath;
        }

        public UpdateManagedAgentResponseBodyDataAgenticFsMounts setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public UpdateManagedAgentResponseBodyDataAgenticFsMounts setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }
        public Boolean getReadOnly() {
            return this.readOnly;
        }

        public UpdateManagedAgentResponseBodyDataAgenticFsMounts setServer(String server) {
            this.server = server;
            return this;
        }
        public String getServer() {
            return this.server;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataConfiguredSkillsVersionSelector extends TeaModel {
        /**
         * <p>The type of the version selector. LABEL indicates selection by tag. VERSION indicates selection by specific version.</p>
         * 
         * <strong>example:</strong>
         * <p>LABEL</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The value of the selector. For LABEL, it is the tag name, such as latest. For VERSION, it is the specific version number.</p>
         * 
         * <strong>example:</strong>
         * <p>latest</p>
         */
        @NameInMap("value")
        public String value;

        public static UpdateManagedAgentResponseBodyDataConfiguredSkillsVersionSelector build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataConfiguredSkillsVersionSelector self = new UpdateManagedAgentResponseBodyDataConfiguredSkillsVersionSelector();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataConfiguredSkillsVersionSelector setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public UpdateManagedAgentResponseBodyDataConfiguredSkillsVersionSelector setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataConfiguredSkills extends TeaModel {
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
         * <p>The source type of the skill.</p>
         * 
         * <strong>example:</strong>
         * <p>REFERENCE</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        /**
         * <p>The legacy-compatible field. New requests use sourceType and versionSelector.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("version")
        public String version;

        /**
         * <p>The version selector for the skill reference. Supports LABEL for tags and VERSION for specific versions. If omitted, LABEL/latest is used. Selectors are not provided for STATIC sources.</p>
         */
        @NameInMap("versionSelector")
        public UpdateManagedAgentResponseBodyDataConfiguredSkillsVersionSelector versionSelector;

        public static UpdateManagedAgentResponseBodyDataConfiguredSkills build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataConfiguredSkills self = new UpdateManagedAgentResponseBodyDataConfiguredSkills();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataConfiguredSkills setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateManagedAgentResponseBodyDataConfiguredSkills setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public UpdateManagedAgentResponseBodyDataConfiguredSkills setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

        public UpdateManagedAgentResponseBodyDataConfiguredSkills setVersionSelector(UpdateManagedAgentResponseBodyDataConfiguredSkillsVersionSelector versionSelector) {
            this.versionSelector = versionSelector;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataConfiguredSkillsVersionSelector getVersionSelector() {
            return this.versionSelector;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataContextConfigurationBindings extends TeaModel {
        /**
         * <p>The ID of the context resource in the current workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-example</p>
         */
        @NameInMap("resourceId")
        public String resourceId;

        /**
         * <p>Read-only string. The currently known types are KNOWLEDGE_BASE (knowledge base) and DATA_CONNECTOR (data connector). The response may include new types. The client should retain unknown values and should not fail to parse the entire response due to unknown types. New request types are subject to the actual support scope of the server.</p>
         * 
         * <strong>example:</strong>
         * <p>KNOWLEDGE_BASE</p>
         */
        @NameInMap("type")
        public String type;

        public static UpdateManagedAgentResponseBodyDataContextConfigurationBindings build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataContextConfigurationBindings self = new UpdateManagedAgentResponseBodyDataContextConfigurationBindings();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataContextConfigurationBindings setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public UpdateManagedAgentResponseBodyDataContextConfigurationBindings setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataContextConfiguration extends TeaModel {
        /**
         * <p>Read-only resource references. This field may be omitted when no selection is made. A disabled configuration can still retain a non-empty selection. You cannot determine whether it is enabled solely based on whether the array is empty.</p>
         */
        @NameInMap("bindings")
        public java.util.List<UpdateManagedAgentResponseBodyDataContextConfigurationBindings> bindings;

        /**
         * <p>Read-only. When the configuration object is returned, it indicates the enabled status of the configuration. A value of false indicates that it is disabled. A missing entire configuration object indicates that the response does not provide the configuration and cannot be treated as false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static UpdateManagedAgentResponseBodyDataContextConfiguration build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataContextConfiguration self = new UpdateManagedAgentResponseBodyDataContextConfiguration();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataContextConfiguration setBindings(java.util.List<UpdateManagedAgentResponseBodyDataContextConfigurationBindings> bindings) {
            this.bindings = bindings;
            return this;
        }
        public java.util.List<UpdateManagedAgentResponseBodyDataContextConfigurationBindings> getBindings() {
            return this.bindings;
        }

        public UpdateManagedAgentResponseBodyDataContextConfiguration setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataEffectiveContextConfigurationBindings extends TeaModel {
        /**
         * <p>The ID of the context resource in the current workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-example</p>
         */
        @NameInMap("resourceId")
        public String resourceId;

        /**
         * <p>Read-only string. The currently known types are KNOWLEDGE_BASE (knowledge base) and DATA_CONNECTOR (data connector). The response may include new types. The client should retain unknown values and should not fail to parse the entire response due to unknown types. New request types are subject to the actual support scope of the server.</p>
         * 
         * <strong>example:</strong>
         * <p>KNOWLEDGE_BASE</p>
         */
        @NameInMap("type")
        public String type;

        public static UpdateManagedAgentResponseBodyDataEffectiveContextConfigurationBindings build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataEffectiveContextConfigurationBindings self = new UpdateManagedAgentResponseBodyDataEffectiveContextConfigurationBindings();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataEffectiveContextConfigurationBindings setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public UpdateManagedAgentResponseBodyDataEffectiveContextConfigurationBindings setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataEffectiveContextConfiguration extends TeaModel {
        /**
         * <p>Read-only resource references. This field may be omitted when no selection is made. A disabled configuration can still retain a non-empty selection. You cannot determine whether it is enabled solely based on whether the array is empty.</p>
         */
        @NameInMap("bindings")
        public java.util.List<UpdateManagedAgentResponseBodyDataEffectiveContextConfigurationBindings> bindings;

        /**
         * <p>Read-only. When the configuration object is returned, it indicates the enabled status of the configuration. A value of false indicates that it is disabled. A missing entire configuration object indicates that the response does not provide the configuration and cannot be treated as false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static UpdateManagedAgentResponseBodyDataEffectiveContextConfiguration build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataEffectiveContextConfiguration self = new UpdateManagedAgentResponseBodyDataEffectiveContextConfiguration();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataEffectiveContextConfiguration setBindings(java.util.List<UpdateManagedAgentResponseBodyDataEffectiveContextConfigurationBindings> bindings) {
            this.bindings = bindings;
            return this;
        }
        public java.util.List<UpdateManagedAgentResponseBodyDataEffectiveContextConfigurationBindings> getBindings() {
            return this.bindings;
        }

        public UpdateManagedAgentResponseBodyDataEffectiveContextConfiguration setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataEnvironmentCredentialReferences extends TeaModel {
        /**
         * <p>The credential ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cred-1</p>
         */
        @NameInMap("credentialId")
        public String credentialId;

        public static UpdateManagedAgentResponseBodyDataEnvironmentCredentialReferences build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataEnvironmentCredentialReferences self = new UpdateManagedAgentResponseBodyDataEnvironmentCredentialReferences();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataEnvironmentCredentialReferences setCredentialId(String credentialId) {
            this.credentialId = credentialId;
            return this;
        }
        public String getCredentialId() {
            return this.credentialId;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataEnvironmentVariables extends TeaModel {
        /**
         * <p>The name of the environment variable.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>API_KEY</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The value of the environment variable.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sk-xxxx</p>
         */
        @NameInMap("value")
        public String value;

        public static UpdateManagedAgentResponseBodyDataEnvironmentVariables build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataEnvironmentVariables self = new UpdateManagedAgentResponseBodyDataEnvironmentVariables();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataEnvironmentVariables setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateManagedAgentResponseBodyDataEnvironmentVariables setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataEnvironment extends TeaModel {
        /**
         * <p>The list of credential references.</p>
         */
        @NameInMap("credentialReferences")
        public java.util.List<UpdateManagedAgentResponseBodyDataEnvironmentCredentialReferences> credentialReferences;

        /**
         * <p>The list of environment variables.</p>
         */
        @NameInMap("variables")
        public java.util.List<UpdateManagedAgentResponseBodyDataEnvironmentVariables> variables;

        public static UpdateManagedAgentResponseBodyDataEnvironment build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataEnvironment self = new UpdateManagedAgentResponseBodyDataEnvironment();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataEnvironment setCredentialReferences(java.util.List<UpdateManagedAgentResponseBodyDataEnvironmentCredentialReferences> credentialReferences) {
            this.credentialReferences = credentialReferences;
            return this;
        }
        public java.util.List<UpdateManagedAgentResponseBodyDataEnvironmentCredentialReferences> getCredentialReferences() {
            return this.credentialReferences;
        }

        public UpdateManagedAgentResponseBodyDataEnvironment setVariables(java.util.List<UpdateManagedAgentResponseBodyDataEnvironmentVariables> variables) {
            this.variables = variables;
            return this;
        }
        public java.util.List<UpdateManagedAgentResponseBodyDataEnvironmentVariables> getVariables() {
            return this.variables;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataHarnessConfiguration extends TeaModel {
        /**
         * <p>The ID of the connector account key record bound to qodercli, not the original service account key.</p>
         * 
         * <strong>example:</strong>
         * <p>key-xxxx</p>
         */
        @NameInMap("connectorServiceAccountKey")
        public String connectorServiceAccountKey;

        /**
         * <p>The name of the connector account bound to qodercli.</p>
         * 
         * <strong>example:</strong>
         * <p>my-connector-key</p>
         */
        @NameInMap("connectorServiceAccountName")
        public String connectorServiceAccountName;

        public static UpdateManagedAgentResponseBodyDataHarnessConfiguration build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataHarnessConfiguration self = new UpdateManagedAgentResponseBodyDataHarnessConfiguration();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataHarnessConfiguration setConnectorServiceAccountKey(String connectorServiceAccountKey) {
            this.connectorServiceAccountKey = connectorServiceAccountKey;
            return this;
        }
        public String getConnectorServiceAccountKey() {
            return this.connectorServiceAccountKey;
        }

        public UpdateManagedAgentResponseBodyDataHarnessConfiguration setConnectorServiceAccountName(String connectorServiceAccountName) {
            this.connectorServiceAccountName = connectorServiceAccountName;
            return this;
        }
        public String getConnectorServiceAccountName() {
            return this.connectorServiceAccountName;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataHarness extends TeaModel {
        /**
         * <p>The runtime framework configuration.</p>
         */
        @NameInMap("configuration")
        public UpdateManagedAgentResponseBodyDataHarnessConfiguration configuration;

        /**
         * <p>Returned only for queries. The server calculates statistics based on the complete instance distribution, which is not affected by the pagination and filtering of the instance list. It is empty when the image tag is missing, pagination is incomplete, or it cannot be confirmed, which is not equivalent to 0.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("outdatedInstanceCount")
        public Long outdatedInstanceCount;

        /**
         * <p>The type of the runtime framework.</p>
         * 
         * <strong>example:</strong>
         * <p>qodercli</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>Returned only for queries. Currently returns the tag of the pool target image. It is empty when it cannot be parsed and cannot be replaced by the agent configuration version.</p>
         * 
         * <strong>example:</strong>
         * <p>202611031754</p>
         */
        @NameInMap("version")
        public String version;

        public static UpdateManagedAgentResponseBodyDataHarness build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataHarness self = new UpdateManagedAgentResponseBodyDataHarness();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataHarness setConfiguration(UpdateManagedAgentResponseBodyDataHarnessConfiguration configuration) {
            this.configuration = configuration;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataHarnessConfiguration getConfiguration() {
            return this.configuration;
        }

        public UpdateManagedAgentResponseBodyDataHarness setOutdatedInstanceCount(Long outdatedInstanceCount) {
            this.outdatedInstanceCount = outdatedInstanceCount;
            return this;
        }
        public Long getOutdatedInstanceCount() {
            return this.outdatedInstanceCount;
        }

        public UpdateManagedAgentResponseBodyDataHarness setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public UpdateManagedAgentResponseBodyDataHarness setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataHitlAskUser extends TeaModel {
        /**
         * <p>Specifies whether to allow the agent to confirm details or collect required information through forms when executing tasks. A value of true indicates that the feature is enabled. A value of false indicates that the feature is explicitly disabled. Omitting the field or setting it to null indicates that the value is unspecified and cannot be automatically converted to false.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static UpdateManagedAgentResponseBodyDataHitlAskUser build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataHitlAskUser self = new UpdateManagedAgentResponseBodyDataHitlAskUser();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataHitlAskUser setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataHitl extends TeaModel {
        /**
         * <p>The optional Agent questioning configuration. Empty objects or null are allowed. The default value of enabled is not automatically filled.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("askUser")
        public UpdateManagedAgentResponseBodyDataHitlAskUser askUser;

        public static UpdateManagedAgentResponseBodyDataHitl build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataHitl self = new UpdateManagedAgentResponseBodyDataHitl();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataHitl setAskUser(UpdateManagedAgentResponseBodyDataHitlAskUser askUser) {
            this.askUser = askUser;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataHitlAskUser getAskUser() {
            return this.askUser;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataMemoryScopeMapping extends TeaModel {
        /**
         * <p>可选的单值 JSONPath（以 $ 开头，≤ 256 字节），用于从请求体提取记忆隔离的 agentId；未配置或未命中时省略。</p>
         * 
         * <strong>example:</strong>
         * <p>$.forwardedProps.customer.agentId</p>
         */
        @NameInMap("agentId")
        public String agentId;

        /**
         * <p>预留字段，当前运行时不消费（sessionId 由系统自动管理）。可选的单值 JSONPath（以 $ 开头，≤ 256 字节）；控制面校验格式并保留存储与返回，不投影到运行时配置。</p>
         * 
         * <strong>example:</strong>
         * <p>$.threadId</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        /**
         * <p>可选的单值 JSONPath（以 $ 开头，≤ 256 字节），用于从请求体提取记忆隔离的 teamId；未配置或未命中时省略。</p>
         * 
         * <strong>example:</strong>
         * <p>$.forwardedProps.customer.teamId</p>
         */
        @NameInMap("teamId")
        public String teamId;

        /**
         * <p>可选的单值 JSONPath（以 $ 开头，≤ 256 字节），用于从请求体提取记忆隔离的 userId；未配置或未命中时省略。</p>
         * 
         * <strong>example:</strong>
         * <p>$.forwardedProps.customer.uid</p>
         */
        @NameInMap("userId")
        public String userId;

        public static UpdateManagedAgentResponseBodyDataMemoryScopeMapping build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataMemoryScopeMapping self = new UpdateManagedAgentResponseBodyDataMemoryScopeMapping();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataMemoryScopeMapping setAgentId(String agentId) {
            this.agentId = agentId;
            return this;
        }
        public String getAgentId() {
            return this.agentId;
        }

        public UpdateManagedAgentResponseBodyDataMemoryScopeMapping setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public UpdateManagedAgentResponseBodyDataMemoryScopeMapping setTeamId(String teamId) {
            this.teamId = teamId;
            return this;
        }
        public String getTeamId() {
            return this.teamId;
        }

        public UpdateManagedAgentResponseBodyDataMemoryScopeMapping setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataMemoryScope extends TeaModel {
        /**
         * <p>仅在 mode 为 custom_mapping 时有效（其他模式包括 custom 禁止传入）。通过单值 JSONPath 从请求体提取 agentId、userId、teamId（sessionId 为预留字段，当前运行时不消费，由系统自动管理）；省略、传 null 或 {} 时按 none 默认模式处理。</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("mapping")
        public UpdateManagedAgentResponseBodyDataMemoryScopeMapping mapping;

        /**
         * <p>记忆范围策略模式，支持 none（默认模式）、agent_identity（用户认证）、appflow（IM 集成）、custom（显式传参）、custom_mapping（参数指定）。</p>
         * 
         * <strong>example:</strong>
         * <p>custom</p>
         */
        @NameInMap("mode")
        public String mode;

        public static UpdateManagedAgentResponseBodyDataMemoryScope build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataMemoryScope self = new UpdateManagedAgentResponseBodyDataMemoryScope();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataMemoryScope setMapping(UpdateManagedAgentResponseBodyDataMemoryScopeMapping mapping) {
            this.mapping = mapping;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataMemoryScopeMapping getMapping() {
            return this.mapping;
        }

        public UpdateManagedAgentResponseBodyDataMemoryScope setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataMemory extends TeaModel {
        /**
         * <p>托管智能体的记忆范围配置，投影输出到 agent.yaml 的 spec.memory.scope。</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("scope")
        public UpdateManagedAgentResponseBodyDataMemoryScope scope;

        public static UpdateManagedAgentResponseBodyDataMemory build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataMemory self = new UpdateManagedAgentResponseBodyDataMemory();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataMemory setScope(UpdateManagedAgentResponseBodyDataMemoryScope scope) {
            this.scope = scope;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataMemoryScope getScope() {
            return this.scope;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataModelQuota extends TeaModel {
        /**
         * <p>Specifies whether the quota is enabled. This field is not returned if no quota is configured.</p>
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
         * <p>Specifies whether the quota has been exceeded in the current period. This field is read-only and returned by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("overLimit")
        public Boolean overLimit;

        /**
         * <p>The quota statistical period. A value of day indicates daily, and a value of month indicates monthly.</p>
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
         * <p>The maximum number of tokens allowed to be consumed within a single period.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000</p>
         */
        @NameInMap("usageLimit")
        public Long usageLimit;

        /**
         * <p>The number of tokens consumed in the current period. This field is read-only and returned by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        @NameInMap("usedAmount")
        public Long usedAmount;

        public static UpdateManagedAgentResponseBodyDataModelQuota build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataModelQuota self = new UpdateManagedAgentResponseBodyDataModelQuota();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataModelQuota setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public UpdateManagedAgentResponseBodyDataModelQuota setLimitType(String limitType) {
            this.limitType = limitType;
            return this;
        }
        public String getLimitType() {
            return this.limitType;
        }

        public UpdateManagedAgentResponseBodyDataModelQuota setOverLimit(Boolean overLimit) {
            this.overLimit = overLimit;
            return this;
        }
        public Boolean getOverLimit() {
            return this.overLimit;
        }

        public UpdateManagedAgentResponseBodyDataModelQuota setPeriodType(String periodType) {
            this.periodType = periodType;
            return this;
        }
        public String getPeriodType() {
            return this.periodType;
        }

        public UpdateManagedAgentResponseBodyDataModelQuota setRuleStatus(String ruleStatus) {
            this.ruleStatus = ruleStatus;
            return this;
        }
        public String getRuleStatus() {
            return this.ruleStatus;
        }

        public UpdateManagedAgentResponseBodyDataModelQuota setUsageLimit(Long usageLimit) {
            this.usageLimit = usageLimit;
            return this;
        }
        public Long getUsageLimit() {
            return this.usageLimit;
        }

        public UpdateManagedAgentResponseBodyDataModelQuota setUsedAmount(Long usedAmount) {
            this.usedAmount = usedAmount;
            return this;
        }
        public Long getUsedAmount() {
            return this.usedAmount;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataModel extends TeaModel {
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
         * <p>The model token quota configuration and the quota usage status for the current period. This field is empty if no quota is configured.</p>
         */
        @NameInMap("quota")
        public UpdateManagedAgentResponseBodyDataModelQuota quota;

        /**
         * <p>The thinking level. If not configured, the value defaults to default. Empty strings, null, or omitted values are handled according to the default behavior of the model and Harness. Valid values: off, low, medium, high, xhigh, and max. If this parameter is not passed or is null during creation, default is used. When updating and submitting the model configuration, if the thinking level is not passed or is null, it reverts to default. Except for off, which is converted to none, the value is passed to the runtime framework as-is without validating model support or automatically downgrading. If the model does not support the specified level, adjust the level accordingly.</p>
         * 
         * <strong>example:</strong>
         * <p>high</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("thinkingLevel")
        public String thinkingLevel;

        public static UpdateManagedAgentResponseBodyDataModel build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataModel self = new UpdateManagedAgentResponseBodyDataModel();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataModel setModelConnectionId(String modelConnectionId) {
            this.modelConnectionId = modelConnectionId;
            return this;
        }
        public String getModelConnectionId() {
            return this.modelConnectionId;
        }

        public UpdateManagedAgentResponseBodyDataModel setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public UpdateManagedAgentResponseBodyDataModel setQuota(UpdateManagedAgentResponseBodyDataModelQuota quota) {
            this.quota = quota;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataModelQuota getQuota() {
            return this.quota;
        }

        public UpdateManagedAgentResponseBodyDataModel setThinkingLevel(String thinkingLevel) {
            this.thinkingLevel = thinkingLevel;
            return this;
        }
        public String getThinkingLevel() {
            return this.thinkingLevel;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataNetworkAccessInternet extends TeaModel {
        /**
         * <p>Specifies whether to allow access to the Internet.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static UpdateManagedAgentResponseBodyDataNetworkAccessInternet build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataNetworkAccessInternet self = new UpdateManagedAgentResponseBodyDataNetworkAccessInternet();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataNetworkAccessInternet setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataNetworkAccessVpc extends TeaModel {
        /**
         * <p>Specifies whether to allow access to the VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static UpdateManagedAgentResponseBodyDataNetworkAccessVpc build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataNetworkAccessVpc self = new UpdateManagedAgentResponseBodyDataNetworkAccessVpc();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataNetworkAccessVpc setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataNetwork extends TeaModel {
        /**
         * <p>The public network access configuration.</p>
         */
        @NameInMap("accessInternet")
        public UpdateManagedAgentResponseBodyDataNetworkAccessInternet accessInternet;

        /**
         * <p>The VPC access configuration.</p>
         */
        @NameInMap("accessVpc")
        public UpdateManagedAgentResponseBodyDataNetworkAccessVpc accessVpc;

        public static UpdateManagedAgentResponseBodyDataNetwork build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataNetwork self = new UpdateManagedAgentResponseBodyDataNetwork();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataNetwork setAccessInternet(UpdateManagedAgentResponseBodyDataNetworkAccessInternet accessInternet) {
            this.accessInternet = accessInternet;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataNetworkAccessInternet getAccessInternet() {
            return this.accessInternet;
        }

        public UpdateManagedAgentResponseBodyDataNetwork setAccessVpc(UpdateManagedAgentResponseBodyDataNetworkAccessVpc accessVpc) {
            this.accessVpc = accessVpc;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataNetworkAccessVpc getAccessVpc() {
            return this.accessVpc;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataOssMounts extends TeaModel {
        /**
         * <p>The name of the OSS bucket. This parameter is required for each mount item and is validated by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>bucket-001</p>
         */
        @NameInMap("bucketName")
        public String bucketName;

        /**
         * <p>The absolute mount path in the container, such as /data/train. Mount targets cannot be duplicated or form parent-child overwrites, and must avoid platform reserved directories.</p>
         * 
         * <strong>example:</strong>
         * <p>/mnt/oss/datasets</p>
         */
        @NameInMap("mountPath")
        public String mountPath;

        /**
         * <p>The non-empty relative directory prefix within the currently configured bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>datasets</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>Specifies whether the mount is read-only. Default value: false.</p>
         */
        @NameInMap("readOnly")
        public Boolean readOnly;

        public static UpdateManagedAgentResponseBodyDataOssMounts build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataOssMounts self = new UpdateManagedAgentResponseBodyDataOssMounts();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataOssMounts setBucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }
        public String getBucketName() {
            return this.bucketName;
        }

        public UpdateManagedAgentResponseBodyDataOssMounts setMountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }
        public String getMountPath() {
            return this.mountPath;
        }

        public UpdateManagedAgentResponseBodyDataOssMounts setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public UpdateManagedAgentResponseBodyDataOssMounts setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }
        public Boolean getReadOnly() {
            return this.readOnly;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataPromptVariables extends TeaModel {
        /**
         * <p>The default value.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("defaultValue")
        public String defaultValue;

        /**
         * <p>The description of the variable.</p>
         * 
         * <strong>example:</strong>
         * <p>desc</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The name of the variable.</p>
         * 
         * <strong>example:</strong>
         * <p>brand</p>
         */
        @NameInMap("name")
        public String name;

        public static UpdateManagedAgentResponseBodyDataPromptVariables build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataPromptVariables self = new UpdateManagedAgentResponseBodyDataPromptVariables();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataPromptVariables setDefaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }
        public String getDefaultValue() {
            return this.defaultValue;
        }

        public UpdateManagedAgentResponseBodyDataPromptVariables setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateManagedAgentResponseBodyDataPromptVariables setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataRuntimeCompute extends TeaModel {
        /**
         * <p>The compute specifications.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>STANDARD</p>
         */
        @NameInMap("computeClass")
        public String computeClass;

        public static UpdateManagedAgentResponseBodyDataRuntimeCompute build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataRuntimeCompute self = new UpdateManagedAgentResponseBodyDataRuntimeCompute();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataRuntimeCompute setComputeClass(String computeClass) {
            this.computeClass = computeClass;
            return this;
        }
        public String getComputeClass() {
            return this.computeClass;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataRuntimeHpa extends TeaModel {
        /**
         * <p>Specifies whether elastic auto-scaling is enabled in the current configuration.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The maximum number of concurrent sessions per instance in the current configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("maxConcurrentSessionsPerSandbox")
        public Integer maxConcurrentSessionsPerSandbox;

        /**
         * <p>The maximum number of instances in the current configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("maxSandboxCount")
        public Integer maxSandboxCount;

        /**
         * <p>The minimum number of instances in the current configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("minSandboxCount")
        public Integer minSandboxCount;

        /**
         * <p>The maximum idle time for a session in the current configuration, in seconds.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        @NameInMap("sessionTtlSeconds")
        public Integer sessionTtlSeconds;

        public static UpdateManagedAgentResponseBodyDataRuntimeHpa build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataRuntimeHpa self = new UpdateManagedAgentResponseBodyDataRuntimeHpa();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataRuntimeHpa setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public UpdateManagedAgentResponseBodyDataRuntimeHpa setMaxConcurrentSessionsPerSandbox(Integer maxConcurrentSessionsPerSandbox) {
            this.maxConcurrentSessionsPerSandbox = maxConcurrentSessionsPerSandbox;
            return this;
        }
        public Integer getMaxConcurrentSessionsPerSandbox() {
            return this.maxConcurrentSessionsPerSandbox;
        }

        public UpdateManagedAgentResponseBodyDataRuntimeHpa setMaxSandboxCount(Integer maxSandboxCount) {
            this.maxSandboxCount = maxSandboxCount;
            return this;
        }
        public Integer getMaxSandboxCount() {
            return this.maxSandboxCount;
        }

        public UpdateManagedAgentResponseBodyDataRuntimeHpa setMinSandboxCount(Integer minSandboxCount) {
            this.minSandboxCount = minSandboxCount;
            return this;
        }
        public Integer getMinSandboxCount() {
            return this.minSandboxCount;
        }

        public UpdateManagedAgentResponseBodyDataRuntimeHpa setSessionTtlSeconds(Integer sessionTtlSeconds) {
            this.sessionTtlSeconds = sessionTtlSeconds;
            return this;
        }
        public Integer getSessionTtlSeconds() {
            return this.sessionTtlSeconds;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataRuntimeSessionPolicy extends TeaModel {
        /**
         * <p>The HTTP header name used for session affinity. This field takes effect when sessionPolicy.type is set to ISOLATED_HEADER_FIELD.</p>
         * 
         * <strong>example:</strong>
         * <p>X-Session-Id</p>
         */
        @NameInMap("headerName")
        public String headerName;

        /**
         * <p>The type of the session policy.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>DISABLED</p>
         */
        @NameInMap("type")
        public String type;

        public static UpdateManagedAgentResponseBodyDataRuntimeSessionPolicy build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataRuntimeSessionPolicy self = new UpdateManagedAgentResponseBodyDataRuntimeSessionPolicy();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataRuntimeSessionPolicy setHeaderName(String headerName) {
            this.headerName = headerName;
            return this;
        }
        public String getHeaderName() {
            return this.headerName;
        }

        public UpdateManagedAgentResponseBodyDataRuntimeSessionPolicy setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataRuntime extends TeaModel {
        /**
         * <p>The compute configuration.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("compute")
        public UpdateManagedAgentResponseBodyDataRuntimeCompute compute;

        /**
         * <p>The sandbox auto-scaling and session configuration.</p>
         */
        @NameInMap("hpa")
        public UpdateManagedAgentResponseBodyDataRuntimeHpa hpa;

        /**
         * <p>The session policy configuration.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("sessionPolicy")
        public UpdateManagedAgentResponseBodyDataRuntimeSessionPolicy sessionPolicy;

        public static UpdateManagedAgentResponseBodyDataRuntime build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataRuntime self = new UpdateManagedAgentResponseBodyDataRuntime();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataRuntime setCompute(UpdateManagedAgentResponseBodyDataRuntimeCompute compute) {
            this.compute = compute;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataRuntimeCompute getCompute() {
            return this.compute;
        }

        public UpdateManagedAgentResponseBodyDataRuntime setHpa(UpdateManagedAgentResponseBodyDataRuntimeHpa hpa) {
            this.hpa = hpa;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataRuntimeHpa getHpa() {
            return this.hpa;
        }

        public UpdateManagedAgentResponseBodyDataRuntime setSessionPolicy(UpdateManagedAgentResponseBodyDataRuntimeSessionPolicy sessionPolicy) {
            this.sessionPolicy = sessionPolicy;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataRuntimeSessionPolicy getSessionPolicy() {
            return this.sessionPolicy;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataSkillsVersionSelector extends TeaModel {
        /**
         * <p>The type of the version selector. LABEL indicates selection by tag. VERSION indicates selection by specific version.</p>
         * 
         * <strong>example:</strong>
         * <p>LABEL</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The value of the selector. For LABEL, it is the tag name, such as latest. For VERSION, it is the specific version number.</p>
         * 
         * <strong>example:</strong>
         * <p>latest</p>
         */
        @NameInMap("value")
        public String value;

        public static UpdateManagedAgentResponseBodyDataSkillsVersionSelector build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataSkillsVersionSelector self = new UpdateManagedAgentResponseBodyDataSkillsVersionSelector();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataSkillsVersionSelector setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public UpdateManagedAgentResponseBodyDataSkillsVersionSelector setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataSkills extends TeaModel {
        /**
         * <p>The effective runtime version. This field is read-only.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("appliedVersion")
        public String appliedVersion;

        /**
         * <p>Indicates whether the skill is from a fixed template. This field is read-only. Template items cannot be removed.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("fromTemplate")
        public Boolean fromTemplate;

        /**
         * <p>The name of the skill.</p>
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
         * <p>The source type of the skill.</p>
         * 
         * <strong>example:</strong>
         * <p>REFERENCE</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        /**
         * <p>The current target version compatible with legacy clients. New clients use resolvedVersion and determine the effective runtime version based on appliedVersion.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("version")
        public String version;

        /**
         * <p>The version selector for the skill reference. Supports LABEL for tags and VERSION for specific versions. If omitted, LABEL/latest is used. Selectors are not provided for STATIC sources.</p>
         */
        @NameInMap("versionSelector")
        public UpdateManagedAgentResponseBodyDataSkillsVersionSelector versionSelector;

        public static UpdateManagedAgentResponseBodyDataSkills build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataSkills self = new UpdateManagedAgentResponseBodyDataSkills();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataSkills setAppliedVersion(String appliedVersion) {
            this.appliedVersion = appliedVersion;
            return this;
        }
        public String getAppliedVersion() {
            return this.appliedVersion;
        }

        public UpdateManagedAgentResponseBodyDataSkills setFromTemplate(Boolean fromTemplate) {
            this.fromTemplate = fromTemplate;
            return this;
        }
        public Boolean getFromTemplate() {
            return this.fromTemplate;
        }

        public UpdateManagedAgentResponseBodyDataSkills setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateManagedAgentResponseBodyDataSkills setResolvedVersion(String resolvedVersion) {
            this.resolvedVersion = resolvedVersion;
            return this;
        }
        public String getResolvedVersion() {
            return this.resolvedVersion;
        }

        public UpdateManagedAgentResponseBodyDataSkills setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public UpdateManagedAgentResponseBodyDataSkills setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

        public UpdateManagedAgentResponseBodyDataSkills setVersionSelector(UpdateManagedAgentResponseBodyDataSkillsVersionSelector versionSelector) {
            this.versionSelector = versionSelector;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataSkillsVersionSelector getVersionSelector() {
            return this.versionSelector;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataSubAgentsSkills extends TeaModel {
        /**
         * <p>The name of the skill.</p>
         * 
         * <strong>example:</strong>
         * <p>web-search</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The version of the skill.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("version")
        public String version;

        public static UpdateManagedAgentResponseBodyDataSubAgentsSkills build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataSubAgentsSkills self = new UpdateManagedAgentResponseBodyDataSubAgentsSkills();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataSubAgentsSkills setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateManagedAgentResponseBodyDataSubAgentsSkills setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataSubAgents extends TeaModel {
        /**
         * <p>The instruction for the sub-agent.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Review the code</p>
         */
        @NameInMap("instruction")
        public String instruction;

        /**
         * <p>The name of the sub-agent.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>reviewer-agent</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The list of skills for the sub-agent.</p>
         */
        @NameInMap("skills")
        public java.util.List<UpdateManagedAgentResponseBodyDataSubAgentsSkills> skills;

        public static UpdateManagedAgentResponseBodyDataSubAgents build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataSubAgents self = new UpdateManagedAgentResponseBodyDataSubAgents();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataSubAgents setInstruction(String instruction) {
            this.instruction = instruction;
            return this;
        }
        public String getInstruction() {
            return this.instruction;
        }

        public UpdateManagedAgentResponseBodyDataSubAgents setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateManagedAgentResponseBodyDataSubAgents setSkills(java.util.List<UpdateManagedAgentResponseBodyDataSubAgentsSkills> skills) {
            this.skills = skills;
            return this;
        }
        public java.util.List<UpdateManagedAgentResponseBodyDataSubAgentsSkills> getSkills() {
            return this.skills;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataTemplateAiRegistry extends TeaModel {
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
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("version")
        public String version;

        public static UpdateManagedAgentResponseBodyDataTemplateAiRegistry build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataTemplateAiRegistry self = new UpdateManagedAgentResponseBodyDataTemplateAiRegistry();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataTemplateAiRegistry setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateManagedAgentResponseBodyDataTemplateAiRegistry setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataTemplate extends TeaModel {
        /**
         * <p>The AI Registry template configuration.</p>
         */
        @NameInMap("aiRegistry")
        public UpdateManagedAgentResponseBodyDataTemplateAiRegistry aiRegistry;

        public static UpdateManagedAgentResponseBodyDataTemplate build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataTemplate self = new UpdateManagedAgentResponseBodyDataTemplate();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataTemplate setAiRegistry(UpdateManagedAgentResponseBodyDataTemplateAiRegistry aiRegistry) {
            this.aiRegistry = aiRegistry;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataTemplateAiRegistry getAiRegistry() {
            return this.aiRegistry;
        }

    }

    public static class UpdateManagedAgentResponseBodyDataTools extends TeaModel {
        /**
         * <p>The name of the tool.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>code-reviewer</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The type of the tool.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>MCP</p>
         */
        @NameInMap("type")
        public String type;

        public static UpdateManagedAgentResponseBodyDataTools build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyDataTools self = new UpdateManagedAgentResponseBodyDataTools();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyDataTools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateManagedAgentResponseBodyDataTools setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateManagedAgentResponseBodyData extends TeaModel {
        /**
         * <p>The inbound access mode.</p>
         * 
         * <strong>example:</strong>
         * <p>API_KEY</p>
         */
        @NameInMap("accessMode")
        public String accessMode;

        /**
         * <p>The user access scope.</p>
         * 
         * <strong>example:</strong>
         * <p>ALL</p>
         */
        @NameInMap("accessScope")
        public String accessScope;

        /**
         * <p>The ID of the managed Harness agent.</p>
         * 
         * <strong>example:</strong>
         * <p>agent-1</p>
         */
        @NameInMap("agentId")
        public String agentId;

        /**
         * <p>The NAS storage mount configuration. Currently, the AgenticFS type is supported, which is used to mount file directories in access points to agent runtime instances. For NAS mounts, up to 10 items are allowed in total with ossMounts.</p>
         */
        @NameInMap("agenticFsMounts")
        public java.util.List<UpdateManagedAgentResponseBodyDataAgenticFsMounts> agenticFsMounts;

        /**
         * <p>The explicitly configured skills.</p>
         */
        @NameInMap("configuredSkills")
        public java.util.List<UpdateManagedAgentResponseBodyDataConfiguredSkills> configuredSkills;

        /**
         * <p>The target configuration accepted by the managed agent, which does not indicate that it has taken effect at runtime. The detail responses of CreateManagedAgent, UpdateManagedAgent, and GetManagedAgent use this field. In the configuration of a fixed version, it represents the saved configuration snapshot for that version. A returned object with enabled:false indicates that it is disabled. A missing entire object indicates that the response does not provide the configuration.</p>
         */
        @NameInMap("contextConfiguration")
        public UpdateManagedAgentResponseBodyDataContextConfiguration contextConfiguration;

        /**
         * <p>The creation mode.</p>
         * 
         * <strong>example:</strong>
         * <p>Managed</p>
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
         * <p>Managed</p>
         */
        @NameInMap("deployType")
        public String deployType;

        /**
         * <p>The description of the managed Harness agent.</p>
         * 
         * <strong>example:</strong>
         * <p>Agent for code review</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>Read-only. This field is provided only by GetManagedAgent when an effective version exists, corresponding to the configuration snapshot of effectiveSpecVersion. It remains the original effective configuration when a new version is being prepared or fails to be published. It is not returned before it takes effect for the first time, or in CreateManagedAgent, UpdateManagedAgent, and the configuration of a fixed version. Omission does not indicate that it is disabled, and the client must not automatically fill it with enabled:false.</p>
         */
        @NameInMap("effectiveContextConfiguration")
        public UpdateManagedAgentResponseBodyDataEffectiveContextConfiguration effectiveContextConfiguration;

        /**
         * <p>The environment configuration information.</p>
         */
        @NameInMap("environment")
        public UpdateManagedAgentResponseBodyDataEnvironment environment;

        /**
         * <p>The agent runtime framework.</p>
         */
        @NameInMap("harness")
        public UpdateManagedAgentResponseBodyDataHarness harness;

        /**
         * <p>The saved human-in-the-loop (HITL) configuration for the managed agent. The CreateManagedAgent, UpdateManagedAgent, and GetManagedAgent operations return askUser.enabled through this field. A missing object or null value does not mean it is explicitly disabled. This field does not indicate that the runtime configuration has taken effect.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("hitl")
        public UpdateManagedAgentResponseBodyDataHitl hitl;

        /**
         * <p>The agent instructions used to guide the behavior of the agent.</p>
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
         * <p>The status of the latest version.</p>
         * 
         * <strong>example:</strong>
         * <p>succeeded</p>
         */
        @NameInMap("latestVersionStatus")
        public String latestVersionStatus;

        /**
         * <p>托管智能体已保存的记忆范围配置（memory.scope），由 CreateManagedAgent、UpdateManagedAgent 和 GetManagedAgent 返回。该字段反映控制面保存的目标配置，不代表运行时已生效。</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("memory")
        public UpdateManagedAgentResponseBodyDataMemory memory;

        /**
         * <p>The model configuration information.</p>
         */
        @NameInMap("model")
        public UpdateManagedAgentResponseBodyDataModel model;

        /**
         * <p>The name of the managed Harness agent.</p>
         * 
         * <strong>example:</strong>
         * <p>my-agent</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The network configuration information.</p>
         */
        @NameInMap("network")
        public UpdateManagedAgentResponseBodyDataNetwork network;

        /**
         * <p>The OSS mount list. A maximum of 10 items are supported.</p>
         */
        @NameInMap("ossMounts")
        public java.util.List<UpdateManagedAgentResponseBodyDataOssMounts> ossMounts;

        /**
         * <p>The prompt variable declarations.</p>
         */
        @NameInMap("promptVariables")
        public java.util.List<UpdateManagedAgentResponseBodyDataPromptVariables> promptVariables;

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The runtime configuration information.</p>
         */
        @NameInMap("runtime")
        public UpdateManagedAgentResponseBodyDataRuntime runtime;

        /**
         * <p>The number of managed Harness Agent instances grouped by sandbox phase. Current keys include PENDING (creating or initializing), RUNNING (running), HIBERNATING (hibernating), HIBERNATED (hibernated), RESUMING (resuming), TERMINATING (terminating), and FAILED (failed at runtime). Only phases that actually occur are returned, and missing keys are treated as 0. This field is a dynamic mapping and new keys may be added in the future. The frontend can use FAILED &gt; 0 to determine whether abnormal instances exist.</p>
         */
        @NameInMap("sandboxPhaseCounts")
        public java.util.Map<String, Long> sandboxPhaseCounts;

        /**
         * <p>The list of skill configurations.</p>
         */
        @NameInMap("skills")
        public java.util.List<UpdateManagedAgentResponseBodyDataSkills> skills;

        /**
         * <p>The status of the managed Harness agent.</p>
         * 
         * <strong>example:</strong>
         * <p>Running</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The list of sub-agent configurations.</p>
         */
        @NameInMap("subAgents")
        public java.util.List<UpdateManagedAgentResponseBodyDataSubAgents> subAgents;

        /**
         * <p>The template configuration information.</p>
         */
        @NameInMap("template")
        public UpdateManagedAgentResponseBodyDataTemplate template;

        /**
         * <p>The list of tool configurations.</p>
         */
        @NameInMap("tools")
        public java.util.List<UpdateManagedAgentResponseBodyDataTools> tools;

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

        public static UpdateManagedAgentResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateManagedAgentResponseBodyData self = new UpdateManagedAgentResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateManagedAgentResponseBodyData setAccessMode(String accessMode) {
            this.accessMode = accessMode;
            return this;
        }
        public String getAccessMode() {
            return this.accessMode;
        }

        public UpdateManagedAgentResponseBodyData setAccessScope(String accessScope) {
            this.accessScope = accessScope;
            return this;
        }
        public String getAccessScope() {
            return this.accessScope;
        }

        public UpdateManagedAgentResponseBodyData setAgentId(String agentId) {
            this.agentId = agentId;
            return this;
        }
        public String getAgentId() {
            return this.agentId;
        }

        public UpdateManagedAgentResponseBodyData setAgenticFsMounts(java.util.List<UpdateManagedAgentResponseBodyDataAgenticFsMounts> agenticFsMounts) {
            this.agenticFsMounts = agenticFsMounts;
            return this;
        }
        public java.util.List<UpdateManagedAgentResponseBodyDataAgenticFsMounts> getAgenticFsMounts() {
            return this.agenticFsMounts;
        }

        public UpdateManagedAgentResponseBodyData setConfiguredSkills(java.util.List<UpdateManagedAgentResponseBodyDataConfiguredSkills> configuredSkills) {
            this.configuredSkills = configuredSkills;
            return this;
        }
        public java.util.List<UpdateManagedAgentResponseBodyDataConfiguredSkills> getConfiguredSkills() {
            return this.configuredSkills;
        }

        public UpdateManagedAgentResponseBodyData setContextConfiguration(UpdateManagedAgentResponseBodyDataContextConfiguration contextConfiguration) {
            this.contextConfiguration = contextConfiguration;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataContextConfiguration getContextConfiguration() {
            return this.contextConfiguration;
        }

        public UpdateManagedAgentResponseBodyData setCreateMode(String createMode) {
            this.createMode = createMode;
            return this;
        }
        public String getCreateMode() {
            return this.createMode;
        }

        public UpdateManagedAgentResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public UpdateManagedAgentResponseBodyData setDeployType(String deployType) {
            this.deployType = deployType;
            return this;
        }
        public String getDeployType() {
            return this.deployType;
        }

        public UpdateManagedAgentResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateManagedAgentResponseBodyData setEffectiveContextConfiguration(UpdateManagedAgentResponseBodyDataEffectiveContextConfiguration effectiveContextConfiguration) {
            this.effectiveContextConfiguration = effectiveContextConfiguration;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataEffectiveContextConfiguration getEffectiveContextConfiguration() {
            return this.effectiveContextConfiguration;
        }

        public UpdateManagedAgentResponseBodyData setEnvironment(UpdateManagedAgentResponseBodyDataEnvironment environment) {
            this.environment = environment;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataEnvironment getEnvironment() {
            return this.environment;
        }

        public UpdateManagedAgentResponseBodyData setHarness(UpdateManagedAgentResponseBodyDataHarness harness) {
            this.harness = harness;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataHarness getHarness() {
            return this.harness;
        }

        public UpdateManagedAgentResponseBodyData setHitl(UpdateManagedAgentResponseBodyDataHitl hitl) {
            this.hitl = hitl;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataHitl getHitl() {
            return this.hitl;
        }

        public UpdateManagedAgentResponseBodyData setInstruction(String instruction) {
            this.instruction = instruction;
            return this;
        }
        public String getInstruction() {
            return this.instruction;
        }

        public UpdateManagedAgentResponseBodyData setLatestSpecVersion(Long latestSpecVersion) {
            this.latestSpecVersion = latestSpecVersion;
            return this;
        }
        public Long getLatestSpecVersion() {
            return this.latestSpecVersion;
        }

        public UpdateManagedAgentResponseBodyData setLatestVersionStatus(String latestVersionStatus) {
            this.latestVersionStatus = latestVersionStatus;
            return this;
        }
        public String getLatestVersionStatus() {
            return this.latestVersionStatus;
        }

        public UpdateManagedAgentResponseBodyData setMemory(UpdateManagedAgentResponseBodyDataMemory memory) {
            this.memory = memory;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataMemory getMemory() {
            return this.memory;
        }

        public UpdateManagedAgentResponseBodyData setModel(UpdateManagedAgentResponseBodyDataModel model) {
            this.model = model;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataModel getModel() {
            return this.model;
        }

        public UpdateManagedAgentResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateManagedAgentResponseBodyData setNetwork(UpdateManagedAgentResponseBodyDataNetwork network) {
            this.network = network;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataNetwork getNetwork() {
            return this.network;
        }

        public UpdateManagedAgentResponseBodyData setOssMounts(java.util.List<UpdateManagedAgentResponseBodyDataOssMounts> ossMounts) {
            this.ossMounts = ossMounts;
            return this;
        }
        public java.util.List<UpdateManagedAgentResponseBodyDataOssMounts> getOssMounts() {
            return this.ossMounts;
        }

        public UpdateManagedAgentResponseBodyData setPromptVariables(java.util.List<UpdateManagedAgentResponseBodyDataPromptVariables> promptVariables) {
            this.promptVariables = promptVariables;
            return this;
        }
        public java.util.List<UpdateManagedAgentResponseBodyDataPromptVariables> getPromptVariables() {
            return this.promptVariables;
        }

        public UpdateManagedAgentResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public UpdateManagedAgentResponseBodyData setRuntime(UpdateManagedAgentResponseBodyDataRuntime runtime) {
            this.runtime = runtime;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataRuntime getRuntime() {
            return this.runtime;
        }

        public UpdateManagedAgentResponseBodyData setSandboxPhaseCounts(java.util.Map<String, Long> sandboxPhaseCounts) {
            this.sandboxPhaseCounts = sandboxPhaseCounts;
            return this;
        }
        public java.util.Map<String, Long> getSandboxPhaseCounts() {
            return this.sandboxPhaseCounts;
        }

        public UpdateManagedAgentResponseBodyData setSkills(java.util.List<UpdateManagedAgentResponseBodyDataSkills> skills) {
            this.skills = skills;
            return this;
        }
        public java.util.List<UpdateManagedAgentResponseBodyDataSkills> getSkills() {
            return this.skills;
        }

        public UpdateManagedAgentResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public UpdateManagedAgentResponseBodyData setSubAgents(java.util.List<UpdateManagedAgentResponseBodyDataSubAgents> subAgents) {
            this.subAgents = subAgents;
            return this;
        }
        public java.util.List<UpdateManagedAgentResponseBodyDataSubAgents> getSubAgents() {
            return this.subAgents;
        }

        public UpdateManagedAgentResponseBodyData setTemplate(UpdateManagedAgentResponseBodyDataTemplate template) {
            this.template = template;
            return this;
        }
        public UpdateManagedAgentResponseBodyDataTemplate getTemplate() {
            return this.template;
        }

        public UpdateManagedAgentResponseBodyData setTools(java.util.List<UpdateManagedAgentResponseBodyDataTools> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<UpdateManagedAgentResponseBodyDataTools> getTools() {
            return this.tools;
        }

        public UpdateManagedAgentResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public UpdateManagedAgentResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}

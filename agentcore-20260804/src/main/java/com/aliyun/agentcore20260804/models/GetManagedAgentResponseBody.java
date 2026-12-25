// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetManagedAgentResponseBody extends TeaModel {
    /**
     * <p>The business status code. The value is SUCCESS if the request is successful.</p>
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
    public GetManagedAgentResponseBodyData data;

    /**
     * <p>The HTTP status code. The value is 200 if the request is successful.</p>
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

    public static GetManagedAgentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetManagedAgentResponseBody self = new GetManagedAgentResponseBody();
        return TeaModel.build(map, self);
    }

    public GetManagedAgentResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetManagedAgentResponseBody setData(GetManagedAgentResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetManagedAgentResponseBodyData getData() {
        return this.data;
    }

    public GetManagedAgentResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetManagedAgentResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetManagedAgentResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetManagedAgentResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetManagedAgentResponseBodyDataAgenticFsMounts extends TeaModel {
        /**
         * <p>The ID of the NAS access point. This parameter is optional and must be provided in pairs with fileSystemId. It must correspond to the server and is used for editing echo and RAM authorization.</p>
         * 
         * <strong>example:</strong>
         * <p>ap-0123456789abcdef0</p>
         */
        @NameInMap("accessPointId")
        public String accessPointId;

        /**
         * <p>The ID of the NAS file system. This parameter is optional and must be provided in pairs with accessPointId. It must correspond to the server and is used for editing echo and RAM authorization.</p>
         * 
         * <strong>example:</strong>
         * <p>0123456789</p>
         */
        @NameInMap("fileSystemId")
        public String fileSystemId;

        /**
         * <p>The absolute mount path in the container, such as /data/train. Mount targets must not be duplicated or form parent-child overwrites, and must avoid platform-reserved directories.</p>
         * 
         * <strong>example:</strong>
         * <p>/mnt/agenticfs/data</p>
         */
        @NameInMap("mountPath")
        public String mountPath;

        /**
         * <p>The existing non-empty relative directory under the access point. This parameter is required and verified by the backend for each mount item. The root directory, absolute paths, or parent directory segments are not allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>workspace/data</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>Specifies whether the mount is read-only. If omitted, the default value is false. This is not the read-only policy of the RAM role.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("readOnly")
        public Boolean readOnly;

        /**
         * <p>The domain name of the access point. This parameter is required and verified by the backend for each mount item. It does not contain the protocol, port, or path, and takes the DomainName from the NAS ListAccessPoints response.</p>
         * 
         * <strong>example:</strong>
         * <p>ap-0123456789abcdef0.0123456789-vlm36.cn-hangzhou.nas.aliyuncs.com</p>
         */
        @NameInMap("server")
        public String server;

        public static GetManagedAgentResponseBodyDataAgenticFsMounts build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataAgenticFsMounts self = new GetManagedAgentResponseBodyDataAgenticFsMounts();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataAgenticFsMounts setAccessPointId(String accessPointId) {
            this.accessPointId = accessPointId;
            return this;
        }
        public String getAccessPointId() {
            return this.accessPointId;
        }

        public GetManagedAgentResponseBodyDataAgenticFsMounts setFileSystemId(String fileSystemId) {
            this.fileSystemId = fileSystemId;
            return this;
        }
        public String getFileSystemId() {
            return this.fileSystemId;
        }

        public GetManagedAgentResponseBodyDataAgenticFsMounts setMountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }
        public String getMountPath() {
            return this.mountPath;
        }

        public GetManagedAgentResponseBodyDataAgenticFsMounts setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public GetManagedAgentResponseBodyDataAgenticFsMounts setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }
        public Boolean getReadOnly() {
            return this.readOnly;
        }

        public GetManagedAgentResponseBodyDataAgenticFsMounts setServer(String server) {
            this.server = server;
            return this;
        }
        public String getServer() {
            return this.server;
        }

    }

    public static class GetManagedAgentResponseBodyDataConfiguredSkillsVersionSelector extends TeaModel {
        /**
         * <p>The type of the version selector. Valid values: LABEL (selects by tag) and VERSION (selects by specific version).</p>
         * 
         * <strong>example:</strong>
         * <p>LABEL</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The value of the selector. For LABEL, it is the tag name (such as latest). For VERSION, it is the specific version number.</p>
         * 
         * <strong>example:</strong>
         * <p>latest</p>
         */
        @NameInMap("value")
        public String value;

        public static GetManagedAgentResponseBodyDataConfiguredSkillsVersionSelector build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataConfiguredSkillsVersionSelector self = new GetManagedAgentResponseBodyDataConfiguredSkillsVersionSelector();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataConfiguredSkillsVersionSelector setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetManagedAgentResponseBodyDataConfiguredSkillsVersionSelector setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class GetManagedAgentResponseBodyDataConfiguredSkills extends TeaModel {
        /**
         * <p>The name of the skill in Workspace AI Registry.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>web-search</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The source type of the skill. Valid values: REFERENCE (references an AI Registry asset) and STATIC (statically provided with the deployment artifact).</p>
         * 
         * <strong>example:</strong>
         * <p>REFERENCE</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        /**
         * <p>The legacy compatibility field. New requests use sourceType and versionSelector.</p>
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
        public GetManagedAgentResponseBodyDataConfiguredSkillsVersionSelector versionSelector;

        public static GetManagedAgentResponseBodyDataConfiguredSkills build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataConfiguredSkills self = new GetManagedAgentResponseBodyDataConfiguredSkills();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataConfiguredSkills setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetManagedAgentResponseBodyDataConfiguredSkills setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public GetManagedAgentResponseBodyDataConfiguredSkills setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

        public GetManagedAgentResponseBodyDataConfiguredSkills setVersionSelector(GetManagedAgentResponseBodyDataConfiguredSkillsVersionSelector versionSelector) {
            this.versionSelector = versionSelector;
            return this;
        }
        public GetManagedAgentResponseBodyDataConfiguredSkillsVersionSelector getVersionSelector() {
            return this.versionSelector;
        }

    }

    public static class GetManagedAgentResponseBodyDataContextConfigurationBindings extends TeaModel {
        /**
         * <p>The ID of the context resource in the current workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-example</p>
         */
        @NameInMap("resourceId")
        public String resourceId;

        /**
         * <p>Read-only string. The currently known types are KNOWLEDGE_BASE (knowledge base) and DATA_CONNECTOR (data connector). The response may be extended with new types. The client should retain unknown values and should not fail to parse the entire response due to unknown types. New request types are subject to the actual support scope of the server.</p>
         * 
         * <strong>example:</strong>
         * <p>KNOWLEDGE_BASE</p>
         */
        @NameInMap("type")
        public String type;

        public static GetManagedAgentResponseBodyDataContextConfigurationBindings build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataContextConfigurationBindings self = new GetManagedAgentResponseBodyDataContextConfigurationBindings();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataContextConfigurationBindings setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public GetManagedAgentResponseBodyDataContextConfigurationBindings setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetManagedAgentResponseBodyDataContextConfiguration extends TeaModel {
        /**
         * <p>Read-only resource references. This field may be omitted when no selection is made. A disabled configuration can still retain a non-empty selection. You cannot determine whether it is enabled solely based on whether the array is empty.</p>
         */
        @NameInMap("bindings")
        public java.util.List<GetManagedAgentResponseBodyDataContextConfigurationBindings> bindings;

        /**
         * <p>Read-only. When the configuration object is returned, it indicates the enabling status of the configuration. A value of false indicates that the configuration is disabled. A missing entire configuration object indicates that the response does not provide the configuration and cannot be treated as false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static GetManagedAgentResponseBodyDataContextConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataContextConfiguration self = new GetManagedAgentResponseBodyDataContextConfiguration();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataContextConfiguration setBindings(java.util.List<GetManagedAgentResponseBodyDataContextConfigurationBindings> bindings) {
            this.bindings = bindings;
            return this;
        }
        public java.util.List<GetManagedAgentResponseBodyDataContextConfigurationBindings> getBindings() {
            return this.bindings;
        }

        public GetManagedAgentResponseBodyDataContextConfiguration setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class GetManagedAgentResponseBodyDataEffectiveContextConfigurationBindings extends TeaModel {
        /**
         * <p>The ID of the context resource in the current workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-example</p>
         */
        @NameInMap("resourceId")
        public String resourceId;

        /**
         * <p>Read-only string. The currently known types are KNOWLEDGE_BASE (knowledge base) and DATA_CONNECTOR (data connector). The response may be extended with new types. The client should retain unknown values and should not fail to parse the entire response due to unknown types. New request types are subject to the actual support scope of the server.</p>
         * 
         * <strong>example:</strong>
         * <p>KNOWLEDGE_BASE</p>
         */
        @NameInMap("type")
        public String type;

        public static GetManagedAgentResponseBodyDataEffectiveContextConfigurationBindings build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataEffectiveContextConfigurationBindings self = new GetManagedAgentResponseBodyDataEffectiveContextConfigurationBindings();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataEffectiveContextConfigurationBindings setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public GetManagedAgentResponseBodyDataEffectiveContextConfigurationBindings setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetManagedAgentResponseBodyDataEffectiveContextConfiguration extends TeaModel {
        /**
         * <p>Read-only resource references. This field may be omitted when no selection is made. A disabled configuration can still retain a non-empty selection. You cannot determine whether it is enabled solely based on whether the array is empty.</p>
         */
        @NameInMap("bindings")
        public java.util.List<GetManagedAgentResponseBodyDataEffectiveContextConfigurationBindings> bindings;

        /**
         * <p>Read-only. When the configuration object is returned, it indicates the enabling status of the configuration. A value of false indicates that the configuration is disabled. A missing entire configuration object indicates that the response does not provide the configuration and cannot be treated as false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static GetManagedAgentResponseBodyDataEffectiveContextConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataEffectiveContextConfiguration self = new GetManagedAgentResponseBodyDataEffectiveContextConfiguration();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataEffectiveContextConfiguration setBindings(java.util.List<GetManagedAgentResponseBodyDataEffectiveContextConfigurationBindings> bindings) {
            this.bindings = bindings;
            return this;
        }
        public java.util.List<GetManagedAgentResponseBodyDataEffectiveContextConfigurationBindings> getBindings() {
            return this.bindings;
        }

        public GetManagedAgentResponseBodyDataEffectiveContextConfiguration setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class GetManagedAgentResponseBodyDataEnvironmentCredentialReferences extends TeaModel {
        /**
         * <p>The credential ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cred-1</p>
         */
        @NameInMap("credentialId")
        public String credentialId;

        public static GetManagedAgentResponseBodyDataEnvironmentCredentialReferences build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataEnvironmentCredentialReferences self = new GetManagedAgentResponseBodyDataEnvironmentCredentialReferences();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataEnvironmentCredentialReferences setCredentialId(String credentialId) {
            this.credentialId = credentialId;
            return this;
        }
        public String getCredentialId() {
            return this.credentialId;
        }

    }

    public static class GetManagedAgentResponseBodyDataEnvironmentVariables extends TeaModel {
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

        public static GetManagedAgentResponseBodyDataEnvironmentVariables build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataEnvironmentVariables self = new GetManagedAgentResponseBodyDataEnvironmentVariables();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataEnvironmentVariables setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetManagedAgentResponseBodyDataEnvironmentVariables setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class GetManagedAgentResponseBodyDataEnvironment extends TeaModel {
        /**
         * <p>The list of credential references.</p>
         */
        @NameInMap("credentialReferences")
        public java.util.List<GetManagedAgentResponseBodyDataEnvironmentCredentialReferences> credentialReferences;

        /**
         * <p>The list of environment variables.</p>
         */
        @NameInMap("variables")
        public java.util.List<GetManagedAgentResponseBodyDataEnvironmentVariables> variables;

        public static GetManagedAgentResponseBodyDataEnvironment build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataEnvironment self = new GetManagedAgentResponseBodyDataEnvironment();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataEnvironment setCredentialReferences(java.util.List<GetManagedAgentResponseBodyDataEnvironmentCredentialReferences> credentialReferences) {
            this.credentialReferences = credentialReferences;
            return this;
        }
        public java.util.List<GetManagedAgentResponseBodyDataEnvironmentCredentialReferences> getCredentialReferences() {
            return this.credentialReferences;
        }

        public GetManagedAgentResponseBodyDataEnvironment setVariables(java.util.List<GetManagedAgentResponseBodyDataEnvironmentVariables> variables) {
            this.variables = variables;
            return this;
        }
        public java.util.List<GetManagedAgentResponseBodyDataEnvironmentVariables> getVariables() {
            return this.variables;
        }

    }

    public static class GetManagedAgentResponseBodyDataHarnessConfiguration extends TeaModel {
        /**
         * <p>The record ID of the connector account key bound to qodercli, not the original service account key.</p>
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

        public static GetManagedAgentResponseBodyDataHarnessConfiguration build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataHarnessConfiguration self = new GetManagedAgentResponseBodyDataHarnessConfiguration();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataHarnessConfiguration setConnectorServiceAccountKey(String connectorServiceAccountKey) {
            this.connectorServiceAccountKey = connectorServiceAccountKey;
            return this;
        }
        public String getConnectorServiceAccountKey() {
            return this.connectorServiceAccountKey;
        }

        public GetManagedAgentResponseBodyDataHarnessConfiguration setConnectorServiceAccountName(String connectorServiceAccountName) {
            this.connectorServiceAccountName = connectorServiceAccountName;
            return this;
        }
        public String getConnectorServiceAccountName() {
            return this.connectorServiceAccountName;
        }

    }

    public static class GetManagedAgentResponseBodyDataHarness extends TeaModel {
        /**
         * <p>The runtime framework configuration.</p>
         */
        @NameInMap("configuration")
        public GetManagedAgentResponseBodyDataHarnessConfiguration configuration;

        /**
         * <p>The total number of instances that are not aligned with the tag of the pool target image.</p>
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
         * <p>The Harness version corresponding to the pool target image.</p>
         * 
         * <strong>example:</strong>
         * <p>202611031754</p>
         */
        @NameInMap("version")
        public String version;

        public static GetManagedAgentResponseBodyDataHarness build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataHarness self = new GetManagedAgentResponseBodyDataHarness();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataHarness setConfiguration(GetManagedAgentResponseBodyDataHarnessConfiguration configuration) {
            this.configuration = configuration;
            return this;
        }
        public GetManagedAgentResponseBodyDataHarnessConfiguration getConfiguration() {
            return this.configuration;
        }

        public GetManagedAgentResponseBodyDataHarness setOutdatedInstanceCount(Long outdatedInstanceCount) {
            this.outdatedInstanceCount = outdatedInstanceCount;
            return this;
        }
        public Long getOutdatedInstanceCount() {
            return this.outdatedInstanceCount;
        }

        public GetManagedAgentResponseBodyDataHarness setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetManagedAgentResponseBodyDataHarness setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class GetManagedAgentResponseBodyDataHitlAskUser extends TeaModel {
        /**
         * <p>Specifies whether to allow the agent to confirm details or collect required information through a form when executing a task. A value of true indicates that the feature is enabled. A value of false indicates that the feature is explicitly disabled. If this parameter is omitted or set to null, it means unspecified and cannot be automatically converted to false.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static GetManagedAgentResponseBodyDataHitlAskUser build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataHitlAskUser self = new GetManagedAgentResponseBodyDataHitlAskUser();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataHitlAskUser setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class GetManagedAgentResponseBodyDataHitl extends TeaModel {
        /**
         * <p>The optional Agent questioning configuration. An empty object or null is allowed. The default value of enabled is not automatically populated.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("askUser")
        public GetManagedAgentResponseBodyDataHitlAskUser askUser;

        public static GetManagedAgentResponseBodyDataHitl build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataHitl self = new GetManagedAgentResponseBodyDataHitl();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataHitl setAskUser(GetManagedAgentResponseBodyDataHitlAskUser askUser) {
            this.askUser = askUser;
            return this;
        }
        public GetManagedAgentResponseBodyDataHitlAskUser getAskUser() {
            return this.askUser;
        }

    }

    public static class GetManagedAgentResponseBodyDataMemoryScopeMapping extends TeaModel {
        /**
         * <p>The optional single-value JSONPath that starts with $ and is up to 256 bytes in length. It is used to extract the memory-isolated agentId from the request body. If it is not configured or not matched, it is omitted.</p>
         * 
         * <strong>example:</strong>
         * <p>$.forwardedProps.customer.agentId</p>
         */
        @NameInMap("agentId")
        public String agentId;

        /**
         * <p>The reserved field that is not consumed by the current runtime. The sessionId is automatically managed by the system. It is an optional single-value JSONPath that starts with $ and is up to 256 bytes in length. The control plane verifies the format, retains the storage and return, and does not project it to the runtime configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>$.threadId</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        /**
         * <p>The optional single-value JSONPath that starts with $ and is up to 256 bytes in length. It is used to extract the memory-isolated teamId from the request body. If it is not configured or not matched, it is omitted.</p>
         * 
         * <strong>example:</strong>
         * <p>$.forwardedProps.customer.teamId</p>
         */
        @NameInMap("teamId")
        public String teamId;

        /**
         * <p>The optional single-value JSONPath that starts with $ and is up to 256 bytes in length. It is used to extract the memory-isolated userId from the request body. If it is not configured or not matched, it is omitted.</p>
         * 
         * <strong>example:</strong>
         * <p>$.forwardedProps.customer.uid</p>
         */
        @NameInMap("userId")
        public String userId;

        public static GetManagedAgentResponseBodyDataMemoryScopeMapping build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataMemoryScopeMapping self = new GetManagedAgentResponseBodyDataMemoryScopeMapping();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataMemoryScopeMapping setAgentId(String agentId) {
            this.agentId = agentId;
            return this;
        }
        public String getAgentId() {
            return this.agentId;
        }

        public GetManagedAgentResponseBodyDataMemoryScopeMapping setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public GetManagedAgentResponseBodyDataMemoryScopeMapping setTeamId(String teamId) {
            this.teamId = teamId;
            return this;
        }
        public String getTeamId() {
            return this.teamId;
        }

        public GetManagedAgentResponseBodyDataMemoryScopeMapping setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

    }

    public static class GetManagedAgentResponseBodyDataMemoryScope extends TeaModel {
        /**
         * <p>This parameter is valid only when mode is set to custom_mapping. It is prohibited to pass this parameter in other modes, including custom. It extracts agentId, userId, and teamId from the request body by using a single-value JSONPath. sessionId is a reserved field that is not consumed by the current runtime and is automatically managed by the system. If this parameter is omitted, set to null, or set to {}, it is processed according to the none default mode.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("mapping")
        public GetManagedAgentResponseBodyDataMemoryScopeMapping mapping;

        /**
         * <p>The memory scope policy mode. Valid values:</p>
         * <ul>
         * <li>none: the default mode.</li>
         * <li>agent_identity: user authentication.</li>
         * <li>appflow: IM integration.</li>
         * <li>custom: explicit parameter passing.</li>
         * <li>custom_mapping: parameter specification.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>custom</p>
         */
        @NameInMap("mode")
        public String mode;

        public static GetManagedAgentResponseBodyDataMemoryScope build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataMemoryScope self = new GetManagedAgentResponseBodyDataMemoryScope();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataMemoryScope setMapping(GetManagedAgentResponseBodyDataMemoryScopeMapping mapping) {
            this.mapping = mapping;
            return this;
        }
        public GetManagedAgentResponseBodyDataMemoryScopeMapping getMapping() {
            return this.mapping;
        }

        public GetManagedAgentResponseBodyDataMemoryScope setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

    }

    public static class GetManagedAgentResponseBodyDataMemory extends TeaModel {
        /**
         * <p>The memory scope configuration of the managed agent, which is projected to spec.memory.scope in agent.yaml.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("scope")
        public GetManagedAgentResponseBodyDataMemoryScope scope;

        public static GetManagedAgentResponseBodyDataMemory build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataMemory self = new GetManagedAgentResponseBodyDataMemory();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataMemory setScope(GetManagedAgentResponseBodyDataMemoryScope scope) {
            this.scope = scope;
            return this;
        }
        public GetManagedAgentResponseBodyDataMemoryScope getScope() {
            return this.scope;
        }

    }

    public static class GetManagedAgentResponseBodyDataModelQuota extends TeaModel {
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
         * <p>Specifies whether the quota is exceeded in the current cycle. This field is read-only and returned by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("overLimit")
        public Boolean overLimit;

        /**
         * <p>The quota statistical period. A value of day indicates daily, and month indicates monthly.</p>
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

        public static GetManagedAgentResponseBodyDataModelQuota build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataModelQuota self = new GetManagedAgentResponseBodyDataModelQuota();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataModelQuota setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetManagedAgentResponseBodyDataModelQuota setLimitType(String limitType) {
            this.limitType = limitType;
            return this;
        }
        public String getLimitType() {
            return this.limitType;
        }

        public GetManagedAgentResponseBodyDataModelQuota setOverLimit(Boolean overLimit) {
            this.overLimit = overLimit;
            return this;
        }
        public Boolean getOverLimit() {
            return this.overLimit;
        }

        public GetManagedAgentResponseBodyDataModelQuota setPeriodType(String periodType) {
            this.periodType = periodType;
            return this;
        }
        public String getPeriodType() {
            return this.periodType;
        }

        public GetManagedAgentResponseBodyDataModelQuota setRuleStatus(String ruleStatus) {
            this.ruleStatus = ruleStatus;
            return this;
        }
        public String getRuleStatus() {
            return this.ruleStatus;
        }

        public GetManagedAgentResponseBodyDataModelQuota setUsageLimit(Long usageLimit) {
            this.usageLimit = usageLimit;
            return this;
        }
        public Long getUsageLimit() {
            return this.usageLimit;
        }

        public GetManagedAgentResponseBodyDataModelQuota setUsedAmount(Long usedAmount) {
            this.usedAmount = usedAmount;
            return this;
        }
        public Long getUsedAmount() {
            return this.usedAmount;
        }

    }

    public static class GetManagedAgentResponseBodyDataModel extends TeaModel {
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
         * <p>The model token quota configuration and usage status for the current cycle. This field is empty if no quota is configured.</p>
         */
        @NameInMap("quota")
        public GetManagedAgentResponseBodyDataModelQuota quota;

        /**
         * <p>The thinking level. Valid values: off, low, medium, high, xhigh, and max. If not set, the default thinking level (default) is used. In the response, this field may be missing, null, or an empty string, all of which indicate default. The specific effect depends on the support of the selected Harness and model.</p>
         * 
         * <strong>example:</strong>
         * <p>high</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("thinkingLevel")
        public String thinkingLevel;

        public static GetManagedAgentResponseBodyDataModel build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataModel self = new GetManagedAgentResponseBodyDataModel();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataModel setModelConnectionId(String modelConnectionId) {
            this.modelConnectionId = modelConnectionId;
            return this;
        }
        public String getModelConnectionId() {
            return this.modelConnectionId;
        }

        public GetManagedAgentResponseBodyDataModel setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public GetManagedAgentResponseBodyDataModel setQuota(GetManagedAgentResponseBodyDataModelQuota quota) {
            this.quota = quota;
            return this;
        }
        public GetManagedAgentResponseBodyDataModelQuota getQuota() {
            return this.quota;
        }

        public GetManagedAgentResponseBodyDataModel setThinkingLevel(String thinkingLevel) {
            this.thinkingLevel = thinkingLevel;
            return this;
        }
        public String getThinkingLevel() {
            return this.thinkingLevel;
        }

    }

    public static class GetManagedAgentResponseBodyDataNetworkAccessInternet extends TeaModel {
        /**
         * <p>Specifies whether Internet access is allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static GetManagedAgentResponseBodyDataNetworkAccessInternet build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataNetworkAccessInternet self = new GetManagedAgentResponseBodyDataNetworkAccessInternet();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataNetworkAccessInternet setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class GetManagedAgentResponseBodyDataNetworkAccessVpc extends TeaModel {
        /**
         * <p>Specifies whether VPC access is allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static GetManagedAgentResponseBodyDataNetworkAccessVpc build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataNetworkAccessVpc self = new GetManagedAgentResponseBodyDataNetworkAccessVpc();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataNetworkAccessVpc setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class GetManagedAgentResponseBodyDataNetwork extends TeaModel {
        /**
         * <p>The public network access configuration.</p>
         */
        @NameInMap("accessInternet")
        public GetManagedAgentResponseBodyDataNetworkAccessInternet accessInternet;

        /**
         * <p>The VPC access configuration.</p>
         */
        @NameInMap("accessVpc")
        public GetManagedAgentResponseBodyDataNetworkAccessVpc accessVpc;

        public static GetManagedAgentResponseBodyDataNetwork build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataNetwork self = new GetManagedAgentResponseBodyDataNetwork();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataNetwork setAccessInternet(GetManagedAgentResponseBodyDataNetworkAccessInternet accessInternet) {
            this.accessInternet = accessInternet;
            return this;
        }
        public GetManagedAgentResponseBodyDataNetworkAccessInternet getAccessInternet() {
            return this.accessInternet;
        }

        public GetManagedAgentResponseBodyDataNetwork setAccessVpc(GetManagedAgentResponseBodyDataNetworkAccessVpc accessVpc) {
            this.accessVpc = accessVpc;
            return this;
        }
        public GetManagedAgentResponseBodyDataNetworkAccessVpc getAccessVpc() {
            return this.accessVpc;
        }

    }

    public static class GetManagedAgentResponseBodyDataOssMounts extends TeaModel {
        /**
         * <p>The name of the OSS bucket. This is required for each mount item and validated by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>bucket-001</p>
         */
        @NameInMap("bucketName")
        public String bucketName;

        /**
         * <p>The absolute mount path in the container, such as /data/train. Mount targets must not be duplicated or form parent-child overwrites, and must avoid platform-reserved directories.</p>
         * 
         * <strong>example:</strong>
         * <p>/mnt/oss/datasets</p>
         */
        @NameInMap("mountPath")
        public String mountPath;

        /**
         * <p>The non-empty relative directory prefix in the currently configured bucket.</p>
         * 
         * <strong>example:</strong>
         * <p>datasets</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>Specifies whether the mount is read-only. If not specified, the default value is false.</p>
         */
        @NameInMap("readOnly")
        public Boolean readOnly;

        public static GetManagedAgentResponseBodyDataOssMounts build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataOssMounts self = new GetManagedAgentResponseBodyDataOssMounts();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataOssMounts setBucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }
        public String getBucketName() {
            return this.bucketName;
        }

        public GetManagedAgentResponseBodyDataOssMounts setMountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }
        public String getMountPath() {
            return this.mountPath;
        }

        public GetManagedAgentResponseBodyDataOssMounts setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public GetManagedAgentResponseBodyDataOssMounts setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }
        public Boolean getReadOnly() {
            return this.readOnly;
        }

    }

    public static class GetManagedAgentResponseBodyDataPromptVariables extends TeaModel {
        /**
         * <p>The default value.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("defaultValue")
        public String defaultValue;

        /**
         * <p>The variable description.</p>
         * 
         * <strong>example:</strong>
         * <p>desc</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The variable name.</p>
         * 
         * <strong>example:</strong>
         * <p>brand</p>
         */
        @NameInMap("name")
        public String name;

        public static GetManagedAgentResponseBodyDataPromptVariables build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataPromptVariables self = new GetManagedAgentResponseBodyDataPromptVariables();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataPromptVariables setDefaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }
        public String getDefaultValue() {
            return this.defaultValue;
        }

        public GetManagedAgentResponseBodyDataPromptVariables setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetManagedAgentResponseBodyDataPromptVariables setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class GetManagedAgentResponseBodyDataRuntimeCompute extends TeaModel {
        /**
         * <p>The compute class.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>STANDARD</p>
         */
        @NameInMap("computeClass")
        public String computeClass;

        public static GetManagedAgentResponseBodyDataRuntimeCompute build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataRuntimeCompute self = new GetManagedAgentResponseBodyDataRuntimeCompute();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataRuntimeCompute setComputeClass(String computeClass) {
            this.computeClass = computeClass;
            return this;
        }
        public String getComputeClass() {
            return this.computeClass;
        }

    }

    public static class GetManagedAgentResponseBodyDataRuntimeHpa extends TeaModel {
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
         * <p>The upper limit of the number of instances in the current configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("maxSandboxCount")
        public Integer maxSandboxCount;

        /**
         * <p>The lower limit of the number of instances in the current configuration.</p>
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

        public static GetManagedAgentResponseBodyDataRuntimeHpa build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataRuntimeHpa self = new GetManagedAgentResponseBodyDataRuntimeHpa();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataRuntimeHpa setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetManagedAgentResponseBodyDataRuntimeHpa setMaxConcurrentSessionsPerSandbox(Integer maxConcurrentSessionsPerSandbox) {
            this.maxConcurrentSessionsPerSandbox = maxConcurrentSessionsPerSandbox;
            return this;
        }
        public Integer getMaxConcurrentSessionsPerSandbox() {
            return this.maxConcurrentSessionsPerSandbox;
        }

        public GetManagedAgentResponseBodyDataRuntimeHpa setMaxSandboxCount(Integer maxSandboxCount) {
            this.maxSandboxCount = maxSandboxCount;
            return this;
        }
        public Integer getMaxSandboxCount() {
            return this.maxSandboxCount;
        }

        public GetManagedAgentResponseBodyDataRuntimeHpa setMinSandboxCount(Integer minSandboxCount) {
            this.minSandboxCount = minSandboxCount;
            return this;
        }
        public Integer getMinSandboxCount() {
            return this.minSandboxCount;
        }

        public GetManagedAgentResponseBodyDataRuntimeHpa setSessionTtlSeconds(Integer sessionTtlSeconds) {
            this.sessionTtlSeconds = sessionTtlSeconds;
            return this;
        }
        public Integer getSessionTtlSeconds() {
            return this.sessionTtlSeconds;
        }

    }

    public static class GetManagedAgentResponseBodyDataRuntimeSessionPolicy extends TeaModel {
        /**
         * <p>The name of the HTTP header used for session affinity. This takes effect when sessionPolicy.type is set to ISOLATED_HEADER_FIELD.</p>
         * 
         * <strong>example:</strong>
         * <p>X-Session-Id</p>
         */
        @NameInMap("headerName")
        public String headerName;

        /**
         * <p>The session policy type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>DISABLED</p>
         */
        @NameInMap("type")
        public String type;

        public static GetManagedAgentResponseBodyDataRuntimeSessionPolicy build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataRuntimeSessionPolicy self = new GetManagedAgentResponseBodyDataRuntimeSessionPolicy();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataRuntimeSessionPolicy setHeaderName(String headerName) {
            this.headerName = headerName;
            return this;
        }
        public String getHeaderName() {
            return this.headerName;
        }

        public GetManagedAgentResponseBodyDataRuntimeSessionPolicy setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetManagedAgentResponseBodyDataRuntime extends TeaModel {
        /**
         * <p>The compute configuration.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("compute")
        public GetManagedAgentResponseBodyDataRuntimeCompute compute;

        /**
         * <p>The sandbox auto-scaling and session configuration.</p>
         */
        @NameInMap("hpa")
        public GetManagedAgentResponseBodyDataRuntimeHpa hpa;

        /**
         * <p>The session policy configuration.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("sessionPolicy")
        public GetManagedAgentResponseBodyDataRuntimeSessionPolicy sessionPolicy;

        public static GetManagedAgentResponseBodyDataRuntime build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataRuntime self = new GetManagedAgentResponseBodyDataRuntime();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataRuntime setCompute(GetManagedAgentResponseBodyDataRuntimeCompute compute) {
            this.compute = compute;
            return this;
        }
        public GetManagedAgentResponseBodyDataRuntimeCompute getCompute() {
            return this.compute;
        }

        public GetManagedAgentResponseBodyDataRuntime setHpa(GetManagedAgentResponseBodyDataRuntimeHpa hpa) {
            this.hpa = hpa;
            return this;
        }
        public GetManagedAgentResponseBodyDataRuntimeHpa getHpa() {
            return this.hpa;
        }

        public GetManagedAgentResponseBodyDataRuntime setSessionPolicy(GetManagedAgentResponseBodyDataRuntimeSessionPolicy sessionPolicy) {
            this.sessionPolicy = sessionPolicy;
            return this;
        }
        public GetManagedAgentResponseBodyDataRuntimeSessionPolicy getSessionPolicy() {
            return this.sessionPolicy;
        }

    }

    public static class GetManagedAgentResponseBodyDataSkillsVersionSelector extends TeaModel {
        /**
         * <p>The type of the version selector. Valid values: LABEL (selects by tag) and VERSION (selects by specific version).</p>
         * 
         * <strong>example:</strong>
         * <p>LABEL</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The value of the selector. For LABEL, it is the tag name (such as latest). For VERSION, it is the specific version number.</p>
         * 
         * <strong>example:</strong>
         * <p>latest</p>
         */
        @NameInMap("value")
        public String value;

        public static GetManagedAgentResponseBodyDataSkillsVersionSelector build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataSkillsVersionSelector self = new GetManagedAgentResponseBodyDataSkillsVersionSelector();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataSkillsVersionSelector setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public GetManagedAgentResponseBodyDataSkillsVersionSelector setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class GetManagedAgentResponseBodyDataSkills extends TeaModel {
        /**
         * <p>The effective version at runtime. This field is read-only.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("appliedVersion")
        public String appliedVersion;

        /**
         * <p>Indicates whether the skill is from a fixed template. This field is read-only, and template items cannot be removed.</p>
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
         * <p>The source type of the skill. Valid values: REFERENCE (references an AI Registry asset) and STATIC (statically provided with the deployment artifact).</p>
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
         * <p>The version selector for the skill reference. Supports LABEL for tags and VERSION for specific versions. If omitted, LABEL/latest is used. Selectors are not provided for STATIC sources.</p>
         */
        @NameInMap("versionSelector")
        public GetManagedAgentResponseBodyDataSkillsVersionSelector versionSelector;

        public static GetManagedAgentResponseBodyDataSkills build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataSkills self = new GetManagedAgentResponseBodyDataSkills();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataSkills setAppliedVersion(String appliedVersion) {
            this.appliedVersion = appliedVersion;
            return this;
        }
        public String getAppliedVersion() {
            return this.appliedVersion;
        }

        public GetManagedAgentResponseBodyDataSkills setFromTemplate(Boolean fromTemplate) {
            this.fromTemplate = fromTemplate;
            return this;
        }
        public Boolean getFromTemplate() {
            return this.fromTemplate;
        }

        public GetManagedAgentResponseBodyDataSkills setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetManagedAgentResponseBodyDataSkills setResolvedVersion(String resolvedVersion) {
            this.resolvedVersion = resolvedVersion;
            return this;
        }
        public String getResolvedVersion() {
            return this.resolvedVersion;
        }

        public GetManagedAgentResponseBodyDataSkills setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public GetManagedAgentResponseBodyDataSkills setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

        public GetManagedAgentResponseBodyDataSkills setVersionSelector(GetManagedAgentResponseBodyDataSkillsVersionSelector versionSelector) {
            this.versionSelector = versionSelector;
            return this;
        }
        public GetManagedAgentResponseBodyDataSkillsVersionSelector getVersionSelector() {
            return this.versionSelector;
        }

    }

    public static class GetManagedAgentResponseBodyDataSubAgentsSkills extends TeaModel {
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

        public static GetManagedAgentResponseBodyDataSubAgentsSkills build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataSubAgentsSkills self = new GetManagedAgentResponseBodyDataSubAgentsSkills();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataSubAgentsSkills setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetManagedAgentResponseBodyDataSubAgentsSkills setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class GetManagedAgentResponseBodyDataSubAgents extends TeaModel {
        /**
         * <p>The instruction of the sub-agent.</p>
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
         * <p>The list of sub-agent skills.</p>
         */
        @NameInMap("skills")
        public java.util.List<GetManagedAgentResponseBodyDataSubAgentsSkills> skills;

        public static GetManagedAgentResponseBodyDataSubAgents build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataSubAgents self = new GetManagedAgentResponseBodyDataSubAgents();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataSubAgents setInstruction(String instruction) {
            this.instruction = instruction;
            return this;
        }
        public String getInstruction() {
            return this.instruction;
        }

        public GetManagedAgentResponseBodyDataSubAgents setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetManagedAgentResponseBodyDataSubAgents setSkills(java.util.List<GetManagedAgentResponseBodyDataSubAgentsSkills> skills) {
            this.skills = skills;
            return this;
        }
        public java.util.List<GetManagedAgentResponseBodyDataSubAgentsSkills> getSkills() {
            return this.skills;
        }

    }

    public static class GetManagedAgentResponseBodyDataTemplateAiRegistry extends TeaModel {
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
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("version")
        public String version;

        public static GetManagedAgentResponseBodyDataTemplateAiRegistry build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataTemplateAiRegistry self = new GetManagedAgentResponseBodyDataTemplateAiRegistry();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataTemplateAiRegistry setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetManagedAgentResponseBodyDataTemplateAiRegistry setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class GetManagedAgentResponseBodyDataTemplate extends TeaModel {
        /**
         * <p>The AI registry template configuration.</p>
         */
        @NameInMap("aiRegistry")
        public GetManagedAgentResponseBodyDataTemplateAiRegistry aiRegistry;

        public static GetManagedAgentResponseBodyDataTemplate build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataTemplate self = new GetManagedAgentResponseBodyDataTemplate();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataTemplate setAiRegistry(GetManagedAgentResponseBodyDataTemplateAiRegistry aiRegistry) {
            this.aiRegistry = aiRegistry;
            return this;
        }
        public GetManagedAgentResponseBodyDataTemplateAiRegistry getAiRegistry() {
            return this.aiRegistry;
        }

    }

    public static class GetManagedAgentResponseBodyDataTools extends TeaModel {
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

        public static GetManagedAgentResponseBodyDataTools build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyDataTools self = new GetManagedAgentResponseBodyDataTools();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyDataTools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetManagedAgentResponseBodyDataTools setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetManagedAgentResponseBodyData extends TeaModel {
        /**
         * <p>The inbound access method.</p>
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
         * <p>The NAS storage mount configuration. Currently, the AgenticFS type is supported, which is used to mount file directories in access points to agent runtime instances. A maximum of 10 NAS mounts are allowed in total with ossMounts.</p>
         */
        @NameInMap("agenticFsMounts")
        public java.util.List<GetManagedAgentResponseBodyDataAgenticFsMounts> agenticFsMounts;

        /**
         * <p>The explicitly configured skills.</p>
         */
        @NameInMap("configuredSkills")
        public java.util.List<GetManagedAgentResponseBodyDataConfiguredSkills> configuredSkills;

        /**
         * <p>The accepted target configuration of the managed agent, which does not indicate that the runtime configuration has taken effect. The detail responses of CreateManagedAgent, UpdateManagedAgent, and GetManagedAgent use this field. The configuration in a fixed version represents the configuration snapshot saved for that version. A returned object with enabled:false indicates that the configuration is disabled. A missing entire object indicates that the response does not provide the configuration.</p>
         */
        @NameInMap("contextConfiguration")
        public GetManagedAgentResponseBodyDataContextConfiguration contextConfiguration;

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
         * <p>Read-only. It is provided only by GetManagedAgent when an effective version exists, corresponding to the configuration snapshot of effectiveSpecVersion. When a new version is being prepared or fails to be released, it remains the original effective configuration. It is not returned before the first time it takes effect, or in the configuration of CreateManagedAgent, UpdateManagedAgent, and fixed versions. Omission does not mean it is disabled, and the client cannot automatically supplement it as enabled:false.</p>
         */
        @NameInMap("effectiveContextConfiguration")
        public GetManagedAgentResponseBodyDataEffectiveContextConfiguration effectiveContextConfiguration;

        /**
         * <p>The environment configuration information.</p>
         */
        @NameInMap("environment")
        public GetManagedAgentResponseBodyDataEnvironment environment;

        /**
         * <p>The agent runtime framework.</p>
         */
        @NameInMap("harness")
        public GetManagedAgentResponseBodyDataHarness harness;

        /**
         * <p>The saved human-in-the-loop (HITL) configuration of the managed agent. The CreateManagedAgent, UpdateManagedAgent, and GetManagedAgent operations return askUser.enabled through this field. A missing object or a null value does not mean it is explicitly disabled. This field does not indicate that the runtime configuration has taken effect.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("hitl")
        public GetManagedAgentResponseBodyDataHitl hitl;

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
         * <p>The status of the latest version.</p>
         * 
         * <strong>example:</strong>
         * <p>succeeded</p>
         */
        @NameInMap("latestVersionStatus")
        public String latestVersionStatus;

        /**
         * <p>The saved memory scope configuration (memory.scope) of the managed agent, which is returned by the CreateManagedAgent, UpdateManagedAgent, and GetManagedAgent operations. This field reflects the target configuration saved in the control plane and does not indicate that the runtime configuration has taken effect.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("memory")
        public GetManagedAgentResponseBodyDataMemory memory;

        /**
         * <p>The model configuration information.</p>
         */
        @NameInMap("model")
        public GetManagedAgentResponseBodyDataModel model;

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
        public GetManagedAgentResponseBodyDataNetwork network;

        /**
         * <p>The list of OSS mounts, up to 10 items.</p>
         */
        @NameInMap("ossMounts")
        public java.util.List<GetManagedAgentResponseBodyDataOssMounts> ossMounts;

        /**
         * <p>The prompt variable declarations.</p>
         */
        @NameInMap("promptVariables")
        public java.util.List<GetManagedAgentResponseBodyDataPromptVariables> promptVariables;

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
        public GetManagedAgentResponseBodyDataRuntime runtime;

        /**
         * <p>The number of managed Harness Agent instances by sandbox phase. Current keys: PENDING (creating or initializing), RUNNING (running), HIBERNATING (hibernating), HIBERNATED (hibernated), RESUMING (resuming), TERMINATING (terminating), and FAILED (failed during runtime). Only phases that actually occur are returned, and missing keys are treated as 0. This field is a dynamic map and new keys may be added in the future. The frontend can use FAILED &gt; 0 to determine whether abnormal instances exist.</p>
         */
        @NameInMap("sandboxPhaseCounts")
        public java.util.Map<String, Long> sandboxPhaseCounts;

        /**
         * <p>The list of skill configurations.</p>
         */
        @NameInMap("skills")
        public java.util.List<GetManagedAgentResponseBodyDataSkills> skills;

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
        public java.util.List<GetManagedAgentResponseBodyDataSubAgents> subAgents;

        /**
         * <p>The template configuration information.</p>
         */
        @NameInMap("template")
        public GetManagedAgentResponseBodyDataTemplate template;

        /**
         * <p>The list of tool configurations.</p>
         */
        @NameInMap("tools")
        public java.util.List<GetManagedAgentResponseBodyDataTools> tools;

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

        public static GetManagedAgentResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetManagedAgentResponseBodyData self = new GetManagedAgentResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetManagedAgentResponseBodyData setAccessMode(String accessMode) {
            this.accessMode = accessMode;
            return this;
        }
        public String getAccessMode() {
            return this.accessMode;
        }

        public GetManagedAgentResponseBodyData setAccessScope(String accessScope) {
            this.accessScope = accessScope;
            return this;
        }
        public String getAccessScope() {
            return this.accessScope;
        }

        public GetManagedAgentResponseBodyData setAgentId(String agentId) {
            this.agentId = agentId;
            return this;
        }
        public String getAgentId() {
            return this.agentId;
        }

        public GetManagedAgentResponseBodyData setAgenticFsMounts(java.util.List<GetManagedAgentResponseBodyDataAgenticFsMounts> agenticFsMounts) {
            this.agenticFsMounts = agenticFsMounts;
            return this;
        }
        public java.util.List<GetManagedAgentResponseBodyDataAgenticFsMounts> getAgenticFsMounts() {
            return this.agenticFsMounts;
        }

        public GetManagedAgentResponseBodyData setConfiguredSkills(java.util.List<GetManagedAgentResponseBodyDataConfiguredSkills> configuredSkills) {
            this.configuredSkills = configuredSkills;
            return this;
        }
        public java.util.List<GetManagedAgentResponseBodyDataConfiguredSkills> getConfiguredSkills() {
            return this.configuredSkills;
        }

        public GetManagedAgentResponseBodyData setContextConfiguration(GetManagedAgentResponseBodyDataContextConfiguration contextConfiguration) {
            this.contextConfiguration = contextConfiguration;
            return this;
        }
        public GetManagedAgentResponseBodyDataContextConfiguration getContextConfiguration() {
            return this.contextConfiguration;
        }

        public GetManagedAgentResponseBodyData setCreateMode(String createMode) {
            this.createMode = createMode;
            return this;
        }
        public String getCreateMode() {
            return this.createMode;
        }

        public GetManagedAgentResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetManagedAgentResponseBodyData setDeployType(String deployType) {
            this.deployType = deployType;
            return this;
        }
        public String getDeployType() {
            return this.deployType;
        }

        public GetManagedAgentResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetManagedAgentResponseBodyData setEffectiveContextConfiguration(GetManagedAgentResponseBodyDataEffectiveContextConfiguration effectiveContextConfiguration) {
            this.effectiveContextConfiguration = effectiveContextConfiguration;
            return this;
        }
        public GetManagedAgentResponseBodyDataEffectiveContextConfiguration getEffectiveContextConfiguration() {
            return this.effectiveContextConfiguration;
        }

        public GetManagedAgentResponseBodyData setEnvironment(GetManagedAgentResponseBodyDataEnvironment environment) {
            this.environment = environment;
            return this;
        }
        public GetManagedAgentResponseBodyDataEnvironment getEnvironment() {
            return this.environment;
        }

        public GetManagedAgentResponseBodyData setHarness(GetManagedAgentResponseBodyDataHarness harness) {
            this.harness = harness;
            return this;
        }
        public GetManagedAgentResponseBodyDataHarness getHarness() {
            return this.harness;
        }

        public GetManagedAgentResponseBodyData setHitl(GetManagedAgentResponseBodyDataHitl hitl) {
            this.hitl = hitl;
            return this;
        }
        public GetManagedAgentResponseBodyDataHitl getHitl() {
            return this.hitl;
        }

        public GetManagedAgentResponseBodyData setInstruction(String instruction) {
            this.instruction = instruction;
            return this;
        }
        public String getInstruction() {
            return this.instruction;
        }

        public GetManagedAgentResponseBodyData setLatestSpecVersion(Long latestSpecVersion) {
            this.latestSpecVersion = latestSpecVersion;
            return this;
        }
        public Long getLatestSpecVersion() {
            return this.latestSpecVersion;
        }

        public GetManagedAgentResponseBodyData setLatestVersionStatus(String latestVersionStatus) {
            this.latestVersionStatus = latestVersionStatus;
            return this;
        }
        public String getLatestVersionStatus() {
            return this.latestVersionStatus;
        }

        public GetManagedAgentResponseBodyData setMemory(GetManagedAgentResponseBodyDataMemory memory) {
            this.memory = memory;
            return this;
        }
        public GetManagedAgentResponseBodyDataMemory getMemory() {
            return this.memory;
        }

        public GetManagedAgentResponseBodyData setModel(GetManagedAgentResponseBodyDataModel model) {
            this.model = model;
            return this;
        }
        public GetManagedAgentResponseBodyDataModel getModel() {
            return this.model;
        }

        public GetManagedAgentResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetManagedAgentResponseBodyData setNetwork(GetManagedAgentResponseBodyDataNetwork network) {
            this.network = network;
            return this;
        }
        public GetManagedAgentResponseBodyDataNetwork getNetwork() {
            return this.network;
        }

        public GetManagedAgentResponseBodyData setOssMounts(java.util.List<GetManagedAgentResponseBodyDataOssMounts> ossMounts) {
            this.ossMounts = ossMounts;
            return this;
        }
        public java.util.List<GetManagedAgentResponseBodyDataOssMounts> getOssMounts() {
            return this.ossMounts;
        }

        public GetManagedAgentResponseBodyData setPromptVariables(java.util.List<GetManagedAgentResponseBodyDataPromptVariables> promptVariables) {
            this.promptVariables = promptVariables;
            return this;
        }
        public java.util.List<GetManagedAgentResponseBodyDataPromptVariables> getPromptVariables() {
            return this.promptVariables;
        }

        public GetManagedAgentResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetManagedAgentResponseBodyData setRuntime(GetManagedAgentResponseBodyDataRuntime runtime) {
            this.runtime = runtime;
            return this;
        }
        public GetManagedAgentResponseBodyDataRuntime getRuntime() {
            return this.runtime;
        }

        public GetManagedAgentResponseBodyData setSandboxPhaseCounts(java.util.Map<String, Long> sandboxPhaseCounts) {
            this.sandboxPhaseCounts = sandboxPhaseCounts;
            return this;
        }
        public java.util.Map<String, Long> getSandboxPhaseCounts() {
            return this.sandboxPhaseCounts;
        }

        public GetManagedAgentResponseBodyData setSkills(java.util.List<GetManagedAgentResponseBodyDataSkills> skills) {
            this.skills = skills;
            return this;
        }
        public java.util.List<GetManagedAgentResponseBodyDataSkills> getSkills() {
            return this.skills;
        }

        public GetManagedAgentResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetManagedAgentResponseBodyData setSubAgents(java.util.List<GetManagedAgentResponseBodyDataSubAgents> subAgents) {
            this.subAgents = subAgents;
            return this;
        }
        public java.util.List<GetManagedAgentResponseBodyDataSubAgents> getSubAgents() {
            return this.subAgents;
        }

        public GetManagedAgentResponseBodyData setTemplate(GetManagedAgentResponseBodyDataTemplate template) {
            this.template = template;
            return this;
        }
        public GetManagedAgentResponseBodyDataTemplate getTemplate() {
            return this.template;
        }

        public GetManagedAgentResponseBodyData setTools(java.util.List<GetManagedAgentResponseBodyDataTools> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<GetManagedAgentResponseBodyDataTools> getTools() {
            return this.tools;
        }

        public GetManagedAgentResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public GetManagedAgentResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}

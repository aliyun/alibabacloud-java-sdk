// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateManagedAgentRequest extends TeaModel {
    /**
     * <p>The request body.</p>
     */
    @NameInMap("body")
    public CreateManagedAgentRequestBody body;

    /**
     * <p>The reserved query parameter. The backend does not currently provide idempotency guarantees, such as deduplication or recovery of the original processing result based on this identifier.</p>
     * 
     * <strong>example:</strong>
     * <p>client-token-1</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static CreateManagedAgentRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateManagedAgentRequest self = new CreateManagedAgentRequest();
        return TeaModel.build(map, self);
    }

    public CreateManagedAgentRequest setBody(CreateManagedAgentRequestBody body) {
        this.body = body;
        return this;
    }
    public CreateManagedAgentRequestBody getBody() {
        return this.body;
    }

    public CreateManagedAgentRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public static class CreateManagedAgentRequestBodyAgenticFsMounts extends TeaModel {
        /**
         * <p>The absolute mount path in the container, such as /data/train. Mount targets cannot be duplicated or form parent-child overwrites, and must avoid platform-reserved directories.</p>
         * 
         * <strong>example:</strong>
         * <p>/mnt/agenticfs/data</p>
         */
        @NameInMap("mountPath")
        public String mountPath;

        /**
         * <p>The existing non-empty relative directory under the access point. This is a required field validated by the backend for each mount item. Root directories, absolute paths, or parent directory segments are not allowed.</p>
         * 
         * <strong>example:</strong>
         * <p>workspace/data</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>Specifies whether to mount the directory in read-only mode. If this field is omitted, the default value is false. This is not the read-only policy of the RAM role.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("readOnly")
        public Boolean readOnly;

        /**
         * <p>The access point domain name. This is a required field validated by the backend for each mount item. It does not contain a protocol, port, or path. Use the DomainName value from the NAS ListAccessPoints response.</p>
         * 
         * <strong>example:</strong>
         * <p>ap-0123456789abcdef0.0123456789-vlm36.cn-hangzhou.nas.aliyuncs.com</p>
         */
        @NameInMap("server")
        public String server;

        public static CreateManagedAgentRequestBodyAgenticFsMounts build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyAgenticFsMounts self = new CreateManagedAgentRequestBodyAgenticFsMounts();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyAgenticFsMounts setMountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }
        public String getMountPath() {
            return this.mountPath;
        }

        public CreateManagedAgentRequestBodyAgenticFsMounts setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public CreateManagedAgentRequestBodyAgenticFsMounts setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }
        public Boolean getReadOnly() {
            return this.readOnly;
        }

        public CreateManagedAgentRequestBodyAgenticFsMounts setServer(String server) {
            this.server = server;
            return this;
        }
        public String getServer() {
            return this.server;
        }

    }

    public static class CreateManagedAgentRequestBodyContextConfigurationBindings extends TeaModel {
        /**
         * <p>The required field validated by the backend for each binding item. Null, blank, or control characters are not accepted. The backend removes leading and trailing spaces first, and then validates that the length is 1 to 128 characters. The first character must be a letter or digit. The remaining characters can contain letters, digits, periods, hyphens, or underscores. Only resources in the current workspace can be referenced.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-example</p>
         */
        @NameInMap("resourceId")
        public String resourceId;

        /**
         * <p>The required field validated by the backend for each binding item. Only KNOWLEDGE_BASE or DATA_CONNECTOR is accepted. The value is case-sensitive. Null or blank values are not accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>KNOWLEDGE_BASE</p>
         */
        @NameInMap("type")
        public String type;

        public static CreateManagedAgentRequestBodyContextConfigurationBindings build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyContextConfigurationBindings self = new CreateManagedAgentRequestBodyContextConfigurationBindings();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyContextConfigurationBindings setResourceId(String resourceId) {
            this.resourceId = resourceId;
            return this;
        }
        public String getResourceId() {
            return this.resourceId;
        }

        public CreateManagedAgentRequestBodyContextConfigurationBindings setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateManagedAgentRequestBodyContextConfiguration extends TeaModel {
        /**
         * <p>The optional array. Null or null items are not accepted. Each item allows only type and resourceId. The combination of the same type and normalized resource ID cannot be duplicated. If this field is omitted during creation, no selection is made. If this field is omitted during an update, the original selection is retained. A non-empty array replaces the entire selection. An empty array can clear the selection only when the merged enabled value is false. To disable and clear the selection at the same time, you can pass enabled:false and bindings:[]. Explicitly submitted non-empty selections validate resource ownership and readiness status, including selections saved when disabled.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("bindings")
        public java.util.List<CreateManagedAgentRequestBodyContextConfigurationBindings> bindings;

        /**
         * <p>The optional Boolean value. Null is not accepted. If this field is omitted during creation, the value is false. If this field is omitted during an update, the current value is retained and cannot be automatically populated as false by the client. When updated to true, saved bindings can be reused. The merged enabled configuration must contain at least one resource. When updated to false, the feature is only disabled and the original resource selection is not cleared.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static CreateManagedAgentRequestBodyContextConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyContextConfiguration self = new CreateManagedAgentRequestBodyContextConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyContextConfiguration setBindings(java.util.List<CreateManagedAgentRequestBodyContextConfigurationBindings> bindings) {
            this.bindings = bindings;
            return this;
        }
        public java.util.List<CreateManagedAgentRequestBodyContextConfigurationBindings> getBindings() {
            return this.bindings;
        }

        public CreateManagedAgentRequestBodyContextConfiguration setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class CreateManagedAgentRequestBodyEnvironmentCredentialReferences extends TeaModel {
        /**
         * <p>The credential ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cred-1</p>
         */
        @NameInMap("credentialId")
        public String credentialId;

        public static CreateManagedAgentRequestBodyEnvironmentCredentialReferences build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyEnvironmentCredentialReferences self = new CreateManagedAgentRequestBodyEnvironmentCredentialReferences();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyEnvironmentCredentialReferences setCredentialId(String credentialId) {
            this.credentialId = credentialId;
            return this;
        }
        public String getCredentialId() {
            return this.credentialId;
        }

    }

    public static class CreateManagedAgentRequestBodyEnvironmentVariables extends TeaModel {
        /**
         * <p>The environment variable name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>API_KEY</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The environment variable value.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sk-xxxx</p>
         */
        @NameInMap("value")
        public String value;

        public static CreateManagedAgentRequestBodyEnvironmentVariables build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyEnvironmentVariables self = new CreateManagedAgentRequestBodyEnvironmentVariables();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyEnvironmentVariables setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateManagedAgentRequestBodyEnvironmentVariables setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateManagedAgentRequestBodyEnvironment extends TeaModel {
        /**
         * <p>The list of credential references.</p>
         */
        @NameInMap("credentialReferences")
        public java.util.List<CreateManagedAgentRequestBodyEnvironmentCredentialReferences> credentialReferences;

        /**
         * <p>The list of environment variables.</p>
         */
        @NameInMap("variables")
        public java.util.List<CreateManagedAgentRequestBodyEnvironmentVariables> variables;

        public static CreateManagedAgentRequestBodyEnvironment build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyEnvironment self = new CreateManagedAgentRequestBodyEnvironment();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyEnvironment setCredentialReferences(java.util.List<CreateManagedAgentRequestBodyEnvironmentCredentialReferences> credentialReferences) {
            this.credentialReferences = credentialReferences;
            return this;
        }
        public java.util.List<CreateManagedAgentRequestBodyEnvironmentCredentialReferences> getCredentialReferences() {
            return this.credentialReferences;
        }

        public CreateManagedAgentRequestBodyEnvironment setVariables(java.util.List<CreateManagedAgentRequestBodyEnvironmentVariables> variables) {
            this.variables = variables;
            return this;
        }
        public java.util.List<CreateManagedAgentRequestBodyEnvironmentVariables> getVariables() {
            return this.variables;
        }

    }

    public static class CreateManagedAgentRequestBodyHarnessConfiguration extends TeaModel {
        /**
         * <p>The account key record ID in the qodercli connector. You can query this ID by calling the ListConnectors operation. This is not the original key. This field can be omitted if there is only one record, but must be specified if there are multiple records. Do not specify this field for qwenpaw.</p>
         * 
         * <strong>example:</strong>
         * <p>key-example</p>
         */
        @NameInMap("connectorServiceAccountKey")
        public String connectorServiceAccountKey;

        /**
         * <p>The connector account name bound to qodercli. Do not specify this field for qwenpaw.</p>
         * 
         * <strong>example:</strong>
         * <p>my-connector-key</p>
         */
        @NameInMap("connectorServiceAccountName")
        public String connectorServiceAccountName;

        public static CreateManagedAgentRequestBodyHarnessConfiguration build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyHarnessConfiguration self = new CreateManagedAgentRequestBodyHarnessConfiguration();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyHarnessConfiguration setConnectorServiceAccountKey(String connectorServiceAccountKey) {
            this.connectorServiceAccountKey = connectorServiceAccountKey;
            return this;
        }
        public String getConnectorServiceAccountKey() {
            return this.connectorServiceAccountKey;
        }

        public CreateManagedAgentRequestBodyHarnessConfiguration setConnectorServiceAccountName(String connectorServiceAccountName) {
            this.connectorServiceAccountName = connectorServiceAccountName;
            return this;
        }
        public String getConnectorServiceAccountName() {
            return this.connectorServiceAccountName;
        }

    }

    public static class CreateManagedAgentRequestBodyHarness extends TeaModel {
        /**
         * <p>The runtime framework configuration.</p>
         */
        @NameInMap("configuration")
        public CreateManagedAgentRequestBodyHarnessConfiguration configuration;

        /**
         * <p>The runtime framework type. This field is required when harness is provided. Valid values: qwenpaw and qodercli.</p>
         * 
         * <strong>example:</strong>
         * <p>qodercli</p>
         */
        @NameInMap("type")
        public String type;

        public static CreateManagedAgentRequestBodyHarness build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyHarness self = new CreateManagedAgentRequestBodyHarness();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyHarness setConfiguration(CreateManagedAgentRequestBodyHarnessConfiguration configuration) {
            this.configuration = configuration;
            return this;
        }
        public CreateManagedAgentRequestBodyHarnessConfiguration getConfiguration() {
            return this.configuration;
        }

        public CreateManagedAgentRequestBodyHarness setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateManagedAgentRequestBodyHitlAskUser extends TeaModel {
        /**
         * <p>Specifies whether to allow the agent to confirm details or collect required information through a form when executing a task. A value of true indicates that the feature is enabled. A value of false indicates that the feature is explicitly disabled. If this field is omitted or set to null, it is unspecified and cannot be automatically converted to false.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static CreateManagedAgentRequestBodyHitlAskUser build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyHitlAskUser self = new CreateManagedAgentRequestBodyHitlAskUser();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyHitlAskUser setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class CreateManagedAgentRequestBodyHitl extends TeaModel {
        /**
         * <p>The optional agent question configuration. An empty object or null is allowed. The default value of enabled is not automatically populated.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("askUser")
        public CreateManagedAgentRequestBodyHitlAskUser askUser;

        public static CreateManagedAgentRequestBodyHitl build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyHitl self = new CreateManagedAgentRequestBodyHitl();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyHitl setAskUser(CreateManagedAgentRequestBodyHitlAskUser askUser) {
            this.askUser = askUser;
            return this;
        }
        public CreateManagedAgentRequestBodyHitlAskUser getAskUser() {
            return this.askUser;
        }

    }

    public static class CreateManagedAgentRequestBodyModelQuota extends TeaModel {
        /**
         * <p>Specifies whether to enable the token quota. If this field is not specified, the default value is true. A value of false indicates that the quota is disabled and existing quota rules are deleted.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The quota limit type. This field is required and validated by the backend when the quota is enabled. Fixed value: token.</p>
         * 
         * <strong>example:</strong>
         * <p>token</p>
         */
        @NameInMap("limitType")
        public String limitType;

        /**
         * <p>The statistical period for the quota. This field is required and validated by the backend when the quota is enabled. Valid values: day and month.</p>
         * 
         * <strong>example:</strong>
         * <p>day</p>
         */
        @NameInMap("periodType")
        public String periodType;

        /**
         * <p>The maximum number of tokens that can be consumed in a single period. This field is required and validated by the backend when the quota is enabled. The value must be greater than 0.</p>
         * 
         * <strong>example:</strong>
         * <p>1000000</p>
         */
        @NameInMap("usageLimit")
        public Long usageLimit;

        public static CreateManagedAgentRequestBodyModelQuota build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyModelQuota self = new CreateManagedAgentRequestBodyModelQuota();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyModelQuota setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CreateManagedAgentRequestBodyModelQuota setLimitType(String limitType) {
            this.limitType = limitType;
            return this;
        }
        public String getLimitType() {
            return this.limitType;
        }

        public CreateManagedAgentRequestBodyModelQuota setPeriodType(String periodType) {
            this.periodType = periodType;
            return this;
        }
        public String getPeriodType() {
            return this.periodType;
        }

        public CreateManagedAgentRequestBodyModelQuota setUsageLimit(Long usageLimit) {
            this.usageLimit = usageLimit;
            return this;
        }
        public Long getUsageLimit() {
            return this.usageLimit;
        }

    }

    public static class CreateManagedAgentRequestBodyModel extends TeaModel {
        /**
         * <p>For qwenpaw, use the workspace model connection ID. For qodercli, use the available model identifier returned by ListConnectorModels.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>mc-1</p>
         */
        @NameInMap("modelConnectionId")
        public String modelConnectionId;

        /**
         * <p>For qwenpaw, use the name of the upstream model created under the model connection. This field is required. For qodercli, this field can be omitted.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen-max</p>
         */
        @NameInMap("modelName")
        public String modelName;

        /**
         * <p>The model token quota configuration. If this field is not passed, no quota is configured.</p>
         */
        @NameInMap("quota")
        public CreateManagedAgentRequestBodyModelQuota quota;

        /**
         * <p>Valid values: off, low, medium, high, xhigh, and max. If this field is not passed or is set to null during creation, the default value is used. When the model configuration is submitted for an update, if the thinking level is not passed or is set to null, it is restored to the default value. Except for off, which is converted to none, the value is passed to the runtime framework as is. The system does not validate model support or automatically downgrade the level. If the model does not support the specified level, adjust the level.</p>
         * 
         * <strong>example:</strong>
         * <p>high</p>
         */
        @NameInMap("thinkingLevel")
        public String thinkingLevel;

        public static CreateManagedAgentRequestBodyModel build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyModel self = new CreateManagedAgentRequestBodyModel();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyModel setModelConnectionId(String modelConnectionId) {
            this.modelConnectionId = modelConnectionId;
            return this;
        }
        public String getModelConnectionId() {
            return this.modelConnectionId;
        }

        public CreateManagedAgentRequestBodyModel setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public CreateManagedAgentRequestBodyModel setQuota(CreateManagedAgentRequestBodyModelQuota quota) {
            this.quota = quota;
            return this;
        }
        public CreateManagedAgentRequestBodyModelQuota getQuota() {
            return this.quota;
        }

        public CreateManagedAgentRequestBodyModel setThinkingLevel(String thinkingLevel) {
            this.thinkingLevel = thinkingLevel;
            return this;
        }
        public String getThinkingLevel() {
            return this.thinkingLevel;
        }

    }

    public static class CreateManagedAgentRequestBodyNetworkAccessInternet extends TeaModel {
        /**
         * <p>Specifies whether to allow access to the Internet.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static CreateManagedAgentRequestBodyNetworkAccessInternet build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyNetworkAccessInternet self = new CreateManagedAgentRequestBodyNetworkAccessInternet();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyNetworkAccessInternet setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class CreateManagedAgentRequestBodyNetworkAccessVpc extends TeaModel {
        /**
         * <p>Specifies whether to allow access to the VPC.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static CreateManagedAgentRequestBodyNetworkAccessVpc build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyNetworkAccessVpc self = new CreateManagedAgentRequestBodyNetworkAccessVpc();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyNetworkAccessVpc setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class CreateManagedAgentRequestBodyNetwork extends TeaModel {
        /**
         * <p>The public network access configuration.</p>
         */
        @NameInMap("accessInternet")
        public CreateManagedAgentRequestBodyNetworkAccessInternet accessInternet;

        /**
         * <p>The VPC access configuration.</p>
         */
        @NameInMap("accessVpc")
        public CreateManagedAgentRequestBodyNetworkAccessVpc accessVpc;

        public static CreateManagedAgentRequestBodyNetwork build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyNetwork self = new CreateManagedAgentRequestBodyNetwork();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyNetwork setAccessInternet(CreateManagedAgentRequestBodyNetworkAccessInternet accessInternet) {
            this.accessInternet = accessInternet;
            return this;
        }
        public CreateManagedAgentRequestBodyNetworkAccessInternet getAccessInternet() {
            return this.accessInternet;
        }

        public CreateManagedAgentRequestBodyNetwork setAccessVpc(CreateManagedAgentRequestBodyNetworkAccessVpc accessVpc) {
            this.accessVpc = accessVpc;
            return this;
        }
        public CreateManagedAgentRequestBodyNetworkAccessVpc getAccessVpc() {
            return this.accessVpc;
        }

    }

    public static class CreateManagedAgentRequestBodyOssMounts extends TeaModel {
        /**
         * <p>The name of the OSS bucket. This field is required for each mount item and is validated by the backend.</p>
         * 
         * <strong>example:</strong>
         * <p>bucket-001</p>
         */
        @NameInMap("bucketName")
        public String bucketName;

        /**
         * <p>The absolute mount path in the container, such as /data/train. Mount targets cannot be duplicated or form parent-child overwrites, and must avoid platform-reserved directories.</p>
         * 
         * <strong>example:</strong>
         * <p>/mnt/oss/datasets</p>
         */
        @NameInMap("mountPath")
        public String mountPath;

        /**
         * <p>The non-empty relative directory prefix of the object in the bucket. This field is required for each mount item.</p>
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

        public static CreateManagedAgentRequestBodyOssMounts build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyOssMounts self = new CreateManagedAgentRequestBodyOssMounts();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyOssMounts setBucketName(String bucketName) {
            this.bucketName = bucketName;
            return this;
        }
        public String getBucketName() {
            return this.bucketName;
        }

        public CreateManagedAgentRequestBodyOssMounts setMountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }
        public String getMountPath() {
            return this.mountPath;
        }

        public CreateManagedAgentRequestBodyOssMounts setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public CreateManagedAgentRequestBodyOssMounts setReadOnly(Boolean readOnly) {
            this.readOnly = readOnly;
            return this;
        }
        public Boolean getReadOnly() {
            return this.readOnly;
        }

    }

    public static class CreateManagedAgentRequestBodyPromptVariables extends TeaModel {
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

        public static CreateManagedAgentRequestBodyPromptVariables build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyPromptVariables self = new CreateManagedAgentRequestBodyPromptVariables();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyPromptVariables setDefaultValue(String defaultValue) {
            this.defaultValue = defaultValue;
            return this;
        }
        public String getDefaultValue() {
            return this.defaultValue;
        }

        public CreateManagedAgentRequestBodyPromptVariables setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateManagedAgentRequestBodyPromptVariables setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

    }

    public static class CreateManagedAgentRequestBodyRuntimeCompute extends TeaModel {
        /**
         * <p>The compute specification.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>STANDARD</p>
         */
        @NameInMap("computeClass")
        public String computeClass;

        public static CreateManagedAgentRequestBodyRuntimeCompute build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyRuntimeCompute self = new CreateManagedAgentRequestBodyRuntimeCompute();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyRuntimeCompute setComputeClass(String computeClass) {
            this.computeClass = computeClass;
            return this;
        }
        public String getComputeClass() {
            return this.computeClass;
        }

    }

    public static class CreateManagedAgentRequestBodyRuntimeHpa extends TeaModel {
        /**
         * <p>Specifies whether to enable elastic scaling. Default value: false.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The maximum number of concurrent sessions allowed per instance. Valid values: 1 to 20. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("maxConcurrentSessionsPerSandbox")
        public Integer maxConcurrentSessionsPerSandbox;

        /**
         * <p>The maximum number of instances. Valid values: 0 to 100. Default value: 10. This value cannot be less than minSandboxCount.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("maxSandboxCount")
        public Integer maxSandboxCount;

        /**
         * <p>The minimum number of instances. Valid values: 0 to 100. Default value: 1. This value cannot be greater than maxSandboxCount.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("minSandboxCount")
        public Integer minSandboxCount;

        /**
         * <p>The maximum idle time for a session, in seconds. Valid values: 60 to 86400. Default value: 600.</p>
         * 
         * <strong>example:</strong>
         * <p>3600</p>
         */
        @NameInMap("sessionTtlSeconds")
        public Integer sessionTtlSeconds;

        public static CreateManagedAgentRequestBodyRuntimeHpa build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyRuntimeHpa self = new CreateManagedAgentRequestBodyRuntimeHpa();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyRuntimeHpa setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CreateManagedAgentRequestBodyRuntimeHpa setMaxConcurrentSessionsPerSandbox(Integer maxConcurrentSessionsPerSandbox) {
            this.maxConcurrentSessionsPerSandbox = maxConcurrentSessionsPerSandbox;
            return this;
        }
        public Integer getMaxConcurrentSessionsPerSandbox() {
            return this.maxConcurrentSessionsPerSandbox;
        }

        public CreateManagedAgentRequestBodyRuntimeHpa setMaxSandboxCount(Integer maxSandboxCount) {
            this.maxSandboxCount = maxSandboxCount;
            return this;
        }
        public Integer getMaxSandboxCount() {
            return this.maxSandboxCount;
        }

        public CreateManagedAgentRequestBodyRuntimeHpa setMinSandboxCount(Integer minSandboxCount) {
            this.minSandboxCount = minSandboxCount;
            return this;
        }
        public Integer getMinSandboxCount() {
            return this.minSandboxCount;
        }

        public CreateManagedAgentRequestBodyRuntimeHpa setSessionTtlSeconds(Integer sessionTtlSeconds) {
            this.sessionTtlSeconds = sessionTtlSeconds;
            return this;
        }
        public Integer getSessionTtlSeconds() {
            return this.sessionTtlSeconds;
        }

    }

    public static class CreateManagedAgentRequestBodyRuntimeSessionPolicy extends TeaModel {
        /**
         * <p>The name of the request header for session identification. This parameter is required when type is set to ISOLATED_HEADER_FIELD and must be a valid HTTP request header name. Do not specify this parameter for other policies.</p>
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

        public static CreateManagedAgentRequestBodyRuntimeSessionPolicy build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyRuntimeSessionPolicy self = new CreateManagedAgentRequestBodyRuntimeSessionPolicy();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyRuntimeSessionPolicy setHeaderName(String headerName) {
            this.headerName = headerName;
            return this;
        }
        public String getHeaderName() {
            return this.headerName;
        }

        public CreateManagedAgentRequestBodyRuntimeSessionPolicy setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateManagedAgentRequestBodyRuntime extends TeaModel {
        /**
         * <p>The compute configuration.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("compute")
        public CreateManagedAgentRequestBodyRuntimeCompute compute;

        /**
         * <p>The elastic scaling and session configuration. Omitted fields use default values. To retain the original policy during an update, submit the complete hpa object or omit the entire runtime object.</p>
         */
        @NameInMap("hpa")
        public CreateManagedAgentRequestBodyRuntimeHpa hpa;

        /**
         * <p>The session policy configuration.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("sessionPolicy")
        public CreateManagedAgentRequestBodyRuntimeSessionPolicy sessionPolicy;

        public static CreateManagedAgentRequestBodyRuntime build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyRuntime self = new CreateManagedAgentRequestBodyRuntime();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyRuntime setCompute(CreateManagedAgentRequestBodyRuntimeCompute compute) {
            this.compute = compute;
            return this;
        }
        public CreateManagedAgentRequestBodyRuntimeCompute getCompute() {
            return this.compute;
        }

        public CreateManagedAgentRequestBodyRuntime setHpa(CreateManagedAgentRequestBodyRuntimeHpa hpa) {
            this.hpa = hpa;
            return this;
        }
        public CreateManagedAgentRequestBodyRuntimeHpa getHpa() {
            return this.hpa;
        }

        public CreateManagedAgentRequestBodyRuntime setSessionPolicy(CreateManagedAgentRequestBodyRuntimeSessionPolicy sessionPolicy) {
            this.sessionPolicy = sessionPolicy;
            return this;
        }
        public CreateManagedAgentRequestBodyRuntimeSessionPolicy getSessionPolicy() {
            return this.sessionPolicy;
        }

    }

    public static class CreateManagedAgentRequestBodySkillsVersionSelector extends TeaModel {
        /**
         * <p>The version selector type. LABEL selects by tag, and VERSION selects by specific version.</p>
         * 
         * <strong>example:</strong>
         * <p>LABEL</p>
         */
        @NameInMap("type")
        public String type;

        /**
         * <p>The selector value. For LABEL, this is the tag name, such as latest. For VERSION, this is the specific version number.</p>
         * 
         * <strong>example:</strong>
         * <p>latest</p>
         */
        @NameInMap("value")
        public String value;

        public static CreateManagedAgentRequestBodySkillsVersionSelector build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodySkillsVersionSelector self = new CreateManagedAgentRequestBodySkillsVersionSelector();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodySkillsVersionSelector setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public CreateManagedAgentRequestBodySkillsVersionSelector setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class CreateManagedAgentRequestBodySkills extends TeaModel {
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
         * <p>The skill source type. REFERENCE indicates referencing an AI Registry asset. STATIC indicates being statically provided with the deployment artifact.</p>
         * 
         * <strong>example:</strong>
         * <p>REFERENCE</p>
         */
        @NameInMap("sourceType")
        public String sourceType;

        /**
         * <p>The skill version field for backward compatibility with legacy requests. For new requests, use sourceType and versionSelector. Do not submit this field in combination with sourceType.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("version")
        public String version;

        /**
         * <p>The skill reference version selector. Supports LABEL for tags and VERSION for specific versions. If omitted, LABEL/latest is used. Selectors are not provided for STATIC sources.</p>
         */
        @NameInMap("versionSelector")
        public CreateManagedAgentRequestBodySkillsVersionSelector versionSelector;

        public static CreateManagedAgentRequestBodySkills build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodySkills self = new CreateManagedAgentRequestBodySkills();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodySkills setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateManagedAgentRequestBodySkills setSourceType(String sourceType) {
            this.sourceType = sourceType;
            return this;
        }
        public String getSourceType() {
            return this.sourceType;
        }

        public CreateManagedAgentRequestBodySkills setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

        public CreateManagedAgentRequestBodySkills setVersionSelector(CreateManagedAgentRequestBodySkillsVersionSelector versionSelector) {
            this.versionSelector = versionSelector;
            return this;
        }
        public CreateManagedAgentRequestBodySkillsVersionSelector getVersionSelector() {
            return this.versionSelector;
        }

    }

    public static class CreateManagedAgentRequestBodySubAgentsSkills extends TeaModel {
        /**
         * <p>The skill name.</p>
         * 
         * <strong>example:</strong>
         * <p>web-search</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The skill version.</p>
         * 
         * <strong>example:</strong>
         * <p>1.0.0</p>
         */
        @NameInMap("version")
        public String version;

        public static CreateManagedAgentRequestBodySubAgentsSkills build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodySubAgentsSkills self = new CreateManagedAgentRequestBodySubAgentsSkills();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodySubAgentsSkills setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateManagedAgentRequestBodySubAgentsSkills setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class CreateManagedAgentRequestBodySubAgents extends TeaModel {
        /**
         * <p>The sub-agent instruction.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Please review the code</p>
         */
        @NameInMap("instruction")
        public String instruction;

        /**
         * <p>The sub-agent name.</p>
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
        public java.util.List<CreateManagedAgentRequestBodySubAgentsSkills> skills;

        public static CreateManagedAgentRequestBodySubAgents build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodySubAgents self = new CreateManagedAgentRequestBodySubAgents();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodySubAgents setInstruction(String instruction) {
            this.instruction = instruction;
            return this;
        }
        public String getInstruction() {
            return this.instruction;
        }

        public CreateManagedAgentRequestBodySubAgents setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateManagedAgentRequestBodySubAgents setSkills(java.util.List<CreateManagedAgentRequestBodySubAgentsSkills> skills) {
            this.skills = skills;
            return this;
        }
        public java.util.List<CreateManagedAgentRequestBodySubAgentsSkills> getSkills() {
            return this.skills;
        }

    }

    public static class CreateManagedAgentRequestBodyTemplateAiRegistry extends TeaModel {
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

        public static CreateManagedAgentRequestBodyTemplateAiRegistry build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyTemplateAiRegistry self = new CreateManagedAgentRequestBodyTemplateAiRegistry();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyTemplateAiRegistry setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateManagedAgentRequestBodyTemplateAiRegistry setVersion(String version) {
            this.version = version;
            return this;
        }
        public String getVersion() {
            return this.version;
        }

    }

    public static class CreateManagedAgentRequestBodyTemplate extends TeaModel {
        /**
         * <p>The AI Registry template configuration.</p>
         */
        @NameInMap("aiRegistry")
        public CreateManagedAgentRequestBodyTemplateAiRegistry aiRegistry;

        public static CreateManagedAgentRequestBodyTemplate build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyTemplate self = new CreateManagedAgentRequestBodyTemplate();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyTemplate setAiRegistry(CreateManagedAgentRequestBodyTemplateAiRegistry aiRegistry) {
            this.aiRegistry = aiRegistry;
            return this;
        }
        public CreateManagedAgentRequestBodyTemplateAiRegistry getAiRegistry() {
            return this.aiRegistry;
        }

    }

    public static class CreateManagedAgentRequestBodyTools extends TeaModel {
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
         * <p>The tool type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>MCP</p>
         */
        @NameInMap("type")
        public String type;

        public static CreateManagedAgentRequestBodyTools build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBodyTools self = new CreateManagedAgentRequestBodyTools();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBodyTools setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateManagedAgentRequestBodyTools setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateManagedAgentRequestBody extends TeaModel {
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
         * <p>The NAS storage mount configuration. Currently, only the AgenticFS type is supported, which is used to mount file directories in access points to agent runtime instances. This is the AgenticFS directory mount list. The total number of items in this list and ossMounts cannot exceed 10. If this field is omitted or set to [] during creation, no mount is configured. If this field is omitted during an update, the original configuration is retained. If this field is set to [] during an update, the configuration is cleared. Null is not accepted.</p>
         */
        @NameInMap("agenticFsMounts")
        public java.util.List<CreateManagedAgentRequestBodyAgenticFsMounts> agenticFsMounts;

        /**
         * <p>The optional JSON object. Only enabled and bindings are allowed. Null, JSON formatted as a character string, or the legacy contextSpaceId field is not accepted. If the entire object is omitted, the server-side default configurations are used, which are typically disabled. You can pass {} or {enabled:false} to explicitly keep it disabled. If enabled is set to true, you must select at least one resource in the current workspace. Non-empty bindings validate resource ownership and readiness status even when disabled. Platform-managed context channels are not configured through common tools.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("contextConfiguration")
        public CreateManagedAgentRequestBodyContextConfiguration contextConfiguration;

        /**
         * <p>The description of the managed Harness agent.</p>
         * 
         * <strong>example:</strong>
         * <p>Agent for code review</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The environment configuration.</p>
         */
        @NameInMap("environment")
        public CreateManagedAgentRequestBodyEnvironment environment;

        /**
         * <p>The runtime framework object. If this field is omitted, the default value is qwenpaw. Supported values are qwenpaw and qodercli. The type cannot be changed after creation.</p>
         */
        @NameInMap("harness")
        public CreateManagedAgentRequestBodyHarness harness;

        /**
         * <p>The optional human-in-the-loop (HITL) configuration. You can set hitl.askUser.enabled to specify whether to allow the agent to ask questions. You must use the Boolean value true or false. If this field is omitted or set to null, this configuration is not set and no default value is automatically populated.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("hitl")
        public CreateManagedAgentRequestBodyHitl hitl;

        /**
         * <p>The agent instruction, which is used to guide the behavior of the agent.</p>
         * 
         * <strong>example:</strong>
         * <p>You are a code review assistant</p>
         */
        @NameInMap("instruction")
        public String instruction;

        /**
         * <p>The model configuration.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("model")
        public CreateManagedAgentRequestBodyModel model;

        /**
         * <p>The name of the managed Harness agent.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>my-agent</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The runtime network configuration. If provided, you must include both accessInternet.enabled and accessVpc.enabled. Actual access is subject to workspace network restrictions.</p>
         */
        @NameInMap("network")
        public CreateManagedAgentRequestBodyNetwork network;

        /**
         * <p>The list of OSS directory mounts. The total number of items in this list and agenticFsMounts cannot exceed 10. Updates replace the entire list. Pass an empty array [] to clear the list.</p>
         */
        @NameInMap("ossMounts")
        public java.util.List<CreateManagedAgentRequestBodyOssMounts> ossMounts;

        /**
         * <p>The prompt variable declarations.</p>
         */
        @NameInMap("promptVariables")
        public java.util.List<CreateManagedAgentRequestBodyPromptVariables> promptVariables;

        /**
         * <p>The runtime configuration. You must provide both compute and sessionPolicy. Omitted fields in hpa use default values.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("runtime")
        public CreateManagedAgentRequestBodyRuntime runtime;

        /**
         * <p>The list of skill configurations.</p>
         */
        @NameInMap("skills")
        public java.util.List<CreateManagedAgentRequestBodySkills> skills;

        /**
         * <p>The list of sub-agent configurations.</p>
         */
        @NameInMap("subAgents")
        public java.util.List<CreateManagedAgentRequestBodySubAgents> subAgents;

        /**
         * <p>The agent template configuration.</p>
         */
        @NameInMap("template")
        public CreateManagedAgentRequestBodyTemplate template;

        /**
         * <p>The list of tool configurations.</p>
         */
        @NameInMap("tools")
        public java.util.List<CreateManagedAgentRequestBodyTools> tools;

        public static CreateManagedAgentRequestBody build(java.util.Map<String, ?> map) throws Exception {
            CreateManagedAgentRequestBody self = new CreateManagedAgentRequestBody();
            return TeaModel.build(map, self);
        }

        public CreateManagedAgentRequestBody setAccessMode(String accessMode) {
            this.accessMode = accessMode;
            return this;
        }
        public String getAccessMode() {
            return this.accessMode;
        }

        public CreateManagedAgentRequestBody setAccessScope(String accessScope) {
            this.accessScope = accessScope;
            return this;
        }
        public String getAccessScope() {
            return this.accessScope;
        }

        public CreateManagedAgentRequestBody setAgenticFsMounts(java.util.List<CreateManagedAgentRequestBodyAgenticFsMounts> agenticFsMounts) {
            this.agenticFsMounts = agenticFsMounts;
            return this;
        }
        public java.util.List<CreateManagedAgentRequestBodyAgenticFsMounts> getAgenticFsMounts() {
            return this.agenticFsMounts;
        }

        public CreateManagedAgentRequestBody setContextConfiguration(CreateManagedAgentRequestBodyContextConfiguration contextConfiguration) {
            this.contextConfiguration = contextConfiguration;
            return this;
        }
        public CreateManagedAgentRequestBodyContextConfiguration getContextConfiguration() {
            return this.contextConfiguration;
        }

        public CreateManagedAgentRequestBody setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateManagedAgentRequestBody setEnvironment(CreateManagedAgentRequestBodyEnvironment environment) {
            this.environment = environment;
            return this;
        }
        public CreateManagedAgentRequestBodyEnvironment getEnvironment() {
            return this.environment;
        }

        public CreateManagedAgentRequestBody setHarness(CreateManagedAgentRequestBodyHarness harness) {
            this.harness = harness;
            return this;
        }
        public CreateManagedAgentRequestBodyHarness getHarness() {
            return this.harness;
        }

        public CreateManagedAgentRequestBody setHitl(CreateManagedAgentRequestBodyHitl hitl) {
            this.hitl = hitl;
            return this;
        }
        public CreateManagedAgentRequestBodyHitl getHitl() {
            return this.hitl;
        }

        public CreateManagedAgentRequestBody setInstruction(String instruction) {
            this.instruction = instruction;
            return this;
        }
        public String getInstruction() {
            return this.instruction;
        }

        public CreateManagedAgentRequestBody setModel(CreateManagedAgentRequestBodyModel model) {
            this.model = model;
            return this;
        }
        public CreateManagedAgentRequestBodyModel getModel() {
            return this.model;
        }

        public CreateManagedAgentRequestBody setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateManagedAgentRequestBody setNetwork(CreateManagedAgentRequestBodyNetwork network) {
            this.network = network;
            return this;
        }
        public CreateManagedAgentRequestBodyNetwork getNetwork() {
            return this.network;
        }

        public CreateManagedAgentRequestBody setOssMounts(java.util.List<CreateManagedAgentRequestBodyOssMounts> ossMounts) {
            this.ossMounts = ossMounts;
            return this;
        }
        public java.util.List<CreateManagedAgentRequestBodyOssMounts> getOssMounts() {
            return this.ossMounts;
        }

        public CreateManagedAgentRequestBody setPromptVariables(java.util.List<CreateManagedAgentRequestBodyPromptVariables> promptVariables) {
            this.promptVariables = promptVariables;
            return this;
        }
        public java.util.List<CreateManagedAgentRequestBodyPromptVariables> getPromptVariables() {
            return this.promptVariables;
        }

        public CreateManagedAgentRequestBody setRuntime(CreateManagedAgentRequestBodyRuntime runtime) {
            this.runtime = runtime;
            return this;
        }
        public CreateManagedAgentRequestBodyRuntime getRuntime() {
            return this.runtime;
        }

        public CreateManagedAgentRequestBody setSkills(java.util.List<CreateManagedAgentRequestBodySkills> skills) {
            this.skills = skills;
            return this;
        }
        public java.util.List<CreateManagedAgentRequestBodySkills> getSkills() {
            return this.skills;
        }

        public CreateManagedAgentRequestBody setSubAgents(java.util.List<CreateManagedAgentRequestBodySubAgents> subAgents) {
            this.subAgents = subAgents;
            return this;
        }
        public java.util.List<CreateManagedAgentRequestBodySubAgents> getSubAgents() {
            return this.subAgents;
        }

        public CreateManagedAgentRequestBody setTemplate(CreateManagedAgentRequestBodyTemplate template) {
            this.template = template;
            return this;
        }
        public CreateManagedAgentRequestBodyTemplate getTemplate() {
            return this.template;
        }

        public CreateManagedAgentRequestBody setTools(java.util.List<CreateManagedAgentRequestBodyTools> tools) {
            this.tools = tools;
            return this;
        }
        public java.util.List<CreateManagedAgentRequestBodyTools> getTools() {
            return this.tools;
        }

    }

}

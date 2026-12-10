// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateModelConnectionRequest extends TeaModel {
    /**
     * <p>The request body.</p>
     */
    @NameInMap("body")
    public UpdateModelConnectionRequestBody body;

    /**
     * <p>The client token used for idempotence. This parameter is not supported.</p>
     * 
     * <strong>example:</strong>
     * <p>client-token-1</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static UpdateModelConnectionRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateModelConnectionRequest self = new UpdateModelConnectionRequest();
        return TeaModel.build(map, self);
    }

    public UpdateModelConnectionRequest setBody(UpdateModelConnectionRequestBody body) {
        this.body = body;
        return this;
    }
    public UpdateModelConnectionRequestBody getBody() {
        return this.body;
    }

    public UpdateModelConnectionRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public static class UpdateModelConnectionRequestBodyGovernanceFallbackConfigTarget extends TeaModel {
        /**
         * <p>The ID of the fallback connection in the same workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>mc-2</p>
         */
        @NameInMap("connectionId")
        public String connectionId;

        /**
         * <p>The model ID in the fallback connection.</p>
         * 
         * <strong>example:</strong>
         * <p>model-1</p>
         */
        @NameInMap("modelId")
        public String modelId;

        public static UpdateModelConnectionRequestBodyGovernanceFallbackConfigTarget build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelConnectionRequestBodyGovernanceFallbackConfigTarget self = new UpdateModelConnectionRequestBodyGovernanceFallbackConfigTarget();
            return TeaModel.build(map, self);
        }

        public UpdateModelConnectionRequestBodyGovernanceFallbackConfigTarget setConnectionId(String connectionId) {
            this.connectionId = connectionId;
            return this;
        }
        public String getConnectionId() {
            return this.connectionId;
        }

        public UpdateModelConnectionRequestBodyGovernanceFallbackConfigTarget setModelId(String modelId) {
            this.modelId = modelId;
            return this;
        }
        public String getModelId() {
            return this.modelId;
        }

    }

    public static class UpdateModelConnectionRequestBodyGovernanceFallbackConfig extends TeaModel {
        /**
         * <p>The fallback target. A value of null clears the target but retains the switch status.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("target")
        public UpdateModelConnectionRequestBodyGovernanceFallbackConfigTarget target;

        /**
         * <p>The trigger scope. UPSTREAM_ONLY indicates upstream errors only. GATEWAY_AND_UPSTREAM indicates both gateway and upstream errors.</p>
         * 
         * <strong>example:</strong>
         * <p>UPSTREAM_ONLY</p>
         */
        @NameInMap("triggerScope")
        public String triggerScope;

        public static UpdateModelConnectionRequestBodyGovernanceFallbackConfig build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelConnectionRequestBodyGovernanceFallbackConfig self = new UpdateModelConnectionRequestBodyGovernanceFallbackConfig();
            return TeaModel.build(map, self);
        }

        public UpdateModelConnectionRequestBodyGovernanceFallbackConfig setTarget(UpdateModelConnectionRequestBodyGovernanceFallbackConfigTarget target) {
            this.target = target;
            return this;
        }
        public UpdateModelConnectionRequestBodyGovernanceFallbackConfigTarget getTarget() {
            return this.target;
        }

        public UpdateModelConnectionRequestBodyGovernanceFallbackConfig setTriggerScope(String triggerScope) {
            this.triggerScope = triggerScope;
            return this;
        }
        public String getTriggerScope() {
            return this.triggerScope;
        }

    }

    public static class UpdateModelConnectionRequestBodyGovernanceFallback extends TeaModel {
        /**
         * <p>The fallback parameters. When provided, the parameters completely replace the existing ones. Null values are not accepted.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("config")
        public UpdateModelConnectionRequestBodyGovernanceFallbackConfig config;

        /**
         * <p>Specifies whether the fallback policy is enabled. If disabled, the parameters are retained. If enabled and the target is empty, the fallback is not executed.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static UpdateModelConnectionRequestBodyGovernanceFallback build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelConnectionRequestBodyGovernanceFallback self = new UpdateModelConnectionRequestBodyGovernanceFallback();
            return TeaModel.build(map, self);
        }

        public UpdateModelConnectionRequestBodyGovernanceFallback setConfig(UpdateModelConnectionRequestBodyGovernanceFallbackConfig config) {
            this.config = config;
            return this;
        }
        public UpdateModelConnectionRequestBodyGovernanceFallbackConfig getConfig() {
            return this.config;
        }

        public UpdateModelConnectionRequestBodyGovernanceFallback setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class UpdateModelConnectionRequestBodyGovernanceRetryConfig extends TeaModel {
        /**
         * <p>The maximum number of retries. Valid values: 1 to 10. This number does not include the initial call.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("maxRetries")
        public Integer maxRetries;

        public static UpdateModelConnectionRequestBodyGovernanceRetryConfig build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelConnectionRequestBodyGovernanceRetryConfig self = new UpdateModelConnectionRequestBodyGovernanceRetryConfig();
            return TeaModel.build(map, self);
        }

        public UpdateModelConnectionRequestBodyGovernanceRetryConfig setMaxRetries(Integer maxRetries) {
            this.maxRetries = maxRetries;
            return this;
        }
        public Integer getMaxRetries() {
            return this.maxRetries;
        }

    }

    public static class UpdateModelConnectionRequestBodyGovernanceRetry extends TeaModel {
        /**
         * <p>The basic retry parameters. When provided, the parameters completely replace the existing ones. Null values are not accepted.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("config")
        public UpdateModelConnectionRequestBodyGovernanceRetryConfig config;

        /**
         * <p>Specifies whether the timeout policy is enabled. If this parameter is missing, the original value is retained.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static UpdateModelConnectionRequestBodyGovernanceRetry build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelConnectionRequestBodyGovernanceRetry self = new UpdateModelConnectionRequestBodyGovernanceRetry();
            return TeaModel.build(map, self);
        }

        public UpdateModelConnectionRequestBodyGovernanceRetry setConfig(UpdateModelConnectionRequestBodyGovernanceRetryConfig config) {
            this.config = config;
            return this;
        }
        public UpdateModelConnectionRequestBodyGovernanceRetryConfig getConfig() {
            return this.config;
        }

        public UpdateModelConnectionRequestBodyGovernanceRetry setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class UpdateModelConnectionRequestBodyGovernanceTimeoutConfig extends TeaModel {
        /**
         * <p>The timeout period in seconds. The value must be a non-negative integer. A value of 0 indicates no limit.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("seconds")
        public Integer seconds;

        public static UpdateModelConnectionRequestBodyGovernanceTimeoutConfig build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelConnectionRequestBodyGovernanceTimeoutConfig self = new UpdateModelConnectionRequestBodyGovernanceTimeoutConfig();
            return TeaModel.build(map, self);
        }

        public UpdateModelConnectionRequestBodyGovernanceTimeoutConfig setSeconds(Integer seconds) {
            this.seconds = seconds;
            return this;
        }
        public Integer getSeconds() {
            return this.seconds;
        }

    }

    public static class UpdateModelConnectionRequestBodyGovernanceTimeout extends TeaModel {
        /**
         * <p>The request timeout parameters. When provided, the parameters completely replace the existing ones. Null values are not accepted.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("config")
        public UpdateModelConnectionRequestBodyGovernanceTimeoutConfig config;

        /**
         * <p>Specifies whether the timeout policy is enabled. If this parameter is missing, the original value is retained.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static UpdateModelConnectionRequestBodyGovernanceTimeout build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelConnectionRequestBodyGovernanceTimeout self = new UpdateModelConnectionRequestBodyGovernanceTimeout();
            return TeaModel.build(map, self);
        }

        public UpdateModelConnectionRequestBodyGovernanceTimeout setConfig(UpdateModelConnectionRequestBodyGovernanceTimeoutConfig config) {
            this.config = config;
            return this;
        }
        public UpdateModelConnectionRequestBodyGovernanceTimeoutConfig getConfig() {
            return this.config;
        }

        public UpdateModelConnectionRequestBodyGovernanceTimeout setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class UpdateModelConnectionRequestBodyGovernance extends TeaModel {
        /**
         * <p>The fallback model configuration.</p>
         */
        @NameInMap("fallback")
        public UpdateModelConnectionRequestBodyGovernanceFallback fallback;

        /**
         * <p>The basic retry configuration.</p>
         */
        @NameInMap("retry")
        public UpdateModelConnectionRequestBodyGovernanceRetry retry;

        /**
         * <p>The request timeout configuration.</p>
         */
        @NameInMap("timeout")
        public UpdateModelConnectionRequestBodyGovernanceTimeout timeout;

        public static UpdateModelConnectionRequestBodyGovernance build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelConnectionRequestBodyGovernance self = new UpdateModelConnectionRequestBodyGovernance();
            return TeaModel.build(map, self);
        }

        public UpdateModelConnectionRequestBodyGovernance setFallback(UpdateModelConnectionRequestBodyGovernanceFallback fallback) {
            this.fallback = fallback;
            return this;
        }
        public UpdateModelConnectionRequestBodyGovernanceFallback getFallback() {
            return this.fallback;
        }

        public UpdateModelConnectionRequestBodyGovernance setRetry(UpdateModelConnectionRequestBodyGovernanceRetry retry) {
            this.retry = retry;
            return this;
        }
        public UpdateModelConnectionRequestBodyGovernanceRetry getRetry() {
            return this.retry;
        }

        public UpdateModelConnectionRequestBodyGovernance setTimeout(UpdateModelConnectionRequestBodyGovernanceTimeout timeout) {
            this.timeout = timeout;
            return this;
        }
        public UpdateModelConnectionRequestBodyGovernanceTimeout getTimeout() {
            return this.timeout;
        }

    }

    public static class UpdateModelConnectionRequestBody extends TeaModel {
        /**
         * <p>The list of API keys used to access the upstream model service. The list must contain at least one non-empty value. When submitted, the provided list completely replaces all existing keys. If omitted or set to null, the original key list is retained.</p>
         */
        @NameInMap("apiKeys")
        public java.util.List<String> apiKeys;

        /**
         * <p>The description of the model connection. The maximum length is 255 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>description</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The absolute HTTP or HTTPS URL of the upstream model service. The maximum length is 1,024 characters.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://dashscope.aliyuncs.com/compatible-mode/v1">https://dashscope.aliyuncs.com/compatible-mode/v1</a></p>
         */
        @NameInMap("endpoint")
        public String endpoint;

        /**
         * <p>The model governance configurations. Only the policies provided in this request are updated. Omitted policies remain unchanged. The enabled parameter of each policy controls whether the policy is enabled or disabled. When config is provided, it completely replaces the parameters of the policy.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("governance")
        public UpdateModelConnectionRequestBodyGovernance governance;

        /**
         * <p>The name of the model connection. The length is 1 to 128 non-whitespace characters.</p>
         * 
         * <strong>example:</strong>
         * <p>name</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The model invoke protocol. Currently, only OpenAI/v1 is supported. If the Settings are not provided during model creation for the connection, this default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>OpenAI/v1</p>
         */
        @NameInMap("protocol")
        public String protocol;

        /**
         * <p>The model provider type. You can query predefined providers by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ListPredefinedModelProviders">ListPredefinedModelProviders</a>. Custom, anthropic, and gemini are also supported.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen</p>
         */
        @NameInMap("providerType")
        public String providerType;

        public static UpdateModelConnectionRequestBody build(java.util.Map<String, ?> map) throws Exception {
            UpdateModelConnectionRequestBody self = new UpdateModelConnectionRequestBody();
            return TeaModel.build(map, self);
        }

        public UpdateModelConnectionRequestBody setApiKeys(java.util.List<String> apiKeys) {
            this.apiKeys = apiKeys;
            return this;
        }
        public java.util.List<String> getApiKeys() {
            return this.apiKeys;
        }

        public UpdateModelConnectionRequestBody setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateModelConnectionRequestBody setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public UpdateModelConnectionRequestBody setGovernance(UpdateModelConnectionRequestBodyGovernance governance) {
            this.governance = governance;
            return this;
        }
        public UpdateModelConnectionRequestBodyGovernance getGovernance() {
            return this.governance;
        }

        public UpdateModelConnectionRequestBody setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateModelConnectionRequestBody setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public UpdateModelConnectionRequestBody setProviderType(String providerType) {
            this.providerType = providerType;
            return this;
        }
        public String getProviderType() {
            return this.providerType;
        }

    }

}

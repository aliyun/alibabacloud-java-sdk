// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateModelConnectionRequest extends TeaModel {
    /**
     * <p>The request body.</p>
     */
    @NameInMap("body")
    public CreateModelConnectionRequestBody body;

    /**
     * <p>The client token used for idempotence. This parameter is not supported.</p>
     * 
     * <strong>example:</strong>
     * <p>client-token-1</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static CreateModelConnectionRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateModelConnectionRequest self = new CreateModelConnectionRequest();
        return TeaModel.build(map, self);
    }

    public CreateModelConnectionRequest setBody(CreateModelConnectionRequestBody body) {
        this.body = body;
        return this;
    }
    public CreateModelConnectionRequestBody getBody() {
        return this.body;
    }

    public CreateModelConnectionRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public static class CreateModelConnectionRequestBodyGovernanceFallbackConfigTarget extends TeaModel {
        /**
         * <p>The ID of the fallback connection in the same workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>mc-2</p>
         */
        @NameInMap("connectionId")
        public String connectionId;

        /**
         * <p>The ID of the model in the fallback connection.</p>
         * 
         * <strong>example:</strong>
         * <p>model-1</p>
         */
        @NameInMap("modelId")
        public String modelId;

        public static CreateModelConnectionRequestBodyGovernanceFallbackConfigTarget build(java.util.Map<String, ?> map) throws Exception {
            CreateModelConnectionRequestBodyGovernanceFallbackConfigTarget self = new CreateModelConnectionRequestBodyGovernanceFallbackConfigTarget();
            return TeaModel.build(map, self);
        }

        public CreateModelConnectionRequestBodyGovernanceFallbackConfigTarget setConnectionId(String connectionId) {
            this.connectionId = connectionId;
            return this;
        }
        public String getConnectionId() {
            return this.connectionId;
        }

        public CreateModelConnectionRequestBodyGovernanceFallbackConfigTarget setModelId(String modelId) {
            this.modelId = modelId;
            return this;
        }
        public String getModelId() {
            return this.modelId;
        }

    }

    public static class CreateModelConnectionRequestBodyGovernanceFallbackConfig extends TeaModel {
        /**
         * <p>The fallback target. A value of null indicates that the target is cleared, but the switch is retained.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("target")
        public CreateModelConnectionRequestBodyGovernanceFallbackConfigTarget target;

        /**
         * <p>The trigger scope. UPSTREAM_ONLY indicates upstream errors only. GATEWAY_AND_UPSTREAM indicates both gateway and upstream errors.</p>
         * 
         * <strong>example:</strong>
         * <p>UPSTREAM_ONLY</p>
         */
        @NameInMap("triggerScope")
        public String triggerScope;

        public static CreateModelConnectionRequestBodyGovernanceFallbackConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateModelConnectionRequestBodyGovernanceFallbackConfig self = new CreateModelConnectionRequestBodyGovernanceFallbackConfig();
            return TeaModel.build(map, self);
        }

        public CreateModelConnectionRequestBodyGovernanceFallbackConfig setTarget(CreateModelConnectionRequestBodyGovernanceFallbackConfigTarget target) {
            this.target = target;
            return this;
        }
        public CreateModelConnectionRequestBodyGovernanceFallbackConfigTarget getTarget() {
            return this.target;
        }

        public CreateModelConnectionRequestBodyGovernanceFallbackConfig setTriggerScope(String triggerScope) {
            this.triggerScope = triggerScope;
            return this;
        }
        public String getTriggerScope() {
            return this.triggerScope;
        }

    }

    public static class CreateModelConnectionRequestBodyGovernanceFallback extends TeaModel {
        /**
         * <p>The fallback parameters. When this parameter is passed, the entire configuration is replaced. Null values are not accepted.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("config")
        public CreateModelConnectionRequestBodyGovernanceFallbackConfig config;

        /**
         * <p>Specifies whether to enable the feature. If the feature is disabled, the parameters are retained. If the feature is enabled and the target is empty, the fallback is not executed.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static CreateModelConnectionRequestBodyGovernanceFallback build(java.util.Map<String, ?> map) throws Exception {
            CreateModelConnectionRequestBodyGovernanceFallback self = new CreateModelConnectionRequestBodyGovernanceFallback();
            return TeaModel.build(map, self);
        }

        public CreateModelConnectionRequestBodyGovernanceFallback setConfig(CreateModelConnectionRequestBodyGovernanceFallbackConfig config) {
            this.config = config;
            return this;
        }
        public CreateModelConnectionRequestBodyGovernanceFallbackConfig getConfig() {
            return this.config;
        }

        public CreateModelConnectionRequestBodyGovernanceFallback setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class CreateModelConnectionRequestBodyGovernanceRetryConfig extends TeaModel {
        /**
         * <p>The maximum number of retries. Valid values: 1 to 10. This number does not include the initial call.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("maxRetries")
        public Integer maxRetries;

        public static CreateModelConnectionRequestBodyGovernanceRetryConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateModelConnectionRequestBodyGovernanceRetryConfig self = new CreateModelConnectionRequestBodyGovernanceRetryConfig();
            return TeaModel.build(map, self);
        }

        public CreateModelConnectionRequestBodyGovernanceRetryConfig setMaxRetries(Integer maxRetries) {
            this.maxRetries = maxRetries;
            return this;
        }
        public Integer getMaxRetries() {
            return this.maxRetries;
        }

    }

    public static class CreateModelConnectionRequestBodyGovernanceRetry extends TeaModel {
        /**
         * <p>The basic retry parameters. When this parameter is passed, the entire configuration is replaced. Null values are not accepted.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("config")
        public CreateModelConnectionRequestBodyGovernanceRetryConfig config;

        /**
         * <p>Specifies whether to enable the feature. If this parameter is missing, the original value is retained.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static CreateModelConnectionRequestBodyGovernanceRetry build(java.util.Map<String, ?> map) throws Exception {
            CreateModelConnectionRequestBodyGovernanceRetry self = new CreateModelConnectionRequestBodyGovernanceRetry();
            return TeaModel.build(map, self);
        }

        public CreateModelConnectionRequestBodyGovernanceRetry setConfig(CreateModelConnectionRequestBodyGovernanceRetryConfig config) {
            this.config = config;
            return this;
        }
        public CreateModelConnectionRequestBodyGovernanceRetryConfig getConfig() {
            return this.config;
        }

        public CreateModelConnectionRequestBodyGovernanceRetry setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class CreateModelConnectionRequestBodyGovernanceTimeoutConfig extends TeaModel {
        /**
         * <p>The timeout period in seconds. The value must be a non-negative integer. A value of 0 indicates no limit.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("seconds")
        public Integer seconds;

        public static CreateModelConnectionRequestBodyGovernanceTimeoutConfig build(java.util.Map<String, ?> map) throws Exception {
            CreateModelConnectionRequestBodyGovernanceTimeoutConfig self = new CreateModelConnectionRequestBodyGovernanceTimeoutConfig();
            return TeaModel.build(map, self);
        }

        public CreateModelConnectionRequestBodyGovernanceTimeoutConfig setSeconds(Integer seconds) {
            this.seconds = seconds;
            return this;
        }
        public Integer getSeconds() {
            return this.seconds;
        }

    }

    public static class CreateModelConnectionRequestBodyGovernanceTimeout extends TeaModel {
        /**
         * <p>The request timeout parameters. When this parameter is passed, the entire configuration is replaced. Null values are not accepted.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("config")
        public CreateModelConnectionRequestBodyGovernanceTimeoutConfig config;

        /**
         * <p>Specifies whether to enable the feature. If this parameter is missing, the original value is retained.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static CreateModelConnectionRequestBodyGovernanceTimeout build(java.util.Map<String, ?> map) throws Exception {
            CreateModelConnectionRequestBodyGovernanceTimeout self = new CreateModelConnectionRequestBodyGovernanceTimeout();
            return TeaModel.build(map, self);
        }

        public CreateModelConnectionRequestBodyGovernanceTimeout setConfig(CreateModelConnectionRequestBodyGovernanceTimeoutConfig config) {
            this.config = config;
            return this;
        }
        public CreateModelConnectionRequestBodyGovernanceTimeoutConfig getConfig() {
            return this.config;
        }

        public CreateModelConnectionRequestBodyGovernanceTimeout setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class CreateModelConnectionRequestBodyGovernance extends TeaModel {
        /**
         * <p>The fallback model configuration.</p>
         */
        @NameInMap("fallback")
        public CreateModelConnectionRequestBodyGovernanceFallback fallback;

        /**
         * <p>The basic retry configuration.</p>
         */
        @NameInMap("retry")
        public CreateModelConnectionRequestBodyGovernanceRetry retry;

        /**
         * <p>The request timeout configuration.</p>
         */
        @NameInMap("timeout")
        public CreateModelConnectionRequestBodyGovernanceTimeout timeout;

        public static CreateModelConnectionRequestBodyGovernance build(java.util.Map<String, ?> map) throws Exception {
            CreateModelConnectionRequestBodyGovernance self = new CreateModelConnectionRequestBodyGovernance();
            return TeaModel.build(map, self);
        }

        public CreateModelConnectionRequestBodyGovernance setFallback(CreateModelConnectionRequestBodyGovernanceFallback fallback) {
            this.fallback = fallback;
            return this;
        }
        public CreateModelConnectionRequestBodyGovernanceFallback getFallback() {
            return this.fallback;
        }

        public CreateModelConnectionRequestBodyGovernance setRetry(CreateModelConnectionRequestBodyGovernanceRetry retry) {
            this.retry = retry;
            return this;
        }
        public CreateModelConnectionRequestBodyGovernanceRetry getRetry() {
            return this.retry;
        }

        public CreateModelConnectionRequestBodyGovernance setTimeout(CreateModelConnectionRequestBodyGovernanceTimeout timeout) {
            this.timeout = timeout;
            return this;
        }
        public CreateModelConnectionRequestBodyGovernanceTimeout getTimeout() {
            return this.timeout;
        }

    }

    public static class CreateModelConnectionRequestBody extends TeaModel {
        /**
         * <p>The list of API keys used to access the upstream model service. The list must contain at least one non-empty value.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("apiKeys")
        public java.util.List<String> apiKeys;

        /**
         * <p>The description of the model connection. The description can be up to 255 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>description</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>The absolute HTTP or HTTPS URL of the upstream model service. The URL can be up to 1,024 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://dashscope.aliyuncs.com/compatible-mode/v1">https://dashscope.aliyuncs.com/compatible-mode/v1</a></p>
         */
        @NameInMap("endpoint")
        public String endpoint;

        /**
         * <p>The model governance configuration. You can configure throttling, request timeout, basic retry, and fallback model policies when you create a connection. Policies that are not provided are not enabled.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("governance")
        public CreateModelConnectionRequestBodyGovernance governance;

        /**
         * <p>The name of the model connection. The name must be 1 to 128 non-whitespace characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>name</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The model invoke protocol. Currently, only OpenAI/v1 is supported. If the Settings are not specified during model creation, this default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>OpenAI/v1</p>
         */
        @NameInMap("protocol")
        public String protocol;

        /**
         * <p>The model provider type. Predefined providers can be queried by calling <a href="https://api.aliyun.com/document/AgentCore/2026-08-04/ListPredefinedModelProviders">ListPredefinedModelProviders</a>. The custom, anthropic, and gemini types are also supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen</p>
         */
        @NameInMap("providerType")
        public String providerType;

        public static CreateModelConnectionRequestBody build(java.util.Map<String, ?> map) throws Exception {
            CreateModelConnectionRequestBody self = new CreateModelConnectionRequestBody();
            return TeaModel.build(map, self);
        }

        public CreateModelConnectionRequestBody setApiKeys(java.util.List<String> apiKeys) {
            this.apiKeys = apiKeys;
            return this;
        }
        public java.util.List<String> getApiKeys() {
            return this.apiKeys;
        }

        public CreateModelConnectionRequestBody setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateModelConnectionRequestBody setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public CreateModelConnectionRequestBody setGovernance(CreateModelConnectionRequestBodyGovernance governance) {
            this.governance = governance;
            return this;
        }
        public CreateModelConnectionRequestBodyGovernance getGovernance() {
            return this.governance;
        }

        public CreateModelConnectionRequestBody setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateModelConnectionRequestBody setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public CreateModelConnectionRequestBody setProviderType(String providerType) {
            this.providerType = providerType;
            return this;
        }
        public String getProviderType() {
            return this.providerType;
        }

    }

}

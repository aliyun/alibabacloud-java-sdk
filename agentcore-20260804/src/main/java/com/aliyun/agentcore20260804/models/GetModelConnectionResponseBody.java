// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetModelConnectionResponseBody extends TeaModel {
    /**
     * <p>The business status code. A value of SUCCESS indicates success.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The detailed information about the model connection.</p>
     */
    @NameInMap("data")
    public GetModelConnectionResponseBodyData data;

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
     * <p>request-1</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request succeeded.</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static GetModelConnectionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetModelConnectionResponseBody self = new GetModelConnectionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetModelConnectionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetModelConnectionResponseBody setData(GetModelConnectionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetModelConnectionResponseBodyData getData() {
        return this.data;
    }

    public GetModelConnectionResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetModelConnectionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetModelConnectionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetModelConnectionResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetModelConnectionResponseBodyDataGovernanceFallbackConfigTarget extends TeaModel {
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

        public static GetModelConnectionResponseBodyDataGovernanceFallbackConfigTarget build(java.util.Map<String, ?> map) throws Exception {
            GetModelConnectionResponseBodyDataGovernanceFallbackConfigTarget self = new GetModelConnectionResponseBodyDataGovernanceFallbackConfigTarget();
            return TeaModel.build(map, self);
        }

        public GetModelConnectionResponseBodyDataGovernanceFallbackConfigTarget setConnectionId(String connectionId) {
            this.connectionId = connectionId;
            return this;
        }
        public String getConnectionId() {
            return this.connectionId;
        }

        public GetModelConnectionResponseBodyDataGovernanceFallbackConfigTarget setModelId(String modelId) {
            this.modelId = modelId;
            return this;
        }
        public String getModelId() {
            return this.modelId;
        }

    }

    public static class GetModelConnectionResponseBodyDataGovernanceFallbackConfig extends TeaModel {
        /**
         * <p>The fallback target. A value of null clears the target but retains the switch.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("target")
        public GetModelConnectionResponseBodyDataGovernanceFallbackConfigTarget target;

        /**
         * <p>The trigger scope. Valid values: UPSTREAM_ONLY for upstream errors only, and GATEWAY_AND_UPSTREAM for both gateway and upstream errors.</p>
         * 
         * <strong>example:</strong>
         * <p>UPSTREAM_ONLY</p>
         */
        @NameInMap("triggerScope")
        public String triggerScope;

        public static GetModelConnectionResponseBodyDataGovernanceFallbackConfig build(java.util.Map<String, ?> map) throws Exception {
            GetModelConnectionResponseBodyDataGovernanceFallbackConfig self = new GetModelConnectionResponseBodyDataGovernanceFallbackConfig();
            return TeaModel.build(map, self);
        }

        public GetModelConnectionResponseBodyDataGovernanceFallbackConfig setTarget(GetModelConnectionResponseBodyDataGovernanceFallbackConfigTarget target) {
            this.target = target;
            return this;
        }
        public GetModelConnectionResponseBodyDataGovernanceFallbackConfigTarget getTarget() {
            return this.target;
        }

        public GetModelConnectionResponseBodyDataGovernanceFallbackConfig setTriggerScope(String triggerScope) {
            this.triggerScope = triggerScope;
            return this;
        }
        public String getTriggerScope() {
            return this.triggerScope;
        }

    }

    public static class GetModelConnectionResponseBodyDataGovernanceFallback extends TeaModel {
        /**
         * <p>The fallback parameters. The entire configuration is replaced when this parameter is passed. Null values are not accepted.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("config")
        public GetModelConnectionResponseBodyDataGovernanceFallbackConfig config;

        /**
         * <p>The switch. Parameters are retained when the feature is disabled. Fallback is not executed when the feature is enabled and the target is empty.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static GetModelConnectionResponseBodyDataGovernanceFallback build(java.util.Map<String, ?> map) throws Exception {
            GetModelConnectionResponseBodyDataGovernanceFallback self = new GetModelConnectionResponseBodyDataGovernanceFallback();
            return TeaModel.build(map, self);
        }

        public GetModelConnectionResponseBodyDataGovernanceFallback setConfig(GetModelConnectionResponseBodyDataGovernanceFallbackConfig config) {
            this.config = config;
            return this;
        }
        public GetModelConnectionResponseBodyDataGovernanceFallbackConfig getConfig() {
            return this.config;
        }

        public GetModelConnectionResponseBodyDataGovernanceFallback setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class GetModelConnectionResponseBodyDataGovernanceRetryConfig extends TeaModel {
        /**
         * <p>The number of retries. Valid values: 1 to 10, excluding the initial call.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("maxRetries")
        public Integer maxRetries;

        public static GetModelConnectionResponseBodyDataGovernanceRetryConfig build(java.util.Map<String, ?> map) throws Exception {
            GetModelConnectionResponseBodyDataGovernanceRetryConfig self = new GetModelConnectionResponseBodyDataGovernanceRetryConfig();
            return TeaModel.build(map, self);
        }

        public GetModelConnectionResponseBodyDataGovernanceRetryConfig setMaxRetries(Integer maxRetries) {
            this.maxRetries = maxRetries;
            return this;
        }
        public Integer getMaxRetries() {
            return this.maxRetries;
        }

    }

    public static class GetModelConnectionResponseBodyDataGovernanceRetry extends TeaModel {
        /**
         * <p>The basic retry parameters. The entire configuration is replaced when this parameter is passed. Null values are not accepted.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("config")
        public GetModelConnectionResponseBodyDataGovernanceRetryConfig config;

        /**
         * <p>The switch. The original value is retained if this parameter is missing.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static GetModelConnectionResponseBodyDataGovernanceRetry build(java.util.Map<String, ?> map) throws Exception {
            GetModelConnectionResponseBodyDataGovernanceRetry self = new GetModelConnectionResponseBodyDataGovernanceRetry();
            return TeaModel.build(map, self);
        }

        public GetModelConnectionResponseBodyDataGovernanceRetry setConfig(GetModelConnectionResponseBodyDataGovernanceRetryConfig config) {
            this.config = config;
            return this;
        }
        public GetModelConnectionResponseBodyDataGovernanceRetryConfig getConfig() {
            return this.config;
        }

        public GetModelConnectionResponseBodyDataGovernanceRetry setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class GetModelConnectionResponseBodyDataGovernanceTimeoutConfig extends TeaModel {
        /**
         * <p>The timeout period in seconds. The value must be a non-negative integer. A value of 0 indicates no limit for this item.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        @NameInMap("seconds")
        public Integer seconds;

        public static GetModelConnectionResponseBodyDataGovernanceTimeoutConfig build(java.util.Map<String, ?> map) throws Exception {
            GetModelConnectionResponseBodyDataGovernanceTimeoutConfig self = new GetModelConnectionResponseBodyDataGovernanceTimeoutConfig();
            return TeaModel.build(map, self);
        }

        public GetModelConnectionResponseBodyDataGovernanceTimeoutConfig setSeconds(Integer seconds) {
            this.seconds = seconds;
            return this;
        }
        public Integer getSeconds() {
            return this.seconds;
        }

    }

    public static class GetModelConnectionResponseBodyDataGovernanceTimeout extends TeaModel {
        /**
         * <p>The request timeout parameters. The entire configuration is replaced when this parameter is passed. Null values are not accepted.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("config")
        public GetModelConnectionResponseBodyDataGovernanceTimeoutConfig config;

        /**
         * <p>The switch. The original value is retained if this parameter is missing.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        public static GetModelConnectionResponseBodyDataGovernanceTimeout build(java.util.Map<String, ?> map) throws Exception {
            GetModelConnectionResponseBodyDataGovernanceTimeout self = new GetModelConnectionResponseBodyDataGovernanceTimeout();
            return TeaModel.build(map, self);
        }

        public GetModelConnectionResponseBodyDataGovernanceTimeout setConfig(GetModelConnectionResponseBodyDataGovernanceTimeoutConfig config) {
            this.config = config;
            return this;
        }
        public GetModelConnectionResponseBodyDataGovernanceTimeoutConfig getConfig() {
            return this.config;
        }

        public GetModelConnectionResponseBodyDataGovernanceTimeout setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

    }

    public static class GetModelConnectionResponseBodyDataGovernance extends TeaModel {
        /**
         * <p>The fallback model configuration.</p>
         */
        @NameInMap("fallback")
        public GetModelConnectionResponseBodyDataGovernanceFallback fallback;

        /**
         * <p>The basic retry configuration.</p>
         */
        @NameInMap("retry")
        public GetModelConnectionResponseBodyDataGovernanceRetry retry;

        /**
         * <p>The request timeout configuration.</p>
         */
        @NameInMap("timeout")
        public GetModelConnectionResponseBodyDataGovernanceTimeout timeout;

        public static GetModelConnectionResponseBodyDataGovernance build(java.util.Map<String, ?> map) throws Exception {
            GetModelConnectionResponseBodyDataGovernance self = new GetModelConnectionResponseBodyDataGovernance();
            return TeaModel.build(map, self);
        }

        public GetModelConnectionResponseBodyDataGovernance setFallback(GetModelConnectionResponseBodyDataGovernanceFallback fallback) {
            this.fallback = fallback;
            return this;
        }
        public GetModelConnectionResponseBodyDataGovernanceFallback getFallback() {
            return this.fallback;
        }

        public GetModelConnectionResponseBodyDataGovernance setRetry(GetModelConnectionResponseBodyDataGovernanceRetry retry) {
            this.retry = retry;
            return this;
        }
        public GetModelConnectionResponseBodyDataGovernanceRetry getRetry() {
            return this.retry;
        }

        public GetModelConnectionResponseBodyDataGovernance setTimeout(GetModelConnectionResponseBodyDataGovernanceTimeout timeout) {
            this.timeout = timeout;
            return this;
        }
        public GetModelConnectionResponseBodyDataGovernanceTimeout getTimeout() {
            return this.timeout;
        }

    }

    public static class GetModelConnectionResponseBodyData extends TeaModel {
        /**
         * <p>The number of API keys configured in the model connection.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("apiKeyCount")
        public Integer apiKeyCount;

        /**
         * <p>The list of API keys used to access the upstream model service. The list must contain at least one non-empty value.</p>
         */
        @NameInMap("apiKeys")
        public java.util.List<String> apiKeys;

        /**
         * <p>The model connection ID.</p>
         * 
         * <strong>example:</strong>
         * <p>mc-1</p>
         */
        @NameInMap("connectionId")
        public String connectionId;

        /**
         * <p>The time when the resource was created. The time follows the RFC 3339 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-09T00:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>Indicates whether access credentials are configured for the model connection.</p>
         */
        @NameInMap("credentialConfigured")
        public Boolean credentialConfigured;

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
         * 
         * <strong>example:</strong>
         * <p><a href="https://dashscope.aliyuncs.com/compatible-mode/v1">https://dashscope.aliyuncs.com/compatible-mode/v1</a></p>
         */
        @NameInMap("endpoint")
        public String endpoint;

        /**
         * <p>The current governance configuration saved for the model connection, including rate limiting, request timeout, basic retry, and fallback model policies.</p>
         */
        @NameInMap("governance")
        public GetModelConnectionResponseBodyDataGovernance governance;

        /**
         * <p>The name of the model connection. The name must be 1 to 128 non-whitespace characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>name</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The protocol to invoke the model. Currently, only OpenAI/v1 is supported. If Settings are not specified during model creation for the connection, this default value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>OpenAI/v1</p>
         */
        @NameInMap("protocol")
        public String protocol;

        /**
         * <p>The model provider type.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen</p>
         */
        @NameInMap("providerType")
        public String providerType;

        /**
         * <p>The region ID of the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("regionId")
        public String regionId;

        /**
         * <p>The resource status.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The failure summary returned when the model connection fails to be published or when deletion fails but the connection remains in the Deleting state. This field is empty for other states.</p>
         * 
         * <strong>example:</strong>
         * <p>GatewayOperationException</p>
         */
        @NameInMap("statusReason")
        public String statusReason;

        /**
         * <p>The time when the resource was last updated. The time follows the RFC 3339 UTC format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-09T00:00:00Z</p>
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

        public static GetModelConnectionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetModelConnectionResponseBodyData self = new GetModelConnectionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetModelConnectionResponseBodyData setApiKeyCount(Integer apiKeyCount) {
            this.apiKeyCount = apiKeyCount;
            return this;
        }
        public Integer getApiKeyCount() {
            return this.apiKeyCount;
        }

        public GetModelConnectionResponseBodyData setApiKeys(java.util.List<String> apiKeys) {
            this.apiKeys = apiKeys;
            return this;
        }
        public java.util.List<String> getApiKeys() {
            return this.apiKeys;
        }

        public GetModelConnectionResponseBodyData setConnectionId(String connectionId) {
            this.connectionId = connectionId;
            return this;
        }
        public String getConnectionId() {
            return this.connectionId;
        }

        public GetModelConnectionResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetModelConnectionResponseBodyData setCredentialConfigured(Boolean credentialConfigured) {
            this.credentialConfigured = credentialConfigured;
            return this;
        }
        public Boolean getCredentialConfigured() {
            return this.credentialConfigured;
        }

        public GetModelConnectionResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetModelConnectionResponseBodyData setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public GetModelConnectionResponseBodyData setGovernance(GetModelConnectionResponseBodyDataGovernance governance) {
            this.governance = governance;
            return this;
        }
        public GetModelConnectionResponseBodyDataGovernance getGovernance() {
            return this.governance;
        }

        public GetModelConnectionResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetModelConnectionResponseBodyData setProtocol(String protocol) {
            this.protocol = protocol;
            return this;
        }
        public String getProtocol() {
            return this.protocol;
        }

        public GetModelConnectionResponseBodyData setProviderType(String providerType) {
            this.providerType = providerType;
            return this;
        }
        public String getProviderType() {
            return this.providerType;
        }

        public GetModelConnectionResponseBodyData setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public GetModelConnectionResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetModelConnectionResponseBodyData setStatusReason(String statusReason) {
            this.statusReason = statusReason;
            return this;
        }
        public String getStatusReason() {
            return this.statusReason;
        }

        public GetModelConnectionResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public GetModelConnectionResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}

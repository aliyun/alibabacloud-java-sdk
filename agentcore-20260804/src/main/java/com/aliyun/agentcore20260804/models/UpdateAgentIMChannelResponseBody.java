// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateAgentIMChannelResponseBody extends TeaModel {
    /**
     * <p>The business status code. The value is SUCCESS if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The updated IM channel information.</p>
     */
    @NameInMap("data")
    public UpdateAgentIMChannelResponseBodyData data;

    /**
     * <p>The HTTP status code. The value is 200 if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The message indicating the request processing result.</p>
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

    public static UpdateAgentIMChannelResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateAgentIMChannelResponseBody self = new UpdateAgentIMChannelResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateAgentIMChannelResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateAgentIMChannelResponseBody setData(UpdateAgentIMChannelResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateAgentIMChannelResponseBodyData getData() {
        return this.data;
    }

    public UpdateAgentIMChannelResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public UpdateAgentIMChannelResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateAgentIMChannelResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateAgentIMChannelResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UpdateAgentIMChannelResponseBodyDataChannelConfig extends TeaModel {
        /**
         * <p>Specifies whether members in the same group chat share the session context. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("groupSession")
        public Boolean groupSession;

        /**
         * <p>Specifies whether to display the thinking process in IM messages. Default value: false.</p>
         */
        @NameInMap("showThinking")
        public Boolean showThinking;

        /**
         * <p>Specifies whether to display the tool calling process in IM messages. Default value: false.</p>
         */
        @NameInMap("showToolCalls")
        public Boolean showToolCalls;

        public static UpdateAgentIMChannelResponseBodyDataChannelConfig build(java.util.Map<String, ?> map) throws Exception {
            UpdateAgentIMChannelResponseBodyDataChannelConfig self = new UpdateAgentIMChannelResponseBodyDataChannelConfig();
            return TeaModel.build(map, self);
        }

        public UpdateAgentIMChannelResponseBodyDataChannelConfig setGroupSession(Boolean groupSession) {
            this.groupSession = groupSession;
            return this;
        }
        public Boolean getGroupSession() {
            return this.groupSession;
        }

        public UpdateAgentIMChannelResponseBodyDataChannelConfig setShowThinking(Boolean showThinking) {
            this.showThinking = showThinking;
            return this;
        }
        public Boolean getShowThinking() {
            return this.showThinking;
        }

        public UpdateAgentIMChannelResponseBodyDataChannelConfig setShowToolCalls(Boolean showToolCalls) {
            this.showToolCalls = showToolCalls;
            return this;
        }
        public Boolean getShowToolCalls() {
            return this.showToolCalls;
        }

    }

    public static class UpdateAgentIMChannelResponseBodyDataCredentialSummary extends TeaModel {
        /**
         * <p>The list of configured secret field names. Secret values are not included.</p>
         */
        @NameInMap("configuredSecretFields")
        public java.util.List<String> configuredSecretFields;

        /**
         * <p>The non-sensitive credential fields and their values.</p>
         */
        @NameInMap("nonSecretFields")
        public java.util.Map<String, String> nonSecretFields;

        public static UpdateAgentIMChannelResponseBodyDataCredentialSummary build(java.util.Map<String, ?> map) throws Exception {
            UpdateAgentIMChannelResponseBodyDataCredentialSummary self = new UpdateAgentIMChannelResponseBodyDataCredentialSummary();
            return TeaModel.build(map, self);
        }

        public UpdateAgentIMChannelResponseBodyDataCredentialSummary setConfiguredSecretFields(java.util.List<String> configuredSecretFields) {
            this.configuredSecretFields = configuredSecretFields;
            return this;
        }
        public java.util.List<String> getConfiguredSecretFields() {
            return this.configuredSecretFields;
        }

        public UpdateAgentIMChannelResponseBodyDataCredentialSummary setNonSecretFields(java.util.Map<String, String> nonSecretFields) {
            this.nonSecretFields = nonSecretFields;
            return this;
        }
        public java.util.Map<String, String> getNonSecretFields() {
            return this.nonSecretFields;
        }

    }

    public static class UpdateAgentIMChannelResponseBodyData extends TeaModel {
        /**
         * <p>The agent ID.</p>
         * 
         * <strong>example:</strong>
         * <p>agent-1</p>
         */
        @NameInMap("agentId")
        public String agentId;

        /**
         * <p>The protocol configured for the channel in AppFlow. The value is null if no connection flow is configured.</p>
         * 
         * <strong>example:</strong>
         * <p>OPENAI_CHAT_COMPLETIONS</p>
         * 
         * <strong>if can be null:</strong>
         * <p>true</p>
         */
        @NameInMap("appliedProtocolType")
        public String appliedProtocolType;

        /**
         * <p>The channel behavior configuration.</p>
         */
        @NameInMap("channelConfig")
        public UpdateAgentIMChannelResponseBodyDataChannelConfig channelConfig;

        /**
         * <p>The IM channel type. Valid values: DINGTALK (DingTalk), FEISHU (Lark), and WECOM (WeCom).</p>
         * 
         * <strong>example:</strong>
         * <p>DINGTALK</p>
         */
        @NameInMap("channelType")
        public String channelType;

        /**
         * <p>The creation time in RFC 3339 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01T00:00:00Z</p>
         */
        @NameInMap("createTime")
        public String createTime;

        /**
         * <p>The channel credential summary. Only non-sensitive fields and configured secret field names are returned. Secret values are not returned.</p>
         */
        @NameInMap("credentialSummary")
        public UpdateAgentIMChannelResponseBodyDataCredentialSummary credentialSummary;

        /**
         * <p>Specifies whether the IM channel is enabled. Default value: true.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The public network access address of the attached ServiceEndpoint.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://agent.example.com">https://agent.example.com</a></p>
         */
        @NameInMap("endpointUrl")
        public String endpointUrl;

        /**
         * <p>The IM channel ID.</p>
         * 
         * <strong>example:</strong>
         * <p>imc-1</p>
         */
        @NameInMap("imChannelId")
        public String imChannelId;

        /**
         * <p>The ID of the bound ServiceEndpoint. The endpoint must belong to the specified agent and its current version, and must be ready and have a public address.</p>
         * 
         * <strong>example:</strong>
         * <p>se-1</p>
         */
        @NameInMap("serviceEndpointId")
        public String serviceEndpointId;

        /**
         * <p>The IM channel status. Valid values: CREATING, READY, UPDATING, FAILED, DELETING, and DELETE_FAILED.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The reason for the current status of the IM channel.</p>
         * 
         * <strong>example:</strong>
         * <p>AppFlow creation failed</p>
         */
        @NameInMap("statusReason")
        public String statusReason;

        /**
         * <p>The update time in RFC 3339 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01T00:00:00Z</p>
         */
        @NameInMap("updateTime")
        public String updateTime;

        /**
         * <p>Returned only when a ready TEAMS channel is successfully queried by using GetAgentIMChannel. Configure this address as the message endpoint for the Teams bot.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://hooks.example.com/teams">https://hooks.example.com/teams</a></p>
         */
        @NameInMap("webhookUrl")
        public String webhookUrl;

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-1</p>
         */
        @NameInMap("workspaceId")
        public String workspaceId;

        public static UpdateAgentIMChannelResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateAgentIMChannelResponseBodyData self = new UpdateAgentIMChannelResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateAgentIMChannelResponseBodyData setAgentId(String agentId) {
            this.agentId = agentId;
            return this;
        }
        public String getAgentId() {
            return this.agentId;
        }

        public UpdateAgentIMChannelResponseBodyData setAppliedProtocolType(String appliedProtocolType) {
            this.appliedProtocolType = appliedProtocolType;
            return this;
        }
        public String getAppliedProtocolType() {
            return this.appliedProtocolType;
        }

        public UpdateAgentIMChannelResponseBodyData setChannelConfig(UpdateAgentIMChannelResponseBodyDataChannelConfig channelConfig) {
            this.channelConfig = channelConfig;
            return this;
        }
        public UpdateAgentIMChannelResponseBodyDataChannelConfig getChannelConfig() {
            return this.channelConfig;
        }

        public UpdateAgentIMChannelResponseBodyData setChannelType(String channelType) {
            this.channelType = channelType;
            return this;
        }
        public String getChannelType() {
            return this.channelType;
        }

        public UpdateAgentIMChannelResponseBodyData setCreateTime(String createTime) {
            this.createTime = createTime;
            return this;
        }
        public String getCreateTime() {
            return this.createTime;
        }

        public UpdateAgentIMChannelResponseBodyData setCredentialSummary(UpdateAgentIMChannelResponseBodyDataCredentialSummary credentialSummary) {
            this.credentialSummary = credentialSummary;
            return this;
        }
        public UpdateAgentIMChannelResponseBodyDataCredentialSummary getCredentialSummary() {
            return this.credentialSummary;
        }

        public UpdateAgentIMChannelResponseBodyData setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public UpdateAgentIMChannelResponseBodyData setEndpointUrl(String endpointUrl) {
            this.endpointUrl = endpointUrl;
            return this;
        }
        public String getEndpointUrl() {
            return this.endpointUrl;
        }

        public UpdateAgentIMChannelResponseBodyData setImChannelId(String imChannelId) {
            this.imChannelId = imChannelId;
            return this;
        }
        public String getImChannelId() {
            return this.imChannelId;
        }

        public UpdateAgentIMChannelResponseBodyData setServiceEndpointId(String serviceEndpointId) {
            this.serviceEndpointId = serviceEndpointId;
            return this;
        }
        public String getServiceEndpointId() {
            return this.serviceEndpointId;
        }

        public UpdateAgentIMChannelResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public UpdateAgentIMChannelResponseBodyData setStatusReason(String statusReason) {
            this.statusReason = statusReason;
            return this;
        }
        public String getStatusReason() {
            return this.statusReason;
        }

        public UpdateAgentIMChannelResponseBodyData setUpdateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }
        public String getUpdateTime() {
            return this.updateTime;
        }

        public UpdateAgentIMChannelResponseBodyData setWebhookUrl(String webhookUrl) {
            this.webhookUrl = webhookUrl;
            return this;
        }
        public String getWebhookUrl() {
            return this.webhookUrl;
        }

        public UpdateAgentIMChannelResponseBodyData setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

}

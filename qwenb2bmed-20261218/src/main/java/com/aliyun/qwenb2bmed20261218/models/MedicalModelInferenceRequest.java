// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bmed20261218.models;

import com.aliyun.tea.*;

public class MedicalModelInferenceRequest extends TeaModel {
    /**
     * <p>The correlation ID, session, and application identity information for this request.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("communication")
    public MedicalModelInferenceRequestCommunication communication;

    /**
     * <p>The business data that carries the messages for this request.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("data")
    public MedicalModelInferenceRequestData data;

    /**
     * <p>The model inference parameters. Optional generation parameters are at the same level as <code>modelName</code>, use lower camel case, and take effect only for the current request. Example: <code>{&quot;modelName&quot;:&quot;med_qwen4-vl-125&quot;,&quot;temperature&quot;:0.1,&quot;topP&quot;:0.9}</code>.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("params")
    public MedicalModelInferenceRequestParams params;

    public static MedicalModelInferenceRequest build(java.util.Map<String, ?> map) throws Exception {
        MedicalModelInferenceRequest self = new MedicalModelInferenceRequest();
        return TeaModel.build(map, self);
    }

    public MedicalModelInferenceRequest setCommunication(MedicalModelInferenceRequestCommunication communication) {
        this.communication = communication;
        return this;
    }
    public MedicalModelInferenceRequestCommunication getCommunication() {
        return this.communication;
    }

    public MedicalModelInferenceRequest setData(MedicalModelInferenceRequestData data) {
        this.data = data;
        return this;
    }
    public MedicalModelInferenceRequestData getData() {
        return this.data;
    }

    public MedicalModelInferenceRequest setParams(MedicalModelInferenceRequestParams params) {
        this.params = params;
        return this;
    }
    public MedicalModelInferenceRequestParams getParams() {
        return this.params;
    }

    public static class MedicalModelInferenceRequestCommunicationUserInfo extends TeaModel {
        /**
         * <p>The customer-side device ID.</p>
         * 
         * <strong>example:</strong>
         * <p>device-001</p>
         */
        @NameInMap("deviceId")
        public String deviceId;

        /**
         * <p>The business user ID in the customer application.</p>
         * 
         * <strong>example:</strong>
         * <p>user-001</p>
         */
        @NameInMap("userId")
        public String userId;

        /**
         * <p>The user IP address declared by the customer.</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.10</p>
         */
        @NameInMap("userIp")
        public String userIp;

        /**
         * <p>The customer-side username.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("userName")
        public String userName;

        public static MedicalModelInferenceRequestCommunicationUserInfo build(java.util.Map<String, ?> map) throws Exception {
            MedicalModelInferenceRequestCommunicationUserInfo self = new MedicalModelInferenceRequestCommunicationUserInfo();
            return TeaModel.build(map, self);
        }

        public MedicalModelInferenceRequestCommunicationUserInfo setDeviceId(String deviceId) {
            this.deviceId = deviceId;
            return this;
        }
        public String getDeviceId() {
            return this.deviceId;
        }

        public MedicalModelInferenceRequestCommunicationUserInfo setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

        public MedicalModelInferenceRequestCommunicationUserInfo setUserIp(String userIp) {
            this.userIp = userIp;
            return this;
        }
        public String getUserIp() {
            return this.userIp;
        }

        public MedicalModelInferenceRequestCommunicationUserInfo setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

    public static class MedicalModelInferenceRequestCommunication extends TeaModel {
        /**
         * <p>The business application ID, such as my-app, which is required for standard OpenAPI calls. You can omit this parameter only when the service provider has configured a fixed application binding and allows omission. The passed value must comply with the binding and authorization. This value is not issued by the activation API.</p>
         * 
         * <strong>example:</strong>
         * <p>my-app</p>
         */
        @NameInMap("appId")
        public String appId;

        /**
         * <p>The optional business scenario tag.</p>
         * 
         * <strong>example:</strong>
         * <p>medical-qa</p>
         */
        @NameInMap("appScene")
        public String appScene;

        /**
         * <p>The conversation history owner. It must remain unchanged when continuing a conversation; switching it returns 409. If set to GATEWAY, except for the optional system message, only the current user message is passed, and the server manages and selects the most recent history based on the configuration. If set to CLIENT, the client submits the most recent complete Q&amp;A pairs up to the current application configuration limit.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>GATEWAY</p>
         */
        @NameInMap("historyOwner")
        public String historyOwner;

        /**
         * <p>The business request ID. Specify a new ID for each request. The value must match the regular expression [A-Za-z0-9._-]{1,128} and must not start with gw-ingress-. If the X-Request-Id header is also provided, it must match the value in the request body. For troubleshooting purposes, the x-acs-request-id response header is also returned.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>med-model-text-001</p>
         */
        @NameInMap("requestId")
        public String requestId;

        /**
         * <p>The session ID. It must match [A-Za-z0-9._-]{1,128}. To continue a conversation, keep the account, application, user ID (communication.userInfo.userId), and session ID consistent. For anonymous calls, assign different session IDs to different end users.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>med-model-text-001-session</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        /**
         * <p>The business user and device information provided by the customer.</p>
         */
        @NameInMap("userInfo")
        public MedicalModelInferenceRequestCommunicationUserInfo userInfo;

        public static MedicalModelInferenceRequestCommunication build(java.util.Map<String, ?> map) throws Exception {
            MedicalModelInferenceRequestCommunication self = new MedicalModelInferenceRequestCommunication();
            return TeaModel.build(map, self);
        }

        public MedicalModelInferenceRequestCommunication setAppId(String appId) {
            this.appId = appId;
            return this;
        }
        public String getAppId() {
            return this.appId;
        }

        public MedicalModelInferenceRequestCommunication setAppScene(String appScene) {
            this.appScene = appScene;
            return this;
        }
        public String getAppScene() {
            return this.appScene;
        }

        public MedicalModelInferenceRequestCommunication setHistoryOwner(String historyOwner) {
            this.historyOwner = historyOwner;
            return this;
        }
        public String getHistoryOwner() {
            return this.historyOwner;
        }

        public MedicalModelInferenceRequestCommunication setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public MedicalModelInferenceRequestCommunication setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public MedicalModelInferenceRequestCommunication setUserInfo(MedicalModelInferenceRequestCommunicationUserInfo userInfo) {
            this.userInfo = userInfo;
            return this;
        }
        public MedicalModelInferenceRequestCommunicationUserInfo getUserInfo() {
            return this.userInfo;
        }

    }

    public static class MedicalModelInferenceRequestDataMessages extends TeaModel {
        /**
         * <p>The text or image-text content block.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>What does the hemoglobin item in the physical examination report mean?</p>
         */
        @NameInMap("content")
        public Object content;

        /**
         * <p>The message sender. system indicates the system prompt, which is optional. You can pass at most one system message, which must be placed at the beginning and only supports non-empty plain text.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        @NameInMap("role")
        public String role;

        public static MedicalModelInferenceRequestDataMessages build(java.util.Map<String, ?> map) throws Exception {
            MedicalModelInferenceRequestDataMessages self = new MedicalModelInferenceRequestDataMessages();
            return TeaModel.build(map, self);
        }

        public MedicalModelInferenceRequestDataMessages setContent(Object content) {
            this.content = content;
            return this;
        }
        public Object getContent() {
            return this.content;
        }

        public MedicalModelInferenceRequestDataMessages setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

    }

    public static class MedicalModelInferenceRequestData extends TeaModel {
        /**
         * <p>The list of messages arranged in conversation order.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("messages")
        public java.util.List<MedicalModelInferenceRequestDataMessages> messages;

        public static MedicalModelInferenceRequestData build(java.util.Map<String, ?> map) throws Exception {
            MedicalModelInferenceRequestData self = new MedicalModelInferenceRequestData();
            return TeaModel.build(map, self);
        }

        public MedicalModelInferenceRequestData setMessages(java.util.List<MedicalModelInferenceRequestDataMessages> messages) {
            this.messages = messages;
            return this;
        }
        public java.util.List<MedicalModelInferenceRequestDataMessages> getMessages() {
            return this.messages;
        }

    }

    public static class MedicalModelInferenceRequestParams extends TeaModel {
        /**
         * <p>Required. Select one activated model for each request. For Plus, specify <code>med_qwen4-vl-125</code>. For Flash, specify <code>qwen3-vl-32-fec7xzpvec</code>. The model name is case-sensitive and cannot contain leading or trailing whitespace. Do not specify <code>params.directAgent</code> at the same time.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>med_qwen4-vl-125</p>
         */
        @NameInMap("modelName")
        public String modelName;

        /**
         * <p>Specifies whether to enable HTTP audio output.</p>
         */
        @NameInMap("outputAudio")
        public Boolean outputAudio;

        /**
         * <p>可选，仅对本轮请求生效。对已出现的词元施加固定分值调整，不随出现次数累加；正值鼓励新内容，负值鼓励复用，0 为中性。服务端有效范围为 [-2, 2]，推荐值 0.0，越界值将被服务端忽略。</p>
         * 
         * <strong>example:</strong>
         * <p>0.0</p>
         */
        @NameInMap("presencePenalty")
        public Double presencePenalty;

        /**
         * <p>可选，仅对本轮请求生效。控制思考强度，可能影响耗时和生成长度；仅在 Flash 开启思考时生效，单独传入不会开启思考。有效值为 low、medium、xhigh，推荐值 medium；high 等无效值将被服务端忽略。</p>
         * 
         * <strong>example:</strong>
         * <p>medium</p>
         */
        @NameInMap("reasoningEffort")
        public String reasoningEffort;

        /**
         * <p>可选，仅对本轮请求生效。按比例调整已出现词元的分数，1 无惩罚，大于 1 抑制重复，过高可能影响医学术语的必要复用。服务端有效范围为 (0, 2]，推荐值 1.02，越界值将被服务端忽略。</p>
         * 
         * <strong>example:</strong>
         * <p>1.02</p>
         */
        @NameInMap("repetitionPenalty")
        public Double repetitionPenalty;

        /**
         * <p>Specifies whether to return an SSE stream. A value of true selects SSE, and false selects a complete JSON object. Explicit values take precedence. If omitted, you can select SSE by using Accept: text/event-stream. We recommend that you explicitly specify this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("responseStreaming")
        public Boolean responseStreaming;

        /**
         * <p>可选，仅对本轮请求生效。控制采样随机性，越低越偏向高概率候选，仍可能产生不同回答。服务端有效范围为有限数且 &gt;= 0，推荐值 0.1，越界值将被服务端忽略。</p>
         * 
         * <strong>example:</strong>
         * <p>0.1</p>
         */
        @NameInMap("temperature")
        public Double temperature;

        /**
         * <p>可选，仅对本轮请求生效。按概率从高到低保留累计概率达到阈值的候选词元，降低阈值会缩小候选范围。服务端有效范围为 (0, 1]，推荐值 0.9，越界值将被服务端忽略。</p>
         * 
         * <strong>example:</strong>
         * <p>0.9</p>
         */
        @NameInMap("topP")
        public Double topP;

        public static MedicalModelInferenceRequestParams build(java.util.Map<String, ?> map) throws Exception {
            MedicalModelInferenceRequestParams self = new MedicalModelInferenceRequestParams();
            return TeaModel.build(map, self);
        }

        public MedicalModelInferenceRequestParams setModelName(String modelName) {
            this.modelName = modelName;
            return this;
        }
        public String getModelName() {
            return this.modelName;
        }

        public MedicalModelInferenceRequestParams setOutputAudio(Boolean outputAudio) {
            this.outputAudio = outputAudio;
            return this;
        }
        public Boolean getOutputAudio() {
            return this.outputAudio;
        }

        public MedicalModelInferenceRequestParams setPresencePenalty(Double presencePenalty) {
            this.presencePenalty = presencePenalty;
            return this;
        }
        public Double getPresencePenalty() {
            return this.presencePenalty;
        }

        public MedicalModelInferenceRequestParams setReasoningEffort(String reasoningEffort) {
            this.reasoningEffort = reasoningEffort;
            return this;
        }
        public String getReasoningEffort() {
            return this.reasoningEffort;
        }

        public MedicalModelInferenceRequestParams setRepetitionPenalty(Double repetitionPenalty) {
            this.repetitionPenalty = repetitionPenalty;
            return this;
        }
        public Double getRepetitionPenalty() {
            return this.repetitionPenalty;
        }

        public MedicalModelInferenceRequestParams setResponseStreaming(Boolean responseStreaming) {
            this.responseStreaming = responseStreaming;
            return this;
        }
        public Boolean getResponseStreaming() {
            return this.responseStreaming;
        }

        public MedicalModelInferenceRequestParams setTemperature(Double temperature) {
            this.temperature = temperature;
            return this;
        }
        public Double getTemperature() {
            return this.temperature;
        }

        public MedicalModelInferenceRequestParams setTopP(Double topP) {
            this.topP = topP;
            return this;
        }
        public Double getTopP() {
            return this.topP;
        }

    }

}

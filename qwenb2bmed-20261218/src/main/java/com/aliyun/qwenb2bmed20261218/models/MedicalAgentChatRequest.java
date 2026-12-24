// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bmed20261218.models;

import com.aliyun.tea.*;

public class MedicalAgentChatRequest extends TeaModel {
    /**
     * <p>The correlation ID, session ID, and application identity information for the current request.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("communication")
    public MedicalAgentChatRequestCommunication communication;

    /**
     * <p>The business data that carries the messages for the current request.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("data")
    public MedicalAgentChatRequestData data;

    /**
     * <p>The medical service parameters.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("params")
    public MedicalAgentChatRequestParams params;

    public static MedicalAgentChatRequest build(java.util.Map<String, ?> map) throws Exception {
        MedicalAgentChatRequest self = new MedicalAgentChatRequest();
        return TeaModel.build(map, self);
    }

    public MedicalAgentChatRequest setCommunication(MedicalAgentChatRequestCommunication communication) {
        this.communication = communication;
        return this;
    }
    public MedicalAgentChatRequestCommunication getCommunication() {
        return this.communication;
    }

    public MedicalAgentChatRequest setData(MedicalAgentChatRequestData data) {
        this.data = data;
        return this;
    }
    public MedicalAgentChatRequestData getData() {
        return this.data;
    }

    public MedicalAgentChatRequest setParams(MedicalAgentChatRequestParams params) {
        this.params = params;
        return this;
    }
    public MedicalAgentChatRequestParams getParams() {
        return this.params;
    }

    public static class MedicalAgentChatRequestCommunicationUserInfo extends TeaModel {
        /**
         * <p>The device ID on the customer side.</p>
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
         * <p>The username on the customer side.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("userName")
        public String userName;

        public static MedicalAgentChatRequestCommunicationUserInfo build(java.util.Map<String, ?> map) throws Exception {
            MedicalAgentChatRequestCommunicationUserInfo self = new MedicalAgentChatRequestCommunicationUserInfo();
            return TeaModel.build(map, self);
        }

        public MedicalAgentChatRequestCommunicationUserInfo setDeviceId(String deviceId) {
            this.deviceId = deviceId;
            return this;
        }
        public String getDeviceId() {
            return this.deviceId;
        }

        public MedicalAgentChatRequestCommunicationUserInfo setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

        public MedicalAgentChatRequestCommunicationUserInfo setUserIp(String userIp) {
            this.userIp = userIp;
            return this;
        }
        public String getUserIp() {
            return this.userIp;
        }

        public MedicalAgentChatRequestCommunicationUserInfo setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

    public static class MedicalAgentChatRequestCommunication extends TeaModel {
        /**
         * <p>The business application ID, such as my-app. This parameter is required for standard OpenAPI calls. You can omit it only when the service provider has configured a fixed application binding and allows omission. The value must comply with the binding and authorization. This value is not issued by the activation API.</p>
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
         * <p>Required for each request. Valid values: CLIENT and GATEWAY. When using medical_report, we recommend using a new sessionId and specifying CLIENT to pass only the current question and PDF. For follow-up conversations in med_qa, the history owner must remain unchanged.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>GATEWAY</p>
         */
        @NameInMap("historyOwner")
        public String historyOwner;

        /**
         * <p>The business request ID for each request. The value must match the regular expression [A-Za-z0-9._-]{1,128} and cannot start with gw-ingress-. If X-Request-Id is also passed, it must be consistent with the body. For troubleshooting, refer to the x-acs-request-id response header.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>med-agent-text-001</p>
         */
        @NameInMap("requestId")
        public String requestId;

        /**
         * <p>The session ID. The value must match the regular expression [A-Za-z0-9._-]{1,128}. For follow-up conversations, keep the account, application, user ID (communication.userInfo.userId), and session ID consistent. For anonymous calls, assign different session IDs to different end users.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>med-agent-text-001-session</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        /**
         * <p>The business user and device information provided by the customer.</p>
         */
        @NameInMap("userInfo")
        public MedicalAgentChatRequestCommunicationUserInfo userInfo;

        public static MedicalAgentChatRequestCommunication build(java.util.Map<String, ?> map) throws Exception {
            MedicalAgentChatRequestCommunication self = new MedicalAgentChatRequestCommunication();
            return TeaModel.build(map, self);
        }

        public MedicalAgentChatRequestCommunication setAppId(String appId) {
            this.appId = appId;
            return this;
        }
        public String getAppId() {
            return this.appId;
        }

        public MedicalAgentChatRequestCommunication setAppScene(String appScene) {
            this.appScene = appScene;
            return this;
        }
        public String getAppScene() {
            return this.appScene;
        }

        public MedicalAgentChatRequestCommunication setHistoryOwner(String historyOwner) {
            this.historyOwner = historyOwner;
            return this;
        }
        public String getHistoryOwner() {
            return this.historyOwner;
        }

        public MedicalAgentChatRequestCommunication setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public MedicalAgentChatRequestCommunication setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public MedicalAgentChatRequestCommunication setUserInfo(MedicalAgentChatRequestCommunicationUserInfo userInfo) {
            this.userInfo = userInfo;
            return this;
        }
        public MedicalAgentChatRequestCommunicationUserInfo getUserInfo() {
            return this.userInfo;
        }

    }

    public static class MedicalAgentChatRequestDataMessages extends TeaModel {
        /**
         * <p>The text or image-text content block. For medical Q&amp;A, you can pass text or image-text content blocks. For report interpretation, you must pass an array of content blocks that includes both non-empty text and at least one file_url. Images are not supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>What does the hemoglobin item in the physical examination report mean?</p>
         */
        @NameInMap("content")
        public Object content;

        /**
         * <p>The sender of the message.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        @NameInMap("role")
        public String role;

        public static MedicalAgentChatRequestDataMessages build(java.util.Map<String, ?> map) throws Exception {
            MedicalAgentChatRequestDataMessages self = new MedicalAgentChatRequestDataMessages();
            return TeaModel.build(map, self);
        }

        public MedicalAgentChatRequestDataMessages setContent(Object content) {
            this.content = content;
            return this;
        }
        public Object getContent() {
            return this.content;
        }

        public MedicalAgentChatRequestDataMessages setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

    }

    public static class MedicalAgentChatRequestData extends TeaModel {
        /**
         * <p>The list of messages arranged in conversation order.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("messages")
        public java.util.List<MedicalAgentChatRequestDataMessages> messages;

        public static MedicalAgentChatRequestData build(java.util.Map<String, ?> map) throws Exception {
            MedicalAgentChatRequestData self = new MedicalAgentChatRequestData();
            return TeaModel.build(map, self);
        }

        public MedicalAgentChatRequestData setMessages(java.util.List<MedicalAgentChatRequestDataMessages> messages) {
            this.messages = messages;
            return this;
        }
        public java.util.List<MedicalAgentChatRequestDataMessages> getMessages() {
            return this.messages;
        }

    }

    public static class MedicalAgentChatRequestParams extends TeaModel {
        /**
         * <p>The deep thinking switch. The value is a string.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("deepthink")
        public String deepthink;

        /**
         * <p>Required. The type of medical service. Set to med_qa for medical Q&amp;A, and medical_report for single-turn PDF health report interpretation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>med_qa</p>
         */
        @NameInMap("directAgent")
        public String directAgent;

        /**
         * <p>The HTTP audio output switch.</p>
         */
        @NameInMap("outputAudio")
        public Boolean outputAudio;

        /**
         * <p>Specifies whether to return an SSE stream. A value of true selects SSE, and false selects complete JSON. Explicit values take precedence. If omitted, you can select SSE by using the Accept: text/event-stream header. We recommend that you explicitly specify this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("responseStreaming")
        public Boolean responseStreaming;

        public static MedicalAgentChatRequestParams build(java.util.Map<String, ?> map) throws Exception {
            MedicalAgentChatRequestParams self = new MedicalAgentChatRequestParams();
            return TeaModel.build(map, self);
        }

        public MedicalAgentChatRequestParams setDeepthink(String deepthink) {
            this.deepthink = deepthink;
            return this;
        }
        public String getDeepthink() {
            return this.deepthink;
        }

        public MedicalAgentChatRequestParams setDirectAgent(String directAgent) {
            this.directAgent = directAgent;
            return this;
        }
        public String getDirectAgent() {
            return this.directAgent;
        }

        public MedicalAgentChatRequestParams setOutputAudio(Boolean outputAudio) {
            this.outputAudio = outputAudio;
            return this;
        }
        public Boolean getOutputAudio() {
            return this.outputAudio;
        }

        public MedicalAgentChatRequestParams setResponseStreaming(Boolean responseStreaming) {
            this.responseStreaming = responseStreaming;
            return this;
        }
        public Boolean getResponseStreaming() {
            return this.responseStreaming;
        }

    }

}

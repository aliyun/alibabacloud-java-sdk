// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bmed20261218.models;

import com.aliyun.tea.*;

public class MedicalAgentChatRequest extends TeaModel {
    /**
     * <p>Required. Specify requestId, sessionId, and historyOwner. If the credential is not bound to a fixed application, you must also specify appId.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("communication")
    public MedicalAgentChatRequestCommunication communication;

    /**
     * <p>Required. Pass an object that contains messages.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("data")
    public MedicalAgentChatRequestData data;

    /**
     * <p>Required. Specify directAgent. Explicitly specify the Boolean value for responseStreaming.</p>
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
         * <p>Optional string. The value can be up to 256 UTF-16 code units in length. For media requests, the value must be non-empty and cannot contain control characters.</p>
         * 
         * <strong>example:</strong>
         * <p>device-001</p>
         */
        @NameInMap("deviceId")
        public String deviceId;

        /**
         * <p>Optional. The value must be a non-empty string up to 256 UTF-16 code units in length. It cannot contain leading or trailing whitespace characters or control characters.</p>
         * 
         * <strong>example:</strong>
         * <p>user-001</p>
         */
        @NameInMap("userId")
        public String userId;

        /**
         * <p>Optional string. If omitted, no default value is added.</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.10</p>
         */
        @NameInMap("userIp")
        public String userIp;

        /**
         * <p>Optional string. If omitted, no default value is added.</p>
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
         * <p>Conditionally required. You can omit this parameter if the credential is bound to a fixed application. If you specify this parameter, the value must match the bound value. This parameter is required if the credential is not bound to an application. If the credential restricts available applications, specify an authorized application ID. Otherwise, you can customize the name. The value must be a non-empty string up to 256 UTF-16 code units in length. It cannot contain leading or trailing whitespace characters or control characters.</p>
         * 
         * <strong>example:</strong>
         * <p>my-app</p>
         */
        @NameInMap("appId")
        public String appId;

        /**
         * <p>Optional string. If omitted, no default value is added and the parameter is passed as is. It is not used for authentication.</p>
         * 
         * <strong>example:</strong>
         * <p>medical-qa</p>
         */
        @NameInMap("appScene")
        public String appScene;

        /**
         * <p>Required. GATEWAY indicates that the service manages the history. CLIENT indicates that you provide the history. Ensure session persistence by keeping the value consistent within the same session.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>GATEWAY</p>
         */
        @NameInMap("historyOwner")
        public String historyOwner;

        /**
         * <p>Required. Use the same value as the X-Request-Id request header. The value must be 1 to 128 characters in length and can contain only letters, digits, periods, underscores, and hyphens. Colons are not allowed. The value cannot start with gw-ingress-.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>med-agent-text-001</p>
         */
        @NameInMap("requestId")
        public String requestId;

        /**
         * <p>Required. Generate the value for the first call and reuse it for subsequent calls in the same session. The value must be 1 to 128 characters in length and can contain only letters, digits, periods, underscores, and hyphens. Colons are not allowed.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>med-agent-text-001-session</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        /**
         * <p>Optional object. If omitted, the user identity remains anonymous. If explicitly provided, it is validated against the credential rules.</p>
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
         * <p>Required. For medical Q&amp;A, you can specify a text or image-text content block. For report interpretation, use an array and provide both a non-empty text block and a file block with type set to file_url. Specify the PDF URL in fileUrl.url.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>What does the hemoglobin item in the physical examination report mean?</p>
         */
        @NameInMap("content")
        public Object content;

        /**
         * <p>Required. Set to user for the current message. For historical messages, set to user or assistant in conversational order.</p>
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
         * <p>Required. Provide a non-empty array of messages in conversational order. Each item must include role and content. The last message must be the user message for the current turn.</p>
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
         * <p>Optional. For medical Q&amp;A that supports deep thinking, set to the string &quot;true&quot; to enable it or &quot;false&quot; to disable it.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("deepthink")
        public String deepthink;

        /**
         * <p>Required. Set to med_qa for medical Q&amp;A. Set to medical_report for physical examination report interpretation. You must have activated this capability and submitted a text question and a PDF file in the current turn.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>med_qa</p>
         */
        @NameInMap("directAgent")
        public String directAgent;

        /**
         * <p>Optional. After you activate voice output, set to true to read the response aloud. Set to false or omit this parameter to skip audio requests.</p>
         */
        @NameInMap("outputAudio")
        public Boolean outputAudio;

        /**
         * <p>Explicitly specify a JSON Boolean value. Set to false to return a complete JSON response or true to return an SSE stream. If omitted, the service returns an SSE stream if the received Accept header includes text/event-stream or X-DashScope-SSE is set to enable. Otherwise, it returns a complete JSON response.</p>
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

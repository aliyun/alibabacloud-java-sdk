// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261219.models;

import com.aliyun.tea.*;

public class ChatRequest extends TeaModel {
    /**
     * <p>Required. Specify requestId, sessionId, and historyOwner. If a fixed application is not bound, you must also specify appId.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("communication")
    public ChatRequestCommunication communication;

    /**
     * <p>Required object. Only messages are accepted. No default value is provided.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("data")
    public ChatRequestData data;

    /**
     * <p>Optional. Explicitly specify the Boolean value for responseStreaming. enableThinking controls deep thinking. For standard conversations in the Professional Edition, you can omit medQa and studyQa. The system selects medical Q&amp;A or study tutoring based on the question. Set the corresponding switch to false to disable the capability. Specifying a study agent requires additional authorization.</p>
     */
    @NameInMap("params")
    public ChatRequestParams params;

    public static ChatRequest build(java.util.Map<String, ?> map) throws Exception {
        ChatRequest self = new ChatRequest();
        return TeaModel.build(map, self);
    }

    public ChatRequest setCommunication(ChatRequestCommunication communication) {
        this.communication = communication;
        return this;
    }
    public ChatRequestCommunication getCommunication() {
        return this.communication;
    }

    public ChatRequest setData(ChatRequestData data) {
        this.data = data;
        return this;
    }
    public ChatRequestData getData() {
        return this.data;
    }

    public ChatRequest setParams(ChatRequestParams params) {
        this.params = params;
        return this;
    }
    public ChatRequestParams getParams() {
        return this.params;
    }

    public static class ChatRequestCommunicationUserInfo extends TeaModel {
        /**
         * <p>Optional string. The value can contain up to 256 UTF-16 code units. Null is not accepted. Passing an empty string for plain text requests can pass gateway validation. If the current or historical messages contain media, the value must be a non-blank string without control characters when provided. Omit this parameter if it is not used. Example: device-001.</p>
         * 
         * <strong>example:</strong>
         * <p>device-001</p>
         */
        @NameInMap("deviceId")
        public String deviceId;

        /**
         * <p>You can always omit this parameter. If omitted, the user remains anonymous and user memory is disabled. This parameter is not automatically required even if user mapping is configured. If explicitly provided, the value is validated based on the user binding and delegation rules of the business credential. This is not an Alibaba Cloud UID. The value must be a non-empty string of up to 256 characters and cannot contain leading or trailing whitespace characters or control characters. Example: user-001.</p>
         * 
         * <strong>example:</strong>
         * <p>user-001</p>
         */
        @NameInMap("userId")
        public String userId;

        /**
         * <p>Optional string. If omitted, no default value is added. This is the business user IP address declared by the customer and is not used to replace the trusted source IP address identified by the gateway. Empty strings are allowed, but null is not accepted. Example: 192.0.2.10.</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.10</p>
         */
        @NameInMap("userIp")
        public String userIp;

        /**
         * <p>Optional string. If omitted, no default value is added. Empty strings are allowed, but null is not accepted. Example: Sample user.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample user</p>
         */
        @NameInMap("userName")
        public String userName;

        public static ChatRequestCommunicationUserInfo build(java.util.Map<String, ?> map) throws Exception {
            ChatRequestCommunicationUserInfo self = new ChatRequestCommunicationUserInfo();
            return TeaModel.build(map, self);
        }

        public ChatRequestCommunicationUserInfo setDeviceId(String deviceId) {
            this.deviceId = deviceId;
            return this;
        }
        public String getDeviceId() {
            return this.deviceId;
        }

        public ChatRequestCommunicationUserInfo setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

        public ChatRequestCommunicationUserInfo setUserIp(String userIp) {
            this.userIp = userIp;
            return this;
        }
        public String getUserIp() {
            return this.userIp;
        }

        public ChatRequestCommunicationUserInfo setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

    public static class ChatRequestCommunication extends TeaModel {
        /**
         * <p>Conditionally required. You can omit this parameter if the credential is bound to a fixed application. If you specify this parameter, the value must match the bound value. This parameter is required if no application is bound. If the credential restricts available applications, specify an authorized application ID. Otherwise, you can customize the name. The value must be a non-empty string of up to 256 UTF-16 code units. It cannot contain leading or trailing whitespace characters or control characters.</p>
         * 
         * <strong>example:</strong>
         * <p>my-app</p>
         */
        @NameInMap("appId")
        public String appId;

        /**
         * <p>Optional string. If omitted, no default value is added and the parameter is passed as is. Empty strings are allowed, but null or non-string values are not accepted. Example: customer-service. This parameter is not used as a trusted authentication identity.</p>
         * 
         * <strong>example:</strong>
         * <p>customer-service</p>
         */
        @NameInMap("appScene")
        public String appScene;

        /**
         * <p>Required. GATEWAY indicates that the service manages the history. CLIENT indicates that you provide the history. Ensure session persistence by keeping this value consistent within the same session.</p>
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
         * <p>chat-example-001</p>
         */
        @NameInMap("requestId")
        public String requestId;

        /**
         * <p>Required. Generate the value for the first call and reuse it for subsequent calls in the same session. The value must be 1 to 128 characters in length and can contain only letters, digits, periods, underscores, and hyphens. Colons are not allowed.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>chat-session-001</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        /**
         * <p>Optional object. If omitted, the user identity remains anonymous. This parameter is not automatically required even if user mapping is configured. Explicit user values are validated based on the credential binding and delegation rules. Other fields are optional context.</p>
         */
        @NameInMap("userInfo")
        public ChatRequestCommunicationUserInfo userInfo;

        public static ChatRequestCommunication build(java.util.Map<String, ?> map) throws Exception {
            ChatRequestCommunication self = new ChatRequestCommunication();
            return TeaModel.build(map, self);
        }

        public ChatRequestCommunication setAppId(String appId) {
            this.appId = appId;
            return this;
        }
        public String getAppId() {
            return this.appId;
        }

        public ChatRequestCommunication setAppScene(String appScene) {
            this.appScene = appScene;
            return this;
        }
        public String getAppScene() {
            return this.appScene;
        }

        public ChatRequestCommunication setHistoryOwner(String historyOwner) {
            this.historyOwner = historyOwner;
            return this;
        }
        public String getHistoryOwner() {
            return this.historyOwner;
        }

        public ChatRequestCommunication setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public ChatRequestCommunication setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

        public ChatRequestCommunication setUserInfo(ChatRequestCommunicationUserInfo userInfo) {
            this.userInfo = userInfo;
            return this;
        }
        public ChatRequestCommunicationUserInfo getUserInfo() {
            return this.userInfo;
        }

    }

    public static class ChatRequestDataMessages extends TeaModel {
        /**
         * <p>Required. For text, you can pass a string directly or use a content block with type=text and fill in the text field. If image input is activated, use a content block with type=image_url and fill in the imageUrl field. Image references can be non-empty strings or objects containing only the url field. The value must be an HTTPS image URL accessible by the service or a complete Base64 data URL. The type=image and the image field with the same name are compatible. For each block, specify only the type and the corresponding content field. The assistant history accepts only text. If file input is activated for the agent in use, provide the file URL according to the integration conventions of the agent. For image examples, see Appendix A.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Hello, please tell me about today&quot;s tech news</p>
         */
        @NameInMap("content")
        public Object content;

        /**
         * <p>Required. The value can only be user or assistant and is case-sensitive. Both hosting modes must end with the user message for the current turn. Values such as system, tool, unknown roles, or two consecutive user messages are not accepted. The assistant role can only contain text history.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        @NameInMap("role")
        public String role;

        public static ChatRequestDataMessages build(java.util.Map<String, ?> map) throws Exception {
            ChatRequestDataMessages self = new ChatRequestDataMessages();
            return TeaModel.build(map, self);
        }

        public ChatRequestDataMessages setContent(Object content) {
            this.content = content;
            return this;
        }
        public Object getContent() {
            return this.content;
        }

        public ChatRequestDataMessages setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

    }

    public static class ChatRequestData extends TeaModel {
        /**
         * <p>Required non-empty array. For GATEWAY, pass only the user message for the current turn. For CLIENT, you can pass paired user and assistant historical messages first, followed by the user message for the current turn.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("messages")
        public java.util.List<ChatRequestDataMessages> messages;

        public static ChatRequestData build(java.util.Map<String, ?> map) throws Exception {
            ChatRequestData self = new ChatRequestData();
            return TeaModel.build(map, self);
        }

        public ChatRequestData setMessages(java.util.List<ChatRequestDataMessages> messages) {
            this.messages = messages;
            return this;
        }
        public java.util.List<ChatRequestDataMessages> getMessages() {
            return this.messages;
        }

    }

    public static class ChatRequestParams extends TeaModel {
        /**
         * <p>Optional. Use the exact string debug_level=DEBUG1 to request debugging and diagnostics. When public diagnostics results are generated, you can read them in data.debug. Fields can be omitted.</p>
         * 
         * <strong>example:</strong>
         * <p>debug_level=DEBUG1</p>
         */
        @NameInMap("debug")
        public Object debug;

        /**
         * <p>Optional. Use the string true or false. For standard conversations, we recommend that you use the Boolean parameter enableThinking. If both are passed, enableThinking takes precedence.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("deepthink")
        public String deepthink;

        /**
         * <p>Omit this field for standard conversations. If authorized, you can set this parameter to study_qa to specify the study agent. If you are not authorized, an HTTP 403 error and PERMISSION_ERROR are returned. To directly call medical services, use MedicalAgentChat of Qwen Health.</p>
         * 
         * <strong>example:</strong>
         * <p>study_qa</p>
         */
        @NameInMap("directAgent")
        public String directAgent;

        /**
         * <p>Optional Boolean value. Controls mixed text and image output when enabled by the selected agent. The gateway retains and passes down this parameter. The default behavior and supported card types follow the agent contract, and no unified default is assumed. Public messages and cards are still parsed based on mimeType and metaData.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enableTextImageMixed")
        public Boolean enableTextImageMixed;

        /**
         * <p>Optional. The support status, range, default value, and combination constraints are determined by the selected agent. The gateway does not fabricate a unified default value.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("maxTokens")
        public Integer maxTokens;

        /**
         * <p>Optional. If voice output is activated, set this parameter to true to read the answer aloud. Set this parameter to false or omit it to disable audio output.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("outputAudio")
        public Boolean outputAudio;

        /**
         * <p>Explicitly specify a JSON Boolean value. Set this parameter to false to return a full JSON response, or true to return an SSE stream. If omitted, the service returns an SSE stream if the received Accept header includes text/event-stream or X-DashScope-SSE is set to enable. Otherwise, a full JSON response is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("responseStreaming")
        public Boolean responseStreaming;

        /**
         * <p>Optional. The support status, range, default value, and combination constraints are determined by the selected agent. The gateway does not fabricate a unified default value.</p>
         * 
         * <strong>example:</strong>
         * <p>0.7</p>
         */
        @NameInMap("temperature")
        public Float temperature;

        /**
         * <p>Optional. The support status, range, default value, and combination constraints are determined by the selected agent. The gateway does not fabricate a unified default value.</p>
         * 
         * <strong>example:</strong>
         * <p>0.8</p>
         */
        @NameInMap("topP")
        public Float topP;

        public static ChatRequestParams build(java.util.Map<String, ?> map) throws Exception {
            ChatRequestParams self = new ChatRequestParams();
            return TeaModel.build(map, self);
        }

        public ChatRequestParams setDebug(Object debug) {
            this.debug = debug;
            return this;
        }
        public Object getDebug() {
            return this.debug;
        }

        public ChatRequestParams setDeepthink(String deepthink) {
            this.deepthink = deepthink;
            return this;
        }
        public String getDeepthink() {
            return this.deepthink;
        }

        public ChatRequestParams setDirectAgent(String directAgent) {
            this.directAgent = directAgent;
            return this;
        }
        public String getDirectAgent() {
            return this.directAgent;
        }

        public ChatRequestParams setEnableTextImageMixed(Boolean enableTextImageMixed) {
            this.enableTextImageMixed = enableTextImageMixed;
            return this;
        }
        public Boolean getEnableTextImageMixed() {
            return this.enableTextImageMixed;
        }

        public ChatRequestParams setMaxTokens(Integer maxTokens) {
            this.maxTokens = maxTokens;
            return this;
        }
        public Integer getMaxTokens() {
            return this.maxTokens;
        }

        public ChatRequestParams setOutputAudio(Boolean outputAudio) {
            this.outputAudio = outputAudio;
            return this;
        }
        public Boolean getOutputAudio() {
            return this.outputAudio;
        }

        public ChatRequestParams setResponseStreaming(Boolean responseStreaming) {
            this.responseStreaming = responseStreaming;
            return this;
        }
        public Boolean getResponseStreaming() {
            return this.responseStreaming;
        }

        public ChatRequestParams setTemperature(Float temperature) {
            this.temperature = temperature;
            return this;
        }
        public Float getTemperature() {
            return this.temperature;
        }

        public ChatRequestParams setTopP(Float topP) {
            this.topP = topP;
            return this;
        }
        public Float getTopP() {
            return this.topP;
        }

    }

}

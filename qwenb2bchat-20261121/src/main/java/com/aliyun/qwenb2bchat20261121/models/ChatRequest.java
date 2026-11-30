// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261121.models;

import com.aliyun.tea.*;

public class ChatRequest extends TeaModel {
    /**
     * <p>The required object that carries the business request ID, customer session, and history ownership. The business application or user identity is provided according to credential binding or delegation rules. It is not a container for POP system UIDs.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("communication")
    public ChatRequestCommunication communication;

    /**
     * <p>The required object that only accepts messages. No default value.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("data")
    public ChatRequestData data;

    /**
     * <p>The optional business parameter object, which cannot be null. responseStreaming selects the response format, and historyOwner is filled in communication. Agent extensions forward JSON values and are used only when explicitly agreed upon by the selected agent. The extension types, allowed values, default values, and combination constraints are subject to the integration conventions of the selected agent.</p>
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
         * <p>The optional string, up to 256 UTF-16 code units. Null is not accepted. Passing an empty string for plain text requests can pass gateway verification. If the current turn or history messages contain media, it must be a non-blank string without control characters when provided. Omit it when not in use. Example: device-001.</p>
         * 
         * <strong>example:</strong>
         * <p>device-001</p>
         */
        @NameInMap("deviceId")
        public String deviceId;

        /**
         * <p>This field can always be omitted. If omitted, the user remains anonymous and user memory is not enabled. It does not automatically become required when user mapping is configured. If explicitly provided, it is verified according to the user binding or delegation rules of the business credentials. It is not an Alibaba Cloud UID. It must be non-empty, up to 256 characters long, and contain no leading or trailing whitespace or control characters. Example: user-001.</p>
         * 
         * <strong>example:</strong>
         * <p>user-001</p>
         */
        @NameInMap("userId")
        public String userId;

        /**
         * <p>The optional string. If omitted, no value is added. It is the business user IP declared by the customer and is not used to replace the trusted source IP identified by the gateway. Empty strings are allowed, but null is not accepted. Example: 192.0.2.10.</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.10</p>
         */
        @NameInMap("userIp")
        public String userIp;

        /**
         * <p>The optional string. If omitted, no value is added. Empty strings are allowed, but null is not accepted. Example: Sample User.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample User</p>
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
         * <p>The conditionally required field, which depends on the application authorization of the business credentials. It can be omitted for fixed applications. If provided, it must match the bound value. In delegation scenarios, provide it according to the authorization. The identity value must be non-empty, up to 256 characters long, and contain no leading or trailing whitespace or control characters. Example: example-app.</p>
         * 
         * <strong>example:</strong>
         * <p>example-app</p>
         */
        @NameInMap("appId")
        public String appId;

        /**
         * <p>The optional string. If omitted, no value is added, and it is passed as is. Empty strings are allowed, but null or non-string values are not accepted. Example: customer-service. It is not used as a trusted authentication identity.</p>
         * 
         * <strong>example:</strong>
         * <p>customer-service</p>
         */
        @NameInMap("appScene")
        public String appScene;

        /**
         * <p>The required field for each turn, which must be GATEWAY or CLIENT. It is case-sensitive and has no default value. For GATEWAY, pass only the <code>user</code> message for the current turn. For CLIENT, pass the paired <code>user</code> and <code>assistant</code> history and the <code>user</code> message for the current turn. It cannot be switched after the first determination; otherwise, a 409 error is returned. It can only be placed in communication.historyOwner, not at the top level or in params.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>GATEWAY</p>
         */
        @NameInMap("historyOwner")
        public String historyOwner;

        /**
         * <p>The required field, which must be exactly the same as X-Request-Id. It must match the pattern [A-Za-z0-9._:-]{1,128} and must not use the gw-ingress- prefix. Example: chat-20261118-001. It is used for correlation and is not an execution deduplication token.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>chat-20261118-001</p>
         */
        @NameInMap("requestId")
        public String requestId;

        /**
         * <p>The required field. The session ID created by the customer, which must match the pattern [A-Za-z0-9._:-]{1,512}. Example: conversation-001. Reuse it to continue the conversation in the same session, and keep the same identity and historyOwner. No default value. It is different from the business user ID, order number, or service instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>conversation-001</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        /**
         * <p>The optional object. If omitted, the user identity remains anonymous. It does not become required simply because user mapping is configured. Explicit user values are verified according to credential binding or delegation rules. Other fields are optional context.</p>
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
         * <p>The required field. For text, you can directly pass a string or use a content block with type=text and fill in the text field. When image input is enabled, use a content block with type=image_url and fill in the imageUrl field. Image references can be non-empty strings or objects containing only url. The value must be an HTTPS image URL accessible to the service or a complete Base64 data URL. The compatible type=image and the identically named image field are supported. For each block, fill in only the type and the corresponding content field. The <code>assistant</code> history only accepts text. If you have confirmed that the agent in use has the file input capability enabled, provide the file URL according to the integration conventions of the agent. For image examples, see Appendix A.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Hello, please introduce today&quot;s technology news</p>
         */
        @NameInMap("content")
        public Object content;

        /**
         * <p>The required field, which can only be user or assistant. It is case-sensitive. Both hosting modes end with the <code>user</code> message for the current turn. system, tool, unknown roles, or two consecutive <code>user</code> messages are not accepted. The <code>assistant</code> history can only contain text.</p>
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
         * <p>The required non-empty array. For GATEWAY, there is exactly one <code>user</code> message for the current turn per round. For CLIENT, there are zero to multiple complete pairs of <code>user</code> and <code>assistant</code> history, followed by the <code>user</code> message for the current turn. The number of history entries is limited by the tenant policy. Each message can only have role and content.</p>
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
         * <p>The optional field. Use the exact string debug_level=DEBUG1 to request joint debugging diagnostics. When public diagnostic results are generated, they can be read in data.debug. Fields are allowed to be missing.</p>
         * 
         * <strong>example:</strong>
         * <p>debug_level=DEBUG1</p>
         */
        @NameInMap("debug")
        public Object debug;

        /**
         * <p>The optional string. The exact string true requests deep thinking. The string false or omission uses normal routing. The JSON Boolean value true does not enable deep thinking in the hub. Deep thinking also requires the corresponding capability to be enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("deepthink")
        public String deepthink;

        /**
         * <p>The optional string that selects the agent to use for the current turn. It must be an exact match for the authorization scope. It cannot be null, blank, or contain leading or trailing whitespace characters. If there is no authorization, a 403 DIRECT_AGENT_FORBIDDEN error is returned. Use med_qa for medical Q&amp;A with authorization and study_qa for learning Q&amp;A. If omitted, the default service processing method is used.</p>
         * 
         * <strong>example:</strong>
         * <p>med_qa</p>
         */
        @NameInMap("directAgent")
        public String directAgent;

        /**
         * <p>The optional Boolean value that controls text-and-image mixed output when enabled by the selected agent. The gateway retains and passes it down. The default behavior and supported card types are subject to the agent contract. Do not assume a unified default. Public messages and cards are still parsed according to mimeType and metaData.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enableTextImageMixed")
        public Boolean enableTextImageMixed;

        /**
         * <p>The optional field. The support status, range, default value, and combination constraints are determined by the selected agent. The gateway does not fabricate a unified default.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("maxTokens")
        public Integer maxTokens;

        /**
         * <p>The optional JSON Boolean value. true requests the gateway to read the business response aloud. The HTTP audio resource must be enabled, and the response must contain readable text. false or omission does not request additional speech. The JSON response may contain audioFrames, and SSE may have separate audio events.</p>
         */
        @NameInMap("outputAudio")
        public Boolean outputAudio;

        /**
         * <p>The optional JSON Boolean value. false returns a complete JSON response at once, and true returns SSE. If omitted, SSE is used if the actual back-to-origin Accept header includes text/event-stream or X-DashScope-SSE is enable. Otherwise, JSON is used. Strings, numbers, and null are all invalid. Explicitly passing a value is recommended.</p>
         */
        @NameInMap("responseStreaming")
        public Boolean responseStreaming;

        /**
         * <p>The optional field. The support status, range, default value, and combination constraints are determined by the selected agent. The gateway does not fabricate a unified default.</p>
         * 
         * <strong>example:</strong>
         * <p>0.7</p>
         */
        @NameInMap("temperature")
        public Float temperature;

        /**
         * <p>The optional field. The support status, range, default value, and combination constraints are determined by the selected agent. The gateway does not fabricate a unified default.</p>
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

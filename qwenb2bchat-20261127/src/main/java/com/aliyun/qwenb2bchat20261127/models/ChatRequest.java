// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261127.models;

import com.aliyun.tea.*;

public class ChatRequest extends TeaModel {
    /**
     * <p>Required object. Carries the business request ID, customer session, and history ownership. The business application or user identity is provided according to credential binding or delegation rules. It is not a container for POP system UIDs.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("communication")
    public ChatRequestCommunication communication;

    /**
     * <p>Required object. Only messages is accepted. No default value.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("data")
    public ChatRequestData data;

    /**
     * <p>Optional business parameter object, cannot be null. responseStreaming selects the response format, and historyOwner is filled in communication. Agent extensions forward JSON values and are used only after explicit agreement with the selected agent. Extension types, allowed values, default values, and combination constraints are subject to the integration conventions of the selected agent.</p>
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
         * <p>Optional string, up to 256 UTF-16 code units. null is not accepted. Passing an empty string for plain text requests can pass gateway validation. If the current turn or history messages contain media, it must be a non-whitespace string without control characters when provided. Omit if not used. Example: device-001.</p>
         * 
         * <strong>example:</strong>
         * <p>device-001</p>
         */
        @NameInMap("deviceId")
        public String deviceId;

        /**
         * <p>Can always be omitted. If omitted, the user remains anonymous and user memory is not enabled. It does not automatically become required because user mapping is configured. If explicitly provided, it is validated against the user binding/delegation rules of the business credentials. Not an Alibaba Cloud UID. Must be non-empty, up to 256 characters, and contain no leading or trailing whitespace or control characters. Example: user-001.</p>
         * 
         * <strong>example:</strong>
         * <p>user-001</p>
         */
        @NameInMap("userId")
        public String userId;

        /**
         * <p>Optional string. If omitted, no value is added. The business user IP declared by the customer, not used to replace the trusted source IP identified by the gateway. Empty strings are allowed, but null is not accepted. Example: 192.0.2.10.</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.10</p>
         */
        @NameInMap("userIp")
        public String userIp;

        /**
         * <p>Optional string. If omitted, no value is added. Empty strings are allowed, but null is not accepted. Example: Sample User.</p>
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
         * <p>Conditionally required, depending on the application authorization of the business credentials. Can be omitted for fixed applications. If provided, it must match the bound value. Provided according to authorization in delegation scenarios. The identity value must be non-empty, up to 256 characters, and contain no leading or trailing whitespace or control characters. Example: example-app.</p>
         * 
         * <strong>example:</strong>
         * <p>example-app</p>
         */
        @NameInMap("appId")
        public String appId;

        /**
         * <p>Optional string. If omitted, no value is added and it is passed as is. Empty strings are allowed, but null or non-strings are not accepted. Example: customer-service. Not used as a trusted authentication identity.</p>
         * 
         * <strong>example:</strong>
         * <p>customer-service</p>
         */
        @NameInMap("appScene")
        public String appScene;

        /**
         * <p>Required for each turn. GATEWAY or CLIENT, case-sensitive, no default. For GATEWAY, pass only the user message for the current turn. For CLIENT, pass paired user/assistant history and the user message for the current turn. Cannot be switched after the initial determination, otherwise a 409 error is returned. Must be placed in communication.historyOwner, not at the top level or in params.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>GATEWAY</p>
         */
        @NameInMap("historyOwner")
        public String historyOwner;

        /**
         * <p>Required. Must be exactly the same as X-Request-Id. The format is [A-Za-z0-9._:-]{1,128}. The gw-ingress- prefix is not allowed. Example: chat-20261118-001. Used for correlation, not as an execution deduplication token.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>chat-20261118-001</p>
         */
        @NameInMap("requestId")
        public String requestId;

        /**
         * <p>Required. The session ID created by the customer, matching [A-Za-z0-9._:-]{1,512}, such as conversation-001. Reused when continuing the conversation in the same session, keeping the same identity and historyOwner. No default value. It is different from the business user identifier, order number, or service instance ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>conversation-001</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        /**
         * <p>Optional object. If omitted, the user identity remains anonymous. It does not become required simply because user mapping is configured. Explicit user values are validated against credential binding/delegation rules. Other fields are optional context.</p>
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
         * <p>Required. For text, you can directly pass a string, or use a content block with type=text and fill in text. When image input is enabled, use a content block with type=image_url and fill in imageUrl. Image references can be non-empty strings or objects containing only url, with the value being an HTTPS image URL accessible by the service or a complete Base64 Data URL. Compatible with type=image and the identically named image field. For each block, fill in only the type and the corresponding content field. assistant history only accepts text. If you have confirmed that the agent in use has file input enabled, provide the file URL according to the integration conventions of that agent. For image examples, see Appendix A.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Hello, please introduce today&quot;s tech news</p>
         */
        @NameInMap("content")
        public Object content;

        /**
         * <p>Required. Only user or assistant, case-sensitive. Both hosting modes end with the user message for the current turn. system, tool, unknown roles, or two consecutive user messages are not accepted. assistant can only be text history.</p>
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
         * <p>Required non-empty array. For GATEWAY, exactly one user message for the current turn per round. For CLIENT, zero to multiple complete pairs of user/assistant history, followed by the user message for the current turn. The number of history messages is limited by the tenant policy. Each message can only have role and content.</p>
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
         * <p>Optional. Use the exact string debug_level=DEBUG1 to request joint debugging and diagnostics. When public diagnostic results are generated, they can be read in data.debug. Fields are allowed to be missing.</p>
         * 
         * <strong>example:</strong>
         * <p>debug_level=DEBUG1</p>
         */
        @NameInMap("debug")
        public Object debug;

        /**
         * <p>Optional string. The exact string true requests deep thinking, while the string false or omission uses normal routing. The JSON boolean value true does not enable deep thinking in the hub. Deep thinking also requires the corresponding capability to be enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("deepthink")
        public String deepthink;

        /**
         * <p>Optional string. Selects the agent to use for the current turn, which must be an exact match for the authorization scope. Cannot be null, empty, or contain leading or trailing whitespace characters. Returns 403 DIRECT_AGENT_FORBIDDEN if lacking authorization. Medical Q&amp;A with authorization uses med_qa, and learning Q&amp;A uses study_qa. If omitted, the service default processing method is used.</p>
         * 
         * <strong>example:</strong>
         * <p>med_qa</p>
         */
        @NameInMap("directAgent")
        public String directAgent;

        /**
         * <p>Optional boolean value. Controls text-image mixed layout output when enabled by the selected agent. The gateway retains and passes it down. Default behavior and supported card types are subject to the agent contract, and no unified default is assumed. Public messages and cards are still parsed according to mimeType/metaData.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enableTextImageMixed")
        public Boolean enableTextImageMixed;

        /**
         * <p>Optional. Support, range, default, and combination constraints are determined by the selected agent. The gateway does not fabricate a unified default.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("maxTokens")
        public Integer maxTokens;

        /**
         * <p>Optional JSON boolean value. true requests the gateway to read the business response aloud, requiring HTTP audio resources to be enabled and the response to contain readable text. false or omission does not request additional speech. JSON responses may contain audioFrames, and SSE may have separate audio events.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("outputAudio")
        public Boolean outputAudio;

        /**
         * <p>Optional JSON boolean value. false returns a single complete JSON, and true returns SSE. If omitted, SSE is used if the actual back-to-origin Accept contains text/event-stream or X-DashScope-SSE is enable; otherwise, JSON is used. Strings, numbers, and null are all invalid. It is recommended to pass the value explicitly.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("responseStreaming")
        public Boolean responseStreaming;

        /**
         * <p>Optional. Support, range, default, and combination constraints are determined by the selected agent. The gateway does not fabricate a unified default.</p>
         * 
         * <strong>example:</strong>
         * <p>0.7</p>
         */
        @NameInMap("temperature")
        public Float temperature;

        /**
         * <p>Optional. Support, range, default, and combination constraints are determined by the selected agent. The gateway does not fabricate a unified default.</p>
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

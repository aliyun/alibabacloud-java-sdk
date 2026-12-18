// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bchat20261215.models;

import com.aliyun.tea.*;

public class ChatRequest extends TeaModel {
    /**
     * <p>必填。填写 requestId、sessionId 和 historyOwner。未绑定固定应用时还要填写 appId。</p>
     */
    @NameInMap("communication")
    public ChatRequestCommunication communication;

    /**
     * <p>必填对象，仅接受 messages。没有默认值。</p>
     */
    @NameInMap("data")
    public ChatRequestData data;

    /**
     * <p>可选。建议显式填写布尔值 responseStreaming。enableThinking 控制深度思考。专业版普通对话可省略 medQa 和 studyQa，系统根据问题选择医疗问答或学习辅导。将对应开关设为 false 可关闭该能力。指定学习 Agent 需另获授权。</p>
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
         * <p>可选字符串，最多 256 个 UTF-16 代码单元，不接受 null。纯文本请求传空字符串可通过网关校验。如果本轮或历史消息包含媒体，提供时须为非空白且不含控制字符的字符串。不使用时省略。例 device-001。</p>
         * 
         * <strong>example:</strong>
         * <p>device-001</p>
         */
        @NameInMap("deviceId")
        public String deviceId;

        /**
         * <p>始终可省略，省略保持匿名且不启用用户记忆；不因配置了用户映射自动变成必填。显式提供按业务凭据的用户绑定/委托规则校验。不是阿里云 UID；非空、最长256字符、无首尾空白或控制字符。例 user-001。</p>
         * 
         * <strong>example:</strong>
         * <p>user-001</p>
         */
        @NameInMap("userId")
        public String userId;

        /**
         * <p>可选字符串，省略不补值；客户声明的业务用户 IP，不用于替代网关识别的可信来源 IP。允许空串，不接受 null。例 192.0.2.10。</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.10</p>
         */
        @NameInMap("userIp")
        public String userIp;

        /**
         * <p>可选字符串，省略不补值；允许空串，不接受 null。例 示例用户。</p>
         * 
         * <strong>example:</strong>
         * <p>示例用户</p>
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
         * <p>条件必填。凭据已绑定固定应用时可省略，填写时须与绑定值一致。未绑定时必填。若凭据限制了可用应用，请填写已获授权的应用标识，否则可自行命名。使用非空字符串，最长 256 个 UTF-16 代码单元，首尾不能有空白字符，不能含控制字符。</p>
         * 
         * <strong>example:</strong>
         * <p>my-app</p>
         */
        @NameInMap("appId")
        public String appId;

        /**
         * <p>可选字符串，省略不补值，原样传递；允许空串，不接受 null 或非字符串。例 customer-service。不作为可信鉴权身份。</p>
         * 
         * <strong>example:</strong>
         * <p>customer-service</p>
         */
        @NameInMap("appScene")
        public String appScene;

        /**
         * <p>必填。GATEWAY 表示服务管理历史，CLIENT 表示您自行提供历史。同一会话保持一致。</p>
         * 
         * <strong>example:</strong>
         * <p>GATEWAY</p>
         */
        @NameInMap("historyOwner")
        public String historyOwner;

        /**
         * <p>必填。与请求头 X-Request-Id 使用同一个值。限 1–128 位英文字母、数字、点、下划线和连字符，不含冒号。不能以 gw-ingress- 开头。</p>
         * 
         * <strong>example:</strong>
         * <p>chat-example-001</p>
         */
        @NameInMap("requestId")
        public String requestId;

        /**
         * <p>必填。首次调用自行生成，同一会话续聊时复用。限 1–128 位英文字母、数字、点、下划线和连字符，不含冒号。</p>
         * 
         * <strong>example:</strong>
         * <p>chat-session-001</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        /**
         * <p>可选对象，省略用户身份保持匿名，不因配置用户映射而必填。显式用户值按凭据绑定/委托规则校验；其他字段是可选上下文。</p>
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
         * <p>必填。文本可直接传字符串，也可使用 type=text 的内容块并填写 text。已开通图片输入时，使用 type=image_url 的内容块并填写 imageUrl。图片引用可用非空字符串或仅含 url 的对象，取值为服务可访问的 HTTPS 图片地址或完整 Base64 Data URL。兼容 type=image 和同名 image 字段。每块只填写 type 和对应的内容字段，assistant 历史仅接受文本。已确认所用 Agent 开通文件输入时，按该 Agent 的接入约定提供文件 URL。图片示例见附录 A。</p>
         * 
         * <strong>example:</strong>
         * <p>你好，请介绍一下今天的科技新闻。</p>
         */
        @NameInMap("content")
        public Object content;

        /**
         * <p>必填，仅 user 或 assistant，区分大小写。两种托管模式都以本轮 user 结尾；不接受 system、tool、未知角色或连续两条 user。assistant 只能是文本历史。</p>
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
         * <p>必填非空数组。GATEWAY 每轮只传本轮 user 消息。CLIENT 可先传成对的 user 和 assistant 历史消息，再附本轮 user 消息。</p>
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
         * <p>可选。使用精确字符串 debug_level=DEBUG1 请求联调诊断。公开诊断结果产生时可在 data.debug 中读取，字段允许缺省。</p>
         * 
         * <strong>example:</strong>
         * <p>debug_level=DEBUG1</p>
         */
        @NameInMap("debug")
        public Object debug;

        /**
         * <p>可选。使用字符串 &quot;true&quot; 或 &quot;false&quot;。普通对话推荐使用布尔参数 enableThinking，同时传入时以 enableThinking 为准。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("deepthink")
        public String deepthink;

        /**
         * <p>普通对话省略此字段。如已获授权，可填 study_qa 指定学习 Agent。未获授权时返回 HTTP 403 和 PERMISSION_ERROR。直接调用医疗服务请使用千问健康的 MedicalAgentChat。</p>
         * 
         * <strong>example:</strong>
         * <p>study_qa</p>
         */
        @NameInMap("directAgent")
        public String directAgent;

        /**
         * <p>可选布尔值，所选 Agent 已开放时控制图文混排输出。网关保留并下传；缺省行为与支持的卡片类型按 Agent 契约，不假定统一默认。公开消息和卡片仍按 mimeType/metaData 解析。</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enableTextImageMixed")
        public Boolean enableTextImageMixed;

        /**
         * <p>可选，支持情况、范围、缺省和组合约束由所选 Agent 决定；网关不虚构统一默认。</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        @NameInMap("maxTokens")
        public Integer maxTokens;

        /**
         * <p>可选。开通语音输出后，传布尔值 true 朗读回答。传 false 或省略时不请求音频。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("outputAudio")
        public Boolean outputAudio;

        /**
         * <p>建议显式填写 JSON 布尔值。false 返回完整 JSON，true 返回 SSE。省略时，若服务收到的 Accept 包含 text/event-stream 或 X-DashScope-SSE 为 enable，则返回 SSE，否则返回完整 JSON。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("responseStreaming")
        public Boolean responseStreaming;

        /**
         * <p>可选，支持情况、范围、缺省和组合约束由所选 Agent 决定；网关不虚构统一默认。</p>
         * 
         * <strong>example:</strong>
         * <p>0.7</p>
         */
        @NameInMap("temperature")
        public Float temperature;

        /**
         * <p>可选，支持情况、范围、缺省和组合约束由所选 Agent 决定；网关不虚构统一默认。</p>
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

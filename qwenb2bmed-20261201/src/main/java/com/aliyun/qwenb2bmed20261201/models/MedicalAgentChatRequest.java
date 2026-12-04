// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bmed20261201.models;

import com.aliyun.tea.*;

public class MedicalAgentChatRequest extends TeaModel {
    /**
     * <p>必填对象，承载业务请求号、客户会话和历史归属；业务应用/用户身份按凭据规则提供。</p>
     */
    @NameInMap("communication")
    public MedicalAgentChatRequestCommunication communication;

    /**
     * <p>必填对象，仅接受 messages。</p>
     */
    @NameInMap("data")
    public MedicalAgentChatRequestData data;

    /**
     * <p>必填对象，须显式包含 directAgent（med_qa 或已授权的 medical_report）与布尔值 responseStreaming（false 返回完整 JSON，true 返回 SSE）；扩展参数按已开通服务约定填写。</p>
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
         * <p>可选字符串，最多 256 个 UTF-16 代码单元；媒体请求实际填写时须非空白且不含控制字符。</p>
         * 
         * <strong>example:</strong>
         * <p>device-001</p>
         */
        @NameInMap("deviceId")
        public String deviceId;

        /**
         * <p>可选，非空且最多 256 个 UTF-16 代码单元，首尾无空白且不含控制字符。</p>
         * 
         * <strong>example:</strong>
         * <p>user-001</p>
         */
        @NameInMap("userId")
        public String userId;

        /**
         * <p>可选字符串，省略不补值。</p>
         * 
         * <strong>example:</strong>
         * <p>192.0.2.10</p>
         */
        @NameInMap("userIp")
        public String userIp;

        /**
         * <p>可选字符串，省略不补值。</p>
         * 
         * <strong>example:</strong>
         * <p>示例用户</p>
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
         * <p>未绑定固定应用的凭据必填，传入您自定义的非空应用标识（如 my-app）；已配置固定应用绑定的凭据可省略，显式传入时须与绑定值一致。最多 256 个 UTF-16 代码单元，首尾无空白且不含控制字符。</p>
         * 
         * <strong>example:</strong>
         * <p>my-app</p>
         */
        @NameInMap("appId")
        public String appId;

        /**
         * <p>可选字符串，省略不补值，原样传递；不作为鉴权身份。</p>
         * 
         * <strong>example:</strong>
         * <p>medical-qa</p>
         */
        @NameInMap("appScene")
        public String appScene;

        /**
         * <p>每轮必填 GATEWAY 或 CLIENT，区分大小写。GATEWAY 仅传本轮 user；CLIENT 按 user/assistant 成对携带历史并追加本轮 user。同一会话不可中途切换。</p>
         * 
         * <strong>example:</strong>
         * <p>GATEWAY</p>
         */
        @NameInMap("historyOwner")
        public String historyOwner;

        /**
         * <p>必填，与请求头 X-Request-Id 完全一致；允许 1 至 128 位字母、数字或 . _ : -，不得使用保留前缀 gw-ingress-。</p>
         * 
         * <strong>example:</strong>
         * <p>med-req-001</p>
         */
        @NameInMap("requestId")
        public String requestId;

        /**
         * <p>必填，客户创建的会话 ID，匹配 [A-Za-z0-9._:-]{1,512}。同一会话续聊复用并保持相同身份与 historyOwner。</p>
         * 
         * <strong>example:</strong>
         * <p>med-session-001</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        /**
         * <p>可选对象，省略用户身份保持匿名；显式提供时按凭据规则校验。</p>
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
         * <p>必填。文本可直接传字符串，也可使用 type=text 与 type=image_url 内容块数组（支持 HTTPS 图片 URL 或完整 Base64 Data URL）。</p>
         * 
         * <strong>example:</strong>
         * <p>体检报告中的血红蛋白这一项是什么意思？</p>
         */
        @NameInMap("content")
        public Object content;

        /**
         * <p>必填，仅 user 或 assistant，区分大小写；最后一条须为本轮 user，assistant 仅支持文本。</p>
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
         * <p>必填非空数组。GATEWAY 仅传本轮一条 user；CLIENT 按 user/assistant 成对提供历史并追加本轮 user。</p>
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
         * <p>可选字符串。精确字符串 true 开启深度思考，字符串 false 或省略关闭。JSON 布尔值 true 不会开启深度思考。</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("deepthink")
        public String deepthink;

        /**
         * <p>必填字符串，区分大小写且首尾无空白。支持 med_qa（医疗问答）或已授权的 medical_report（体检报告解读）。</p>
         * 
         * <strong>example:</strong>
         * <p>med_qa</p>
         */
        @NameInMap("directAgent")
        public String directAgent;

        /**
         * <p>可选 JSON 布尔值。业务已开通 HTTP 音频输出时，true 请求合成音频，false 或省略不主动请求。</p>
         */
        @NameInMap("outputAudio")
        public Boolean outputAudio;

        /**
         * <p>必填 JSON 布尔值：false 返回一次完整 JSON，true 返回 SSE 流式响应。即使设置了 Accept 或 X-DashScope-SSE，也必须显式传入本字段。</p>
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

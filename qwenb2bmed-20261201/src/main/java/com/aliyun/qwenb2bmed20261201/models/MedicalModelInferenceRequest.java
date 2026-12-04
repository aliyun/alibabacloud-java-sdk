// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bmed20261201.models;

import com.aliyun.tea.*;

public class MedicalModelInferenceRequest extends TeaModel {
    /**
     * <p>必填对象，承载业务请求号、客户会话和历史归属；业务应用/用户身份按凭据规则提供。</p>
     */
    @NameInMap("communication")
    public MedicalModelInferenceRequestCommunication communication;

    /**
     * <p>必填对象，仅接受 messages。</p>
     */
    @NameInMap("data")
    public MedicalModelInferenceRequestData data;

    /**
     * <p>必填对象，须显式包含布尔值 responseStreaming（false 返回完整 JSON，true 返回 SSE）；扩展参数按已开通服务约定填写。</p>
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
         * <p>med-model-001</p>
         */
        @NameInMap("requestId")
        public String requestId;

        /**
         * <p>必填，客户创建的会话 ID，匹配 [A-Za-z0-9._:-]{1,512}。同一会话续聊复用并保持相同身份与 historyOwner。</p>
         * 
         * <strong>example:</strong>
         * <p>med-model-session-001</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        /**
         * <p>可选对象，省略用户身份保持匿名；显式提供时按凭据规则校验。</p>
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
         * <p>必填非空数组。GATEWAY 仅传本轮一条 user；CLIENT 按 user/assistant 成对提供历史并追加本轮 user。</p>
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
         * <p>必填字符串，选择已开通的医疗模型，区分大小写且首尾无空白；例如 med_qwen4-vl-125，具体可用模型名称以已开通授权为准。本接口不接受 params.directAgent。</p>
         * 
         * <strong>example:</strong>
         * <p>med_qwen4-vl-125</p>
         */
        @NameInMap("modelName")
        public String modelName;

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

        public MedicalModelInferenceRequestParams setResponseStreaming(Boolean responseStreaming) {
            this.responseStreaming = responseStreaming;
            return this;
        }
        public Boolean getResponseStreaming() {
            return this.responseStreaming;
        }

    }

}

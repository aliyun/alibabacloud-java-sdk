// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bmed20261218.models;

import com.aliyun.tea.*;

public class MedicalModelInferenceRequest extends TeaModel {
    /**
     * <p>条件必填。凭据已绑定固定应用时可省略，填写时须与绑定值一致。未绑定时必填。若凭据限制了可用应用，请填写已获授权的应用标识，否则可自行命名。使用非空字符串，最长 256 个 UTF-16 代码单元，首尾不能有空白字符，不能含控制字符。</p>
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
     * <p>必填。GATEWAY 表示服务管理历史，CLIENT 表示您自行提供历史。同一会话保持一致。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>GATEWAY</p>
     */
    @NameInMap("historyOwner")
    public String historyOwner;

    /**
     * <p>必填。与请求头 X-Request-Id 使用同一个值。限 1–128 位英文字母、数字、点、下划线和连字符，不含冒号。不能以 gw-ingress- 开头。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>med-model-text-001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>必填。首次调用自行生成，同一会话续聊时复用。限 1–128 位英文字母、数字、点、下划线和连字符，不含冒号。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>med-model-text-001-session</p>
     */
    @NameInMap("sessionId")
    public String sessionId;

    /**
     * <p>可选对象，省略用户身份保持匿名；显式提供时按凭据规则校验。</p>
     */
    @NameInMap("userInfo")
    public MedicalModelInferenceRequestUserInfo userInfo;

    /**
     * <p>必填。按对话顺序提供非空消息数组，每项包含 role 和 content，最后一条为本轮 user 消息。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("messages")
    public java.util.List<MedicalModelInferenceRequestMessages> messages;

    /**
     * <p>必填。Plus 填 med_qwen4-vl-125，Flash 填 qwen3-vl-32-fec7xzpvec。每次请求选择一个已开通的模型。取值区分大小写，首尾不能有空白字符。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>med_qwen4-vl-125</p>
     */
    @NameInMap("modelName")
    public String modelName;

    /**
     * <p>可选。开通语音输出后，传布尔值 true 朗读回答。传 false 或省略时不请求音频。</p>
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

    public static MedicalModelInferenceRequest build(java.util.Map<String, ?> map) throws Exception {
        MedicalModelInferenceRequest self = new MedicalModelInferenceRequest();
        return TeaModel.build(map, self);
    }

    public MedicalModelInferenceRequest setAppId(String appId) {
        this.appId = appId;
        return this;
    }
    public String getAppId() {
        return this.appId;
    }

    public MedicalModelInferenceRequest setAppScene(String appScene) {
        this.appScene = appScene;
        return this;
    }
    public String getAppScene() {
        return this.appScene;
    }

    public MedicalModelInferenceRequest setHistoryOwner(String historyOwner) {
        this.historyOwner = historyOwner;
        return this;
    }
    public String getHistoryOwner() {
        return this.historyOwner;
    }

    public MedicalModelInferenceRequest setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public MedicalModelInferenceRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public MedicalModelInferenceRequest setUserInfo(MedicalModelInferenceRequestUserInfo userInfo) {
        this.userInfo = userInfo;
        return this;
    }
    public MedicalModelInferenceRequestUserInfo getUserInfo() {
        return this.userInfo;
    }

    public MedicalModelInferenceRequest setMessages(java.util.List<MedicalModelInferenceRequestMessages> messages) {
        this.messages = messages;
        return this;
    }
    public java.util.List<MedicalModelInferenceRequestMessages> getMessages() {
        return this.messages;
    }

    public MedicalModelInferenceRequest setModelName(String modelName) {
        this.modelName = modelName;
        return this;
    }
    public String getModelName() {
        return this.modelName;
    }

    public MedicalModelInferenceRequest setOutputAudio(Boolean outputAudio) {
        this.outputAudio = outputAudio;
        return this;
    }
    public Boolean getOutputAudio() {
        return this.outputAudio;
    }

    public MedicalModelInferenceRequest setResponseStreaming(Boolean responseStreaming) {
        this.responseStreaming = responseStreaming;
        return this;
    }
    public Boolean getResponseStreaming() {
        return this.responseStreaming;
    }

    public static class MedicalModelInferenceRequestUserInfo extends TeaModel {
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

        public static MedicalModelInferenceRequestUserInfo build(java.util.Map<String, ?> map) throws Exception {
            MedicalModelInferenceRequestUserInfo self = new MedicalModelInferenceRequestUserInfo();
            return TeaModel.build(map, self);
        }

        public MedicalModelInferenceRequestUserInfo setDeviceId(String deviceId) {
            this.deviceId = deviceId;
            return this;
        }
        public String getDeviceId() {
            return this.deviceId;
        }

        public MedicalModelInferenceRequestUserInfo setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

        public MedicalModelInferenceRequestUserInfo setUserIp(String userIp) {
            this.userIp = userIp;
            return this;
        }
        public String getUserIp() {
            return this.userIp;
        }

        public MedicalModelInferenceRequestUserInfo setUserName(String userName) {
            this.userName = userName;
            return this;
        }
        public String getUserName() {
            return this.userName;
        }

    }

    public static class MedicalModelInferenceRequestMessages extends TeaModel {
        /**
         * <p>必填。首次调试可传非空文本，其他内容类型须符合所选服务的授权和格式要求。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>体检报告中的血红蛋白这一项是什么意思？</p>
         */
        @NameInMap("content")
        public Object content;

        /**
         * <p>必填。本轮消息填 user，历史消息按对话顺序填写 user 或 assistant。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>user</p>
         */
        @NameInMap("role")
        public String role;

        public static MedicalModelInferenceRequestMessages build(java.util.Map<String, ?> map) throws Exception {
            MedicalModelInferenceRequestMessages self = new MedicalModelInferenceRequestMessages();
            return TeaModel.build(map, self);
        }

        public MedicalModelInferenceRequestMessages setContent(Object content) {
            this.content = content;
            return this;
        }
        public Object getContent() {
            return this.content;
        }

        public MedicalModelInferenceRequestMessages setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

    }

}

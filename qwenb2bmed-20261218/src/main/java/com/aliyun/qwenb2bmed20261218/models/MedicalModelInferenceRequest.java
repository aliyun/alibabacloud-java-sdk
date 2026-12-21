// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.qwenb2bmed20261218.models;

import com.aliyun.tea.*;

public class MedicalModelInferenceRequest extends TeaModel {
    /**
     * <p>Required. Specify requestId, sessionId, and historyOwner. If the credential is not bound to a fixed application, you must also specify appId.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("communication")
    public MedicalModelInferenceRequestCommunication communication;

    /**
     * <p>Required. Specify an object that contains messages.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("data")
    public MedicalModelInferenceRequestData data;

    /**
     * <p>Required. Specify modelName. We recommend that you explicitly specify the Boolean value for responseStreaming.</p>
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
         * <p>SampleUser</p>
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
         * <p>Conditionally required. If the credential is bound to a fixed application, you can omit this parameter. If you specify this parameter, the value must be the same as the bound value. This parameter is required if the credential is not bound to an application. If the credential restricts available applications, specify an authorized application ID. Otherwise, you can specify a custom name. The value must be a non-empty string up to 256 UTF-16 code units in length. It cannot contain leading or trailing whitespace characters or control characters.</p>
         * 
         * <strong>example:</strong>
         * <p>my-app</p>
         */
        @NameInMap("appId")
        public String appId;

        /**
         * <p>Optional string. If omitted, no default value is added and the parameter is passed as is. This parameter is not used for authentication.</p>
         * 
         * <strong>example:</strong>
         * <p>medical-qa</p>
         */
        @NameInMap("appScene")
        public String appScene;

        /**
         * <p>Required. GATEWAY indicates that the service manages the history. CLIENT indicates that you provide the history. To ensure session persistence, keep the value consistent within the same session.</p>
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
         * <p>med-model-text-001</p>
         */
        @NameInMap("requestId")
        public String requestId;

        /**
         * <p>Required. Generate the value for the first call and reuse it for subsequent calls in the same session. The value must be 1 to 128 characters in length and can contain only letters, digits, periods, underscores, and hyphens. Colons are not allowed.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>med-model-text-001-session</p>
         */
        @NameInMap("sessionId")
        public String sessionId;

        /**
         * <p>Optional object. If omitted, the user identity remains anonymous. If explicitly provided, the value is verified based on the credential rules.</p>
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
         * <p>Required. For initial debugging, you can pass non-empty text. Other content types must meet the authorization and format requirements of the selected service.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>What does the hemoglobin item in the physical examination report mean?</p>
         */
        @NameInMap("content")
        public Object content;

        /**
         * <p>Required. Set this parameter to user for the current message. For historical messages, set this parameter to user or assistant in conversation order.</p>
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
         * <p>Required. Provide a non-empty array of messages in conversation order. Each item must contain role and content. The last message must be the user message for the current turn.</p>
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
         * <p>Required. Set this parameter to med_qwen4-vl-125 for Plus or qwen3-vl-32-fec7xzpvec for Flash. Select one activated model for each request. The value is case-sensitive and cannot contain leading or trailing whitespace characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>med_qwen4-vl-125</p>
         */
        @NameInMap("modelName")
        public String modelName;

        /**
         * <p>Optional. After you enable voice output, set this parameter to the Boolean value true to read the response aloud. If you set this parameter to false or omit it, audio is not requested.</p>
         */
        @NameInMap("outputAudio")
        public Boolean outputAudio;

        /**
         * <p>We recommend that you explicitly specify a JSON Boolean value. A value of false returns a complete JSON object, and a value of true returns an SSE stream. If omitted, the service returns an SSE stream if the received Accept header contains text/event-stream or X-DashScope-SSE is set to enable. Otherwise, the service returns a complete JSON object.</p>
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

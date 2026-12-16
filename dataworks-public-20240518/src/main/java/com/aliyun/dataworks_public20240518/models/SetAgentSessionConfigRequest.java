// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class SetAgentSessionConfigRequest extends TeaModel {
    /**
     * <p>The ID of the caller request.</p>
     * 
     * <strong>example:</strong>
     * <p>session-config-set-001</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The JSON-RPC version.</p>
     * 
     * <strong>example:</strong>
     * <p>2.0</p>
     */
    @NameInMap("Jsonrpc")
    public String jsonrpc;

    /**
     * <p>The session configuration update request.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Params")
    public SetAgentSessionConfigRequestParams params;

    public static SetAgentSessionConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        SetAgentSessionConfigRequest self = new SetAgentSessionConfigRequest();
        return TeaModel.build(map, self);
    }

    public SetAgentSessionConfigRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public SetAgentSessionConfigRequest setJsonrpc(String jsonrpc) {
        this.jsonrpc = jsonrpc;
        return this;
    }
    public String getJsonrpc() {
        return this.jsonrpc;
    }

    public SetAgentSessionConfigRequest setParams(SetAgentSessionConfigRequestParams params) {
        this.params = params;
        return this;
    }
    public SetAgentSessionConfigRequestParams getParams() {
        return this.params;
    }

    public static class SetAgentSessionConfigRequestParams extends TeaModel {
        /**
         * <p>Optional. The target execution mode. Valid values: plan, default, auto-edit, auto, and yolo. The actual valid values depend on the modes allowed for the current session.</p>
         * 
         * <strong>example:</strong>
         * <p>plan</p>
         */
        @NameInMap("Mode")
        public String mode;

        /**
         * <p>The ID of the target model. Specify a model ID supported by the current session.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3.8-max</p>
         */
        @NameInMap("ModelId")
        public String modelId;

        /**
         * <p>Optional. The target reasoning effort. You can call ListAgentModels to query the reasoning effort levels supported by the target model. If you set this parameter to default, the default value of the model is used.</p>
         * 
         * <strong>example:</strong>
         * <p>medium</p>
         */
        @NameInMap("ReasoningEffort")
        public String reasoningEffort;

        /**
         * <p>The session ID returned by CreateAgentSession.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>4a2b5e2f-1385-4b0b-84bc-79c8f20c9ba3</p>
         */
        @NameInMap("SessionId")
        public String sessionId;

        public static SetAgentSessionConfigRequestParams build(java.util.Map<String, ?> map) throws Exception {
            SetAgentSessionConfigRequestParams self = new SetAgentSessionConfigRequestParams();
            return TeaModel.build(map, self);
        }

        public SetAgentSessionConfigRequestParams setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public SetAgentSessionConfigRequestParams setModelId(String modelId) {
            this.modelId = modelId;
            return this;
        }
        public String getModelId() {
            return this.modelId;
        }

        public SetAgentSessionConfigRequestParams setReasoningEffort(String reasoningEffort) {
            this.reasoningEffort = reasoningEffort;
            return this;
        }
        public String getReasoningEffort() {
            return this.reasoningEffort;
        }

        public SetAgentSessionConfigRequestParams setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

    }

}

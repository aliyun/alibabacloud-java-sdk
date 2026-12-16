// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class SetAgentSessionConfigResponseBody extends TeaModel {
    /**
     * <p>The JSON-RPC response.</p>
     */
    @NameInMap("JsonRpcResponse")
    public SetAgentSessionConfigResponseBodyJsonRpcResponse jsonRpcResponse;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>01A0B6E0-E005-1465-B5DE-5CD17677426F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SetAgentSessionConfigResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SetAgentSessionConfigResponseBody self = new SetAgentSessionConfigResponseBody();
        return TeaModel.build(map, self);
    }

    public SetAgentSessionConfigResponseBody setJsonRpcResponse(SetAgentSessionConfigResponseBodyJsonRpcResponse jsonRpcResponse) {
        this.jsonRpcResponse = jsonRpcResponse;
        return this;
    }
    public SetAgentSessionConfigResponseBodyJsonRpcResponse getJsonRpcResponse() {
        return this.jsonRpcResponse;
    }

    public SetAgentSessionConfigResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptionsOptions extends TeaModel {
        /**
         * <p>The display name. This field is used only for display purposes. If no name is provided at runtime, the candidate value is used.</p>
         * 
         * <strong>example:</strong>
         * <p>Plan</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The candidate value. Pass this value to the corresponding Mode or ReasoningEffort field during configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>plan</p>
         */
        @NameInMap("Value")
        public String value;

        public static SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptionsOptions build(java.util.Map<String, ?> map) throws Exception {
            SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptionsOptions self = new SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptionsOptions();
            return TeaModel.build(map, self);
        }

        public SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptionsOptions setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptionsOptions setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions extends TeaModel {
        /**
         * <p>The UI category. mode indicates the execution mode, and thought_level indicates the reasoning effort. This field is used only for display grouping.</p>
         * 
         * <strong>example:</strong>
         * <p>mode</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>The current selected value. This value is consistent with the corresponding effective field in the same response.</p>
         * 
         * <strong>example:</strong>
         * <p>plan</p>
         */
        @NameInMap("CurrentValue")
        public String currentValue;

        /**
         * <p>The configuration ID. mode corresponds to Mode, and reasoningEffort corresponds to ReasoningEffort. Unrecognized IDs are ignored.</p>
         * 
         * <strong>example:</strong>
         * <p>mode</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The candidate options for the current session. The options are returned in the runtime order and are still verified by the server during actual configuration.</p>
         */
        @NameInMap("Options")
        public java.util.List<SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptionsOptions> options;

        /**
         * <p>The configuration type. A value of select indicates single selection from candidate values.</p>
         * 
         * <strong>example:</strong>
         * <p>select</p>
         */
        @NameInMap("Type")
        public String type;

        public static SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions build(java.util.Map<String, ?> map) throws Exception {
            SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions self = new SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions();
            return TeaModel.build(map, self);
        }

        public SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions setCurrentValue(String currentValue) {
            this.currentValue = currentValue;
            return this;
        }
        public String getCurrentValue() {
            return this.currentValue;
        }

        public SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions setOptions(java.util.List<SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptionsOptions> options) {
            this.options = options;
            return this;
        }
        public java.util.List<SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptionsOptions> getOptions() {
            return this.options;
        }

        public SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class SetAgentSessionConfigResponseBodyJsonRpcResponseResult extends TeaModel {
        /**
         * <p>The modes and reasoning effort levels reported by the current runtime and supported by the operation. These options vary with the model. If no complete candidates are available, the corresponding items are omitted. If all items are missing, this field is omitted. Refresh the options based on the latest response each time. To query model candidates, call ListAgentModels.</p>
         */
        @NameInMap("ConfigOptions")
        public java.util.List<SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions> configOptions;

        /**
         * <p>The current execution mode. This field is omitted if the value is not provided at runtime.</p>
         * 
         * <strong>example:</strong>
         * <p>plan</p>
         */
        @NameInMap("Mode")
        public String mode;

        /**
         * <p>The ID of the effective model. This value corresponds to the ModelId returned by ListAgentModels. When specifying a model in InitialConfigOptions, set the Model field to this value.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3.8-max</p>
         */
        @NameInMap("ModelId")
        public String modelId;

        /**
         * <p>The effective reasoning effort. This field is omitted if the value is not provided at runtime. After a model switch, the actual value returned in this response prevails.</p>
         * 
         * <strong>example:</strong>
         * <p>medium</p>
         */
        @NameInMap("ReasoningEffort")
        public String reasoningEffort;

        public static SetAgentSessionConfigResponseBodyJsonRpcResponseResult build(java.util.Map<String, ?> map) throws Exception {
            SetAgentSessionConfigResponseBodyJsonRpcResponseResult self = new SetAgentSessionConfigResponseBodyJsonRpcResponseResult();
            return TeaModel.build(map, self);
        }

        public SetAgentSessionConfigResponseBodyJsonRpcResponseResult setConfigOptions(java.util.List<SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions> configOptions) {
            this.configOptions = configOptions;
            return this;
        }
        public java.util.List<SetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions> getConfigOptions() {
            return this.configOptions;
        }

        public SetAgentSessionConfigResponseBodyJsonRpcResponseResult setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public SetAgentSessionConfigResponseBodyJsonRpcResponseResult setModelId(String modelId) {
            this.modelId = modelId;
            return this;
        }
        public String getModelId() {
            return this.modelId;
        }

        public SetAgentSessionConfigResponseBodyJsonRpcResponseResult setReasoningEffort(String reasoningEffort) {
            this.reasoningEffort = reasoningEffort;
            return this;
        }
        public String getReasoningEffort() {
            return this.reasoningEffort;
        }

    }

    public static class SetAgentSessionConfigResponseBodyJsonRpcResponse extends TeaModel {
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
         * <p>The current session configuration.</p>
         */
        @NameInMap("Result")
        public SetAgentSessionConfigResponseBodyJsonRpcResponseResult result;

        /**
         * <p>The UNIX timestamp. Unit: milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1789549200000</p>
         */
        @NameInMap("Timestamp")
        public Long timestamp;

        public static SetAgentSessionConfigResponseBodyJsonRpcResponse build(java.util.Map<String, ?> map) throws Exception {
            SetAgentSessionConfigResponseBodyJsonRpcResponse self = new SetAgentSessionConfigResponseBodyJsonRpcResponse();
            return TeaModel.build(map, self);
        }

        public SetAgentSessionConfigResponseBodyJsonRpcResponse setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public SetAgentSessionConfigResponseBodyJsonRpcResponse setJsonrpc(String jsonrpc) {
            this.jsonrpc = jsonrpc;
            return this;
        }
        public String getJsonrpc() {
            return this.jsonrpc;
        }

        public SetAgentSessionConfigResponseBodyJsonRpcResponse setResult(SetAgentSessionConfigResponseBodyJsonRpcResponseResult result) {
            this.result = result;
            return this;
        }
        public SetAgentSessionConfigResponseBodyJsonRpcResponseResult getResult() {
            return this.result;
        }

        public SetAgentSessionConfigResponseBodyJsonRpcResponse setTimestamp(Long timestamp) {
            this.timestamp = timestamp;
            return this;
        }
        public Long getTimestamp() {
            return this.timestamp;
        }

    }

}

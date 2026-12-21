// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetAgentSessionConfigResponseBody extends TeaModel {
    /**
     * <p>The JSON-RPC response.</p>
     */
    @NameInMap("JsonRpcResponse")
    public GetAgentSessionConfigResponseBodyJsonRpcResponse jsonRpcResponse;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>01A0B6E0-E005-1465-B5DE-5CD17677426F</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetAgentSessionConfigResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAgentSessionConfigResponseBody self = new GetAgentSessionConfigResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAgentSessionConfigResponseBody setJsonRpcResponse(GetAgentSessionConfigResponseBodyJsonRpcResponse jsonRpcResponse) {
        this.jsonRpcResponse = jsonRpcResponse;
        return this;
    }
    public GetAgentSessionConfigResponseBodyJsonRpcResponse getJsonRpcResponse() {
        return this.jsonRpcResponse;
    }

    public GetAgentSessionConfigResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptionsOptions extends TeaModel {
        /**
         * <p>Used only for display. The candidate value is used if the runtime does not provide a name.</p>
         * 
         * <strong>example:</strong>
         * <p>Plan</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>Pass this value to the corresponding Mode or ReasoningEffort field during configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>plan</p>
         */
        @NameInMap("Value")
        public String value;

        public static GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptionsOptions build(java.util.Map<String, ?> map) throws Exception {
            GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptionsOptions self = new GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptionsOptions();
            return TeaModel.build(map, self);
        }

        public GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptionsOptions setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptionsOptions setValue(String value) {
            this.value = value;
            return this;
        }
        public String getValue() {
            return this.value;
        }

    }

    public static class GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions extends TeaModel {
        /**
         * <p>The value <code>mode</code> indicates execution mode, and <code>thought_level</code> indicates reasoning effort. This field is used only to group options for display.</p>
         * 
         * <strong>example:</strong>
         * <p>mode</p>
         */
        @NameInMap("Category")
        public String category;

        /**
         * <p>Matches the corresponding active setting in the same response.</p>
         * 
         * <strong>example:</strong>
         * <p>plan</p>
         */
        @NameInMap("CurrentValue")
        public String currentValue;

        /**
         * <p>mode corresponds to Mode, and reasoningEffort corresponds to ReasoningEffort. Unrecognized IDs are ignored.</p>
         * 
         * <strong>example:</strong>
         * <p>mode</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>Options are returned in runtime order. The server validates the value when you apply a setting.</p>
         */
        @NameInMap("Options")
        public java.util.List<GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptionsOptions> options;

        /**
         * <p>select indicates a single selection from candidate values.</p>
         * 
         * <strong>example:</strong>
         * <p>select</p>
         */
        @NameInMap("Type")
        public String type;

        public static GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions build(java.util.Map<String, ?> map) throws Exception {
            GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions self = new GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions();
            return TeaModel.build(map, self);
        }

        public GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions setCategory(String category) {
            this.category = category;
            return this;
        }
        public String getCategory() {
            return this.category;
        }

        public GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions setCurrentValue(String currentValue) {
            this.currentValue = currentValue;
            return this;
        }
        public String getCurrentValue() {
            return this.currentValue;
        }

        public GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions setOptions(java.util.List<GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptionsOptions> options) {
            this.options = options;
            return this;
        }
        public java.util.List<GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptionsOptions> getOptions() {
            return this.options;
        }

        public GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetAgentSessionConfigResponseBodyJsonRpcResponseResult extends TeaModel {
        /**
         * <p>The execution modes and reasoning effort levels reported by the current runtime and supported by the API. These options vary by model. If no complete options are available for a category, the corresponding item is omitted. If all items are absent, this field is omitted. Use the latest response to refresh these options each time. To list available models, call <code>ListAgentModels</code>.</p>
         */
        @NameInMap("ConfigOptions")
        public java.util.List<GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions> configOptions;

        /**
         * <p>Omitted if the runtime does not provide this value.</p>
         * 
         * <strong>example:</strong>
         * <p>plan</p>
         */
        @NameInMap("Mode")
        public String mode;

        /**
         * <p>Corresponds to the ModelId returned by ListAgentModels. When specifying a model in InitialConfigOptions, set the Model field to this value.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen3.8-max</p>
         */
        @NameInMap("ModelId")
        public String modelId;

        /**
         * <p>Omitted if the runtime does not provide this value.</p>
         * 
         * <strong>example:</strong>
         * <p>medium</p>
         */
        @NameInMap("ReasoningEffort")
        public String reasoningEffort;

        public static GetAgentSessionConfigResponseBodyJsonRpcResponseResult build(java.util.Map<String, ?> map) throws Exception {
            GetAgentSessionConfigResponseBodyJsonRpcResponseResult self = new GetAgentSessionConfigResponseBodyJsonRpcResponseResult();
            return TeaModel.build(map, self);
        }

        public GetAgentSessionConfigResponseBodyJsonRpcResponseResult setConfigOptions(java.util.List<GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions> configOptions) {
            this.configOptions = configOptions;
            return this;
        }
        public java.util.List<GetAgentSessionConfigResponseBodyJsonRpcResponseResultConfigOptions> getConfigOptions() {
            return this.configOptions;
        }

        public GetAgentSessionConfigResponseBodyJsonRpcResponseResult setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public GetAgentSessionConfigResponseBodyJsonRpcResponseResult setModelId(String modelId) {
            this.modelId = modelId;
            return this;
        }
        public String getModelId() {
            return this.modelId;
        }

        public GetAgentSessionConfigResponseBodyJsonRpcResponseResult setReasoningEffort(String reasoningEffort) {
            this.reasoningEffort = reasoningEffort;
            return this;
        }
        public String getReasoningEffort() {
            return this.reasoningEffort;
        }

    }

    public static class GetAgentSessionConfigResponseBodyJsonRpcResponse extends TeaModel {
        /**
         * <p>The ID of the caller request.</p>
         * 
         * <strong>example:</strong>
         * <p>session-config-001</p>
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
        public GetAgentSessionConfigResponseBodyJsonRpcResponseResult result;

        /**
         * <p>The Unix timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1789549200000</p>
         */
        @NameInMap("Timestamp")
        public Long timestamp;

        public static GetAgentSessionConfigResponseBodyJsonRpcResponse build(java.util.Map<String, ?> map) throws Exception {
            GetAgentSessionConfigResponseBodyJsonRpcResponse self = new GetAgentSessionConfigResponseBodyJsonRpcResponse();
            return TeaModel.build(map, self);
        }

        public GetAgentSessionConfigResponseBodyJsonRpcResponse setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetAgentSessionConfigResponseBodyJsonRpcResponse setJsonrpc(String jsonrpc) {
            this.jsonrpc = jsonrpc;
            return this;
        }
        public String getJsonrpc() {
            return this.jsonrpc;
        }

        public GetAgentSessionConfigResponseBodyJsonRpcResponse setResult(GetAgentSessionConfigResponseBodyJsonRpcResponseResult result) {
            this.result = result;
            return this;
        }
        public GetAgentSessionConfigResponseBodyJsonRpcResponseResult getResult() {
            return this.result;
        }

        public GetAgentSessionConfigResponseBodyJsonRpcResponse setTimestamp(Long timestamp) {
            this.timestamp = timestamp;
            return this;
        }
        public Long getTimestamp() {
            return this.timestamp;
        }

    }

}

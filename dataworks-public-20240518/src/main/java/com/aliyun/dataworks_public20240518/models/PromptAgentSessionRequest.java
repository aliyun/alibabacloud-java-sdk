// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class PromptAgentSessionRequest extends TeaModel {
    /**
     * <p>The ID passed by the requester. This value is echoed back as is.</p>
     * 
     * <strong>example:</strong>
     * <p>1021418411</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The JSON-RPC version. Fixed to 2.0.</p>
     * 
     * <strong>example:</strong>
     * <p>2.0</p>
     */
    @NameInMap("Jsonrpc")
    public String jsonrpc;

    /**
     * <p>The business parameters.</p>
     */
    @NameInMap("Params")
    public PromptAgentSessionRequestParams params;

    public static PromptAgentSessionRequest build(java.util.Map<String, ?> map) throws Exception {
        PromptAgentSessionRequest self = new PromptAgentSessionRequest();
        return TeaModel.build(map, self);
    }

    public PromptAgentSessionRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public PromptAgentSessionRequest setJsonrpc(String jsonrpc) {
        this.jsonrpc = jsonrpc;
        return this;
    }
    public String getJsonrpc() {
        return this.jsonrpc;
    }

    public PromptAgentSessionRequest setParams(PromptAgentSessionRequestParams params) {
        this.params = params;
        return this;
    }
    public PromptAgentSessionRequestParams getParams() {
        return this.params;
    }

    public static class PromptAgentSessionRequestParamsMetaInitialConfigOptions extends TeaModel {
        /**
         * <p>Supports plan, default, auto-edit, auto, and yolo. The permission mode is not changed due to model downgrade.</p>
         * 
         * <strong>example:</strong>
         * <p>plan</p>
         */
        @NameInMap("Mode")
        public String mode;

        /**
         * <p>Specifies the model identifier to use for the current turn. If the model is offline, the runtime attempts to use the currently available default model.</p>
         * 
         * <strong>example:</strong>
         * <p>qwen4-max</p>
         */
        @NameInMap("Model")
        public String model;

        /**
         * <p>Supports none, default, low, medium, high, xhigh, and max. If the selected model does not support the specified reasoning effort, the default value of the model is used.</p>
         * 
         * <strong>example:</strong>
         * <p>high</p>
         */
        @NameInMap("ReasoningEffort")
        public String reasoningEffort;

        public static PromptAgentSessionRequestParamsMetaInitialConfigOptions build(java.util.Map<String, ?> map) throws Exception {
            PromptAgentSessionRequestParamsMetaInitialConfigOptions self = new PromptAgentSessionRequestParamsMetaInitialConfigOptions();
            return TeaModel.build(map, self);
        }

        public PromptAgentSessionRequestParamsMetaInitialConfigOptions setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public PromptAgentSessionRequestParamsMetaInitialConfigOptions setModel(String model) {
            this.model = model;
            return this;
        }
        public String getModel() {
            return this.model;
        }

        public PromptAgentSessionRequestParamsMetaInitialConfigOptions setReasoningEffort(String reasoningEffort) {
            this.reasoningEffort = reasoningEffort;
            return this;
        }
        public String getReasoningEffort() {
            return this.reasoningEffort;
        }

    }

    public static class PromptAgentSessionRequestParamsMeta extends TeaModel {
        /**
         * <p>The map type. In custom agent scenarios, some placeholder parameters can be replaced by using this value.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *    &quot;key1&quot;: &quot;value1&quot;,
         *    &quot;key2&quot;: &quot;value2&quot;
         * }</p>
         */
        @NameInMap("Context")
        public Object context;

        /**
         * <p>Applies only to Data Agent runtimes that support turn-level configuration. A value of true requests up to three suggestions, false disables suggestions for the current turn, and omitting or passing null inherits the runtime settings. This value applies only to the current turn and is not saved as a session configuration. Subscribe to followup_suggestion through GetAgentSessionEvents, and display the suggestions for the current turn after receiving the successful final state of the Prompt. The absence of suggestions does not affect the completion of the response.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("EnableFollowupSuggestions")
        public Boolean enableFollowupSuggestions;

        /**
         * <p>Model, Mode, and ReasoningEffort can be specified independently to overwrite the session and agent default configurations by field. These values participate only in the configuration parse for the current turn and are not saved as default values for the session or agent.</p>
         */
        @NameInMap("InitialConfigOptions")
        public PromptAgentSessionRequestParamsMetaInitialConfigOptions initialConfigOptions;

        public static PromptAgentSessionRequestParamsMeta build(java.util.Map<String, ?> map) throws Exception {
            PromptAgentSessionRequestParamsMeta self = new PromptAgentSessionRequestParamsMeta();
            return TeaModel.build(map, self);
        }

        public PromptAgentSessionRequestParamsMeta setContext(Object context) {
            this.context = context;
            return this;
        }
        public Object getContext() {
            return this.context;
        }

        public PromptAgentSessionRequestParamsMeta setEnableFollowupSuggestions(Boolean enableFollowupSuggestions) {
            this.enableFollowupSuggestions = enableFollowupSuggestions;
            return this;
        }
        public Boolean getEnableFollowupSuggestions() {
            return this.enableFollowupSuggestions;
        }

        public PromptAgentSessionRequestParamsMeta setInitialConfigOptions(PromptAgentSessionRequestParamsMetaInitialConfigOptions initialConfigOptions) {
            this.initialConfigOptions = initialConfigOptions;
            return this;
        }
        public PromptAgentSessionRequestParamsMetaInitialConfigOptions getInitialConfigOptions() {
            return this.initialConfigOptions;
        }

    }

    public static class PromptAgentSessionRequestParamsPromptMeta extends TeaModel {
        /**
         * <p>Specifies whether to hide the prompt from the user. For example, if a user asks a question in the chat dialog box, such as &quot;Sales in the last 7 days&quot;, and the calling system retrieves some business domain knowledge through RAG before calling the API operation, this knowledge needs to be added to the agent context but not displayed to the user. In this case, you can set this value to true.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("Hide")
        public Boolean hide;

        public static PromptAgentSessionRequestParamsPromptMeta build(java.util.Map<String, ?> map) throws Exception {
            PromptAgentSessionRequestParamsPromptMeta self = new PromptAgentSessionRequestParamsPromptMeta();
            return TeaModel.build(map, self);
        }

        public PromptAgentSessionRequestParamsPromptMeta setHide(Boolean hide) {
            this.hide = hide;
            return this;
        }
        public Boolean getHide() {
            return this.hide;
        }

    }

    public static class PromptAgentSessionRequestParamsPrompt extends TeaModel {
        /**
         * <p>The file description.</p>
         * 
         * <strong>example:</strong>
         * <p>Takes effect when Type is set to resource_link. Example value: Sales order details.csv</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The prompt metadata extended by DataWorks.</p>
         */
        @NameInMap("Meta")
        public PromptAgentSessionRequestParamsPromptMeta meta;

        /**
         * <p>The MIME type of the file.</p>
         * 
         * <strong>example:</strong>
         * <p>Takes effect when Type is set to resource_link. Example value: text/csv</p>
         */
        @NameInMap("MimeType")
        public String mimeType;

        /**
         * <p>The file name.</p>
         * 
         * <strong>example:</strong>
         * <p>Takes effect when Type is set to resource_link. Example value: xxx.csv</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The size of the file, in bytes.</p>
         * <p>Takes effect only when Type is set to <code>resource_link</code>.</p>
         * 
         * <strong>example:</strong>
         * <p>1231231</p>
         */
        @NameInMap("Size")
        public Long size;

        /**
         * <p><strong>The text content.</strong></p>
         * 
         * <strong>example:</strong>
         * <p>Takes effect when Type is set to text. Example value: Sales in the last 7 days</p>
         */
        @NameInMap("Text")
        public String text;

        /**
         * <p>The file title.</p>
         * 
         * <strong>example:</strong>
         * <p>Takes effect when Type is set to resource_link. Example value: Sales order details.csv</p>
         */
        @NameInMap("Title")
        public String title;

        /**
         * <p><strong>The content block type.</strong></p>
         * 
         * <strong>example:</strong>
         * <p>Currently supported values: text and resource_link</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The URI of the file.</p>
         * 
         * <strong>example:</strong>
         * <p>Takes effect when Type is set to resource_link. Example value: oss://${bucket}/${ossKey}</p>
         */
        @NameInMap("Uri")
        public String uri;

        public static PromptAgentSessionRequestParamsPrompt build(java.util.Map<String, ?> map) throws Exception {
            PromptAgentSessionRequestParamsPrompt self = new PromptAgentSessionRequestParamsPrompt();
            return TeaModel.build(map, self);
        }

        public PromptAgentSessionRequestParamsPrompt setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public PromptAgentSessionRequestParamsPrompt setMeta(PromptAgentSessionRequestParamsPromptMeta meta) {
            this.meta = meta;
            return this;
        }
        public PromptAgentSessionRequestParamsPromptMeta getMeta() {
            return this.meta;
        }

        public PromptAgentSessionRequestParamsPrompt setMimeType(String mimeType) {
            this.mimeType = mimeType;
            return this;
        }
        public String getMimeType() {
            return this.mimeType;
        }

        public PromptAgentSessionRequestParamsPrompt setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public PromptAgentSessionRequestParamsPrompt setSize(Long size) {
            this.size = size;
            return this;
        }
        public Long getSize() {
            return this.size;
        }

        public PromptAgentSessionRequestParamsPrompt setText(String text) {
            this.text = text;
            return this;
        }
        public String getText() {
            return this.text;
        }

        public PromptAgentSessionRequestParamsPrompt setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public PromptAgentSessionRequestParamsPrompt setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public PromptAgentSessionRequestParamsPrompt setUri(String uri) {
            this.uri = uri;
            return this;
        }
        public String getUri() {
            return this.uri;
        }

    }

    public static class PromptAgentSessionRequestParams extends TeaModel {
        /**
         * <p>The extended metadata.</p>
         * <blockquote>
         * <p>Notice: If the name of the agent bound to the specified session is dataworks_ai_assistant_agent (AI Assistant Service), you must provide the instance ID of the AI Assistant Service in the Context.agent.instanceId field of the extended metadata.</notice></p>
         * </blockquote>
         */
        @NameInMap("Meta")
        public PromptAgentSessionRequestParamsMeta meta;

        /**
         * <p>The array of user message content blocks. For more information, see <a href="https://agentclientprotocol.com/protocol/content">https://agentclientprotocol.com/protocol/content</a>.</p>
         */
        @NameInMap("Prompt")
        public java.util.List<PromptAgentSessionRequestParamsPrompt> prompt;

        /**
         * <p>The ID of the target session. If the session does not exist, an SSE error frame is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>sess_0f12abc34</p>
         */
        @NameInMap("SessionId")
        public String sessionId;

        public static PromptAgentSessionRequestParams build(java.util.Map<String, ?> map) throws Exception {
            PromptAgentSessionRequestParams self = new PromptAgentSessionRequestParams();
            return TeaModel.build(map, self);
        }

        public PromptAgentSessionRequestParams setMeta(PromptAgentSessionRequestParamsMeta meta) {
            this.meta = meta;
            return this;
        }
        public PromptAgentSessionRequestParamsMeta getMeta() {
            return this.meta;
        }

        public PromptAgentSessionRequestParams setPrompt(java.util.List<PromptAgentSessionRequestParamsPrompt> prompt) {
            this.prompt = prompt;
            return this;
        }
        public java.util.List<PromptAgentSessionRequestParamsPrompt> getPrompt() {
            return this.prompt;
        }

        public PromptAgentSessionRequestParams setSessionId(String sessionId) {
            this.sessionId = sessionId;
            return this;
        }
        public String getSessionId() {
            return this.sessionId;
        }

    }

}

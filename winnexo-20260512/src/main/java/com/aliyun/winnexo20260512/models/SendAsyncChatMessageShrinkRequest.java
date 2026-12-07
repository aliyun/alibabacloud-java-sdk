// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class SendAsyncChatMessageShrinkRequest extends TeaModel {
    /**
     * <p>The platform application token issued by the console. If this parameter is provided, the operation is executed as the user specified by opsUserId or opsUserCode.</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>The preference for the auto tier. Valid values: none (default), performance (prioritizes effectiveness), and credit (prioritizes cost). If this parameter is not specified or is set to null, the session setting is inherited. An empty value resets the preference to none.</p>
     * 
     * <strong>example:</strong>
     * <p>credit</p>
     */
    @NameInMap("autoPreference")
    public String autoPreference;

    /**
     * <p>The body of the user message.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Sample content</p>
     */
    @NameInMap("content")
    public String content;

    /**
     * <p>The message type. Valid values: Text and Markdown.</p>
     * 
     * <strong>example:</strong>
     * <p>Text</p>
     */
    @NameInMap("contentType")
    public String contentType;

    /**
     * <p>The references and annotations for the current turn.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("contextItems")
    public String contextItemsShrink;

    /**
     * <p>The list of digital employee names. For compatibility with the legacy format, a single string can also be passed.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;pcitc-magent&quot;]</p>
     */
    @NameInMap("digitalEmployeeName")
    public String digitalEmployeeNameShrink;

    /**
     * <p><strong>[Deprecated]</strong> Use workMode=direct instead. If this parameter is set to true, winnexo_chat is retained and the request is processed in direct mode at the request level.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("directChat")
    public Boolean directChat;

    /**
     * <p>The maximum number of historical turns referenced in the current turn for the direct mode. The value must be an integer ranging from 0 to 100. Default value: 0. Invalid values fall back to the original single-turn path. This parameter is ignored in non-direct modes.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("directMaxHistoryRounds")
    public Object directMaxHistoryRounds;

    /**
     * <p>Specifies whether to enable web search. Default value: false. In task execution scenarios where taskExecution is provided, the task configuration takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("enableWebSearch")
    public Boolean enableWebSearch;

    /**
     * <p>The list of file references. Each item is an object, and the fileId parameter is required. The file ID is returned by the uploadChatFile operation.</p>
     */
    @NameInMap("files")
    public String filesShrink;

    /**
     * <p>The language for the current turn. Valid values: zh-CN and en-US. This parameter is used for API error messages and passed through to CodeAgent. If this parameter is omitted, the current language behavior is retained and the user settings are not modified.</p>
     * 
     * <strong>example:</strong>
     * <p>en-US</p>
     */
    @NameInMap("locale")
    public String locale;

    /**
     * <p>The Model Context Protocol (MCP) credential parameters used for the current chat turn. The keys are case-sensitive placeholder names, and the values are strings. After the asynchronous receipt is returned, the backend continues to use the values of the current turn. You must pass these parameters again for the next turn in the same session.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Finance-Auth&quot;:&quot;mcp-demo-value-20261207&quot;}</p>
     */
    @NameInMap("mcpCredentialParameters")
    public String mcpCredentialParametersShrink;

    /**
     * <p>The model tier. Valid values: quick, standard, flagship, auto, or other currently available model names. The value is case-insensitive. If this parameter is not provided, the session setting is inherited. For a new session, the default value is standard.</p>
     * 
     * <strong>example:</strong>
     * <p>quick</p>
     */
    @NameInMap("model")
    public String model;

    /**
     * <p>The proxy user identifier, which corresponds to the identifier configured in the application credentials, such as winnexo_uid, source_uid, or a user attribute code. You must provide either opsUserId or opsUserCode. If both are provided, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The proxy user identifier, which corresponds to the identifier configured in the application credentials, such as winnexo_uid, source_uid, or a user attribute code. You must provide either opsUserId or opsUserCode. If both are provided, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>Specifies whether to reuse the most recent session under the digital employee when sessionId is not provided, which is typically used in CLI scenarios. Default value: false. If this parameter is set to false, a new session is created.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("reuseLastSession")
    public Boolean reuseLastSession;

    /**
     * <p>The structured segments in the message, such as session or object mentions.</p>
     * 
     * <strong>example:</strong>
     * <p>[]</p>
     */
    @NameInMap("segments")
    public String segmentsShrink;

    /**
     * <p>The session ID. If this parameter is not provided, a new session is created.</p>
     * 
     * <strong>example:</strong>
     * <p>exampleSessionId</p>
     */
    @NameInMap("sessionId")
    public String sessionId;

    /**
     * <p>Specifies whether to use streaming generation. This API always generates backend content in streaming mode and writes it to the message stream. The value of this parameter does not change the response structure.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("stream")
    public Boolean stream;

    /**
     * <p>The task execution metadata returned by the executeScheduledTask operation. If this parameter is provided, the request is processed through the task execution pipeline.</p>
     */
    @NameInMap("taskExecution")
    public String taskExecutionShrink;

    /**
     * <p>The tenant ID. This is a common parameter. If this parameter is not specified, the default tenant of the caller is used.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    /**
     * <p>Specifies whether to explicitly override the thinking mode for the current turn. If this parameter is not provided for the auto tier, the decision model determines the behavior. If this parameter is not provided for a fixed tier, the personal settings are used. The final behavior is subject to the model capabilities and tenant switches.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("thinkingEnabled")
    public Boolean thinkingEnabled;

    /**
     * <p>The thinking intensity explicitly overridden for the current turn. If this parameter is not provided for the auto tier, the decision model determines the behavior. If this parameter is not provided for a fixed tier, the personal settings are used. The final behavior is subject to the model capabilities and tenant switches.</p>
     * 
     * <strong>example:</strong>
     * <p>high</p>
     */
    @NameInMap("thinkingLevel")
    public String thinkingLevel;

    /**
     * <p>The session work mode. Valid values: ask (quick Q&amp;A), work (deep work, default), and direct (direct connection mode, which does not start the sandbox, uses independent direct history controlled by directMaxHistoryRounds, and is equivalent to directChat=true). The ask and work modes are session-level. By default, continued chats inherit the session mode. To switch modes, create a new session or fork the current one. In multi-digital-employee or task execution scenarios, if ask is provided, it takes effect as work. If directChat is set to true, this parameter is ignored.</p>
     * 
     * <strong>example:</strong>
     * <p>work</p>
     */
    @NameInMap("workMode")
    public String workMode;

    public static SendAsyncChatMessageShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        SendAsyncChatMessageShrinkRequest self = new SendAsyncChatMessageShrinkRequest();
        return TeaModel.build(map, self);
    }

    public SendAsyncChatMessageShrinkRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public SendAsyncChatMessageShrinkRequest setAutoPreference(String autoPreference) {
        this.autoPreference = autoPreference;
        return this;
    }
    public String getAutoPreference() {
        return this.autoPreference;
    }

    public SendAsyncChatMessageShrinkRequest setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public SendAsyncChatMessageShrinkRequest setContentType(String contentType) {
        this.contentType = contentType;
        return this;
    }
    public String getContentType() {
        return this.contentType;
    }

    public SendAsyncChatMessageShrinkRequest setContextItemsShrink(String contextItemsShrink) {
        this.contextItemsShrink = contextItemsShrink;
        return this;
    }
    public String getContextItemsShrink() {
        return this.contextItemsShrink;
    }

    public SendAsyncChatMessageShrinkRequest setDigitalEmployeeNameShrink(String digitalEmployeeNameShrink) {
        this.digitalEmployeeNameShrink = digitalEmployeeNameShrink;
        return this;
    }
    public String getDigitalEmployeeNameShrink() {
        return this.digitalEmployeeNameShrink;
    }

    public SendAsyncChatMessageShrinkRequest setDirectChat(Boolean directChat) {
        this.directChat = directChat;
        return this;
    }
    public Boolean getDirectChat() {
        return this.directChat;
    }

    public SendAsyncChatMessageShrinkRequest setDirectMaxHistoryRounds(Object directMaxHistoryRounds) {
        this.directMaxHistoryRounds = directMaxHistoryRounds;
        return this;
    }
    public Object getDirectMaxHistoryRounds() {
        return this.directMaxHistoryRounds;
    }

    public SendAsyncChatMessageShrinkRequest setEnableWebSearch(Boolean enableWebSearch) {
        this.enableWebSearch = enableWebSearch;
        return this;
    }
    public Boolean getEnableWebSearch() {
        return this.enableWebSearch;
    }

    public SendAsyncChatMessageShrinkRequest setFilesShrink(String filesShrink) {
        this.filesShrink = filesShrink;
        return this;
    }
    public String getFilesShrink() {
        return this.filesShrink;
    }

    public SendAsyncChatMessageShrinkRequest setLocale(String locale) {
        this.locale = locale;
        return this;
    }
    public String getLocale() {
        return this.locale;
    }

    public SendAsyncChatMessageShrinkRequest setMcpCredentialParametersShrink(String mcpCredentialParametersShrink) {
        this.mcpCredentialParametersShrink = mcpCredentialParametersShrink;
        return this;
    }
    public String getMcpCredentialParametersShrink() {
        return this.mcpCredentialParametersShrink;
    }

    public SendAsyncChatMessageShrinkRequest setModel(String model) {
        this.model = model;
        return this;
    }
    public String getModel() {
        return this.model;
    }

    public SendAsyncChatMessageShrinkRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public SendAsyncChatMessageShrinkRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public SendAsyncChatMessageShrinkRequest setReuseLastSession(Boolean reuseLastSession) {
        this.reuseLastSession = reuseLastSession;
        return this;
    }
    public Boolean getReuseLastSession() {
        return this.reuseLastSession;
    }

    public SendAsyncChatMessageShrinkRequest setSegmentsShrink(String segmentsShrink) {
        this.segmentsShrink = segmentsShrink;
        return this;
    }
    public String getSegmentsShrink() {
        return this.segmentsShrink;
    }

    public SendAsyncChatMessageShrinkRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public SendAsyncChatMessageShrinkRequest setStream(Boolean stream) {
        this.stream = stream;
        return this;
    }
    public Boolean getStream() {
        return this.stream;
    }

    public SendAsyncChatMessageShrinkRequest setTaskExecutionShrink(String taskExecutionShrink) {
        this.taskExecutionShrink = taskExecutionShrink;
        return this;
    }
    public String getTaskExecutionShrink() {
        return this.taskExecutionShrink;
    }

    public SendAsyncChatMessageShrinkRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

    public SendAsyncChatMessageShrinkRequest setThinkingEnabled(Boolean thinkingEnabled) {
        this.thinkingEnabled = thinkingEnabled;
        return this;
    }
    public Boolean getThinkingEnabled() {
        return this.thinkingEnabled;
    }

    public SendAsyncChatMessageShrinkRequest setThinkingLevel(String thinkingLevel) {
        this.thinkingLevel = thinkingLevel;
        return this;
    }
    public String getThinkingLevel() {
        return this.thinkingLevel;
    }

    public SendAsyncChatMessageShrinkRequest setWorkMode(String workMode) {
        this.workMode = workMode;
        return this;
    }
    public String getWorkMode() {
        return this.workMode;
    }

}

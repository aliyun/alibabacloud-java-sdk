// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ChatSseRequest extends TeaModel {
    /**
     * <p>The type of the agent. Valid values: MaxAgent (default, MaxCompute intelligent assistant) and DataAgent (data analytics agent).</p>
     * 
     * <strong>example:</strong>
     * <p>DataAgent</p>
     */
    @NameInMap("agentType")
    public String agentType;

    /**
     * <p>The analysis mode of DataAgent. Valid values: standard (standard mode, where the agent directly reasons and calls tools to complete the analysis) and deep (deep analysis mode, which delegates execution to the deep analysis engine). If you leave this parameter empty, the default mode is used.</p>
     * 
     * <strong>example:</strong>
     * <p>standard</p>
     */
    @NameInMap("analysisMode")
    public String analysisMode;

    /**
     * <p>The ID of an existing analysis run. The value is a 32-character lowercase hexadecimal string. This parameter is used only to re-initiate an interpretation for a completed analysis run. This parameter cannot be used together with prompt, commandId, reportOnCompletion, or the deep mode. Otherwise, a 400 error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>9f8e7d6c5b4a39281706f5e4d3c2b1a0</p>
     */
    @NameInMap("analysisRunId")
    public String analysisRunId;

    /**
     * <p>The unique identifier for a multi-turn conversation. Conversations with the same chatId share the same context. The value must start with a lowercase letter or a digit, and can contain lowercase letters, digits, underscores (_), and hyphens (-). The length is 1 to 64 characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1ee04bea-0488-46b6-b85b-827e3cd37e55</p>
     */
    @NameInMap("chatId")
    public String chatId;

    /**
     * <p>The ID of the preset command. This parameter is used to directly trigger a published command or Solutions workflow. You can call the GetAgentCommands operation to query active commands. When commandId is specified, the analysis pattern and node input are determined by the command definition.</p>
     * 
     * <strong>example:</strong>
     * <p>task.analyze</p>
     */
    @NameInMap("commandId")
    public String commandId;

    /**
     * <p>The JSON string passed when starting a new standard DataAgent conversation in a dashboard. The value can be up to 32,768 characters in length. It includes the dashboard ID <code>dashboardId</code>, current version <code>version</code>, operation intent <code>intent</code> (<code>read</code> for interpretation, <code>modify</code> for modification), and optional <code>clientFilters</code> (up to 40 items). You must also provide <code>prompt</code>, set <code>agentType</code> to <code>DataAgent</code>, and omit the command, run ID, and automatic report options.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;dashboardId&quot;:&quot;01J8ZYK0Q4M5N6P7R8S9T0V1W2&quot;,&quot;version&quot;:1,&quot;intent&quot;:&quot;read&quot;}</p>
     */
    @NameInMap("dashboardContext")
    public String dashboardContext;

    /**
     * <p>The name of the MaxCompute project. This parameter is used to specify the project context for the current conversation.</p>
     * 
     * <strong>example:</strong>
     * <p>odps_project</p>
     */
    @NameInMap("projectName")
    public String projectName;

    /**
     * <p>The identifier of the project schema model. The server does not use this parameter in the current version. Specifying this parameter does not affect the call result.</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("projectSchemaModel")
    public String projectSchemaModel;

    /**
     * <p>The user&quot;s question. This parameter can be left empty when used with commandId, as the task input is provided by the preset command.</p>
     * 
     * <strong>example:</strong>
     * <p>What projects do I have</p>
     */
    @NameInMap("prompt")
    public String prompt;

    /**
     * <p>Specifies whether to automatically generate an interpretation report after the command execute is completed. If you set this parameter to true, commandId must point to a Solutions workflow. Otherwise, a 400 error is returned. Default value: false.</p>
     */
    @NameInMap("reportOnCompletion")
    public Boolean reportOnCompletion;

    /**
     * <p>The name of the MaxCompute schema. This parameter is used to specify the schema context for the current conversation in the three-level model (project.schema.table).</p>
     * 
     * <strong>example:</strong>
     * <p>default</p>
     */
    @NameInMap("schemaName")
    public String schemaName;

    /**
     * <p>The ID of the semantic pack. This parameter is used to specify the semantic pack context for DataAgent analysis. This parameter is optional. If you leave this parameter empty, no semantic pack is specified.</p>
     * 
     * <strong>example:</strong>
     * <p>pack-sales</p>
     */
    @NameInMap("semanticPackId")
    public String semanticPackId;

    /**
     * <p>The identifier of the call source. This parameter is passed to the agent context along with the request to mark the channel from which the current conversation is initiated.</p>
     * 
     * <strong>example:</strong>
     * <p>openapi</p>
     */
    @NameInMap("source")
    public String source;

    /**
     * <p>The workflow operation request. The value is a JSON string. This parameter is used to submit structured confirmation information for trial runs or full executions. The gateway verifies the confirmation ID, plan version, and source run record. This parameter is not required for regular conversations.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;action&quot;:&quot;sample&quot;,&quot;confirmation&quot;:{&quot;id&quot;:&quot;550e8400-e29b-41d4-a716-446655440000&quot;,&quot;planVersion&quot;:&quot;<saved plan version>&quot;}}</p>
     */
    @NameInMap("workflowRequest")
    public String workflowRequest;

    public static ChatSseRequest build(java.util.Map<String, ?> map) throws Exception {
        ChatSseRequest self = new ChatSseRequest();
        return TeaModel.build(map, self);
    }

    public ChatSseRequest setAgentType(String agentType) {
        this.agentType = agentType;
        return this;
    }
    public String getAgentType() {
        return this.agentType;
    }

    public ChatSseRequest setAnalysisMode(String analysisMode) {
        this.analysisMode = analysisMode;
        return this;
    }
    public String getAnalysisMode() {
        return this.analysisMode;
    }

    public ChatSseRequest setAnalysisRunId(String analysisRunId) {
        this.analysisRunId = analysisRunId;
        return this;
    }
    public String getAnalysisRunId() {
        return this.analysisRunId;
    }

    public ChatSseRequest setChatId(String chatId) {
        this.chatId = chatId;
        return this;
    }
    public String getChatId() {
        return this.chatId;
    }

    public ChatSseRequest setCommandId(String commandId) {
        this.commandId = commandId;
        return this;
    }
    public String getCommandId() {
        return this.commandId;
    }

    public ChatSseRequest setDashboardContext(String dashboardContext) {
        this.dashboardContext = dashboardContext;
        return this;
    }
    public String getDashboardContext() {
        return this.dashboardContext;
    }

    public ChatSseRequest setProjectName(String projectName) {
        this.projectName = projectName;
        return this;
    }
    public String getProjectName() {
        return this.projectName;
    }

    public ChatSseRequest setProjectSchemaModel(String projectSchemaModel) {
        this.projectSchemaModel = projectSchemaModel;
        return this;
    }
    public String getProjectSchemaModel() {
        return this.projectSchemaModel;
    }

    public ChatSseRequest setPrompt(String prompt) {
        this.prompt = prompt;
        return this;
    }
    public String getPrompt() {
        return this.prompt;
    }

    public ChatSseRequest setReportOnCompletion(Boolean reportOnCompletion) {
        this.reportOnCompletion = reportOnCompletion;
        return this;
    }
    public Boolean getReportOnCompletion() {
        return this.reportOnCompletion;
    }

    public ChatSseRequest setSchemaName(String schemaName) {
        this.schemaName = schemaName;
        return this;
    }
    public String getSchemaName() {
        return this.schemaName;
    }

    public ChatSseRequest setSemanticPackId(String semanticPackId) {
        this.semanticPackId = semanticPackId;
        return this;
    }
    public String getSemanticPackId() {
        return this.semanticPackId;
    }

    public ChatSseRequest setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public ChatSseRequest setWorkflowRequest(String workflowRequest) {
        this.workflowRequest = workflowRequest;
        return this;
    }
    public String getWorkflowRequest() {
        return this.workflowRequest;
    }

}

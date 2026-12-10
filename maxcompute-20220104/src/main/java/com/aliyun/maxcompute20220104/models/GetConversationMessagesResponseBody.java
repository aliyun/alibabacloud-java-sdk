// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetConversationMessagesResponseBody extends TeaModel {
    /**
     * <p>The conversation message history and pagination information.</p>
     */
    @NameInMap("data")
    public GetConversationMessagesResponseBodyData data;

    /**
     * <p>The error code. This field is not returned if the call is successful. If the call fails, a specific error code is returned to help identify the cause of the error.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidParameter</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message. This field is not returned if the call is successful. If the call fails, a human-readable error description is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified parameter is invalid.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The business status code. This field is not returned if the call is successful. If the call fails, the corresponding HTTP error code is returned, such as 400, 403, 404, or 500.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The request ID, which uniquely identifies the request and can be used for troubleshooting and log correlation.</p>
     * 
     * <strong>example:</strong>
     * <p>A3F5B7C9-1D2E-4F6A-8B9C-0D1E2F3A4B5C</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetConversationMessagesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetConversationMessagesResponseBody self = new GetConversationMessagesResponseBody();
        return TeaModel.build(map, self);
    }

    public GetConversationMessagesResponseBody setData(GetConversationMessagesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetConversationMessagesResponseBodyData getData() {
        return this.data;
    }

    public GetConversationMessagesResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetConversationMessagesResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public GetConversationMessagesResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetConversationMessagesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class GetConversationMessagesResponseBodyDataExecutionError extends TeaModel {
        /**
         * <p>The public error code of the system task execution, which can be used to distinguish timeouts from other execution failures.</p>
         * 
         * <strong>example:</strong>
         * <p>AGENT_EXECUTION_FAILED</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The cause of the failure that can be displayed to the user.</p>
         * 
         * <strong>example:</strong>
         * <p>This analysis could not be completed. Please try again later.</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>The original request ID of the system task execution, which can be used to locate the failure.</p>
         * 
         * <strong>example:</strong>
         * <p>ma-exec-01jf8t2k6z1r3h5n7q9xb2cd4e</p>
         */
        @NameInMap("requestId")
        public String requestId;

        /**
         * <p>Specifies whether the failed system task can be retried.</p>
         */
        @NameInMap("retryable")
        public Boolean retryable;

        public static GetConversationMessagesResponseBodyDataExecutionError build(java.util.Map<String, ?> map) throws Exception {
            GetConversationMessagesResponseBodyDataExecutionError self = new GetConversationMessagesResponseBodyDataExecutionError();
            return TeaModel.build(map, self);
        }

        public GetConversationMessagesResponseBodyDataExecutionError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetConversationMessagesResponseBodyDataExecutionError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public GetConversationMessagesResponseBodyDataExecutionError setRequestId(String requestId) {
            this.requestId = requestId;
            return this;
        }
        public String getRequestId() {
            return this.requestId;
        }

        public GetConversationMessagesResponseBodyDataExecutionError setRetryable(Boolean retryable) {
            this.retryable = retryable;
            return this;
        }
        public Boolean getRetryable() {
            return this.retryable;
        }

    }

    public static class GetConversationMessagesResponseBodyDataMessagesBlocks extends TeaModel {
        /**
         * <p>The text content of the content block.</p>
         * 
         * <strong>example:</strong>
         * <p>Executing SQL query..</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <p>The structured data of the content block, which varies depending on the type. For example, a progress block contains tool references, inputs and outputs, and execution duration, while an action block contains the details of the pending confirmation operation.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;tool&quot;:{&quot;name&quot;:&quot;sql_execute&quot;,&quot;label&quot;:&quot;SQL Execute&quot;,&quot;callId&quot;:&quot;call_9f8e7d6c5b4a39281706f5e4d3c2b1a0&quot;},&quot;input&quot;:{&quot;sql&quot;:&quot;SELECT ds, SUM(amount) AS total FROM sales WHERE ds &gt;= &quot;20260801&quot; GROUP BY ds ORDER BY ds;&quot;},&quot;output&quot;:{&quot;kind&quot;:&quot;json&quot;,&quot;value&quot;:{&quot;rowCount&quot;:30},&quot;truncated&quot;:false},&quot;timing&quot;:{&quot;startedAt&quot;:1756284818000,&quot;finishedAt&quot;:1756284825000,&quot;durationMs&quot;:7000}}</p>
         */
        @NameInMap("data")
        public java.util.Map<String, ?> data;

        /**
         * <p>The content block ID.</p>
         * 
         * <strong>example:</strong>
         * <p>progress_0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The role of the message to which the content block belongs, such as assistant.</p>
         * 
         * <strong>example:</strong>
         * <p>assistant</p>
         */
        @NameInMap("role")
        public String role;

        /**
         * <p>The source information of the content block, which may include the SQL statement used to generate the block, associated tables, and project name.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;projectName&quot;:&quot;odps_project&quot;,&quot;sql&quot;:&quot;SELECT ds, SUM(amount) AS total FROM sales WHERE ds &gt;= &quot;20260801&quot; GROUP BY ds ORDER BY ds;&quot;,&quot;executionId&quot;:&quot;20260827085338123abcdefg&quot;,&quot;tables&quot;:[&quot;odps_project.sales&quot;],&quot;generatedAt&quot;:1756284818}</p>
         */
        @NameInMap("source")
        public java.util.Map<String, ?> source;

        /**
         * <p>The status of the content block. Valid values:</p>
         * <ul>
         * <li>ready: Ready.</li>
         * <li>running: Running.</li>
         * <li>completed: Completed.</li>
         * <li>error: Error.</li>
         * <li>cancelled: Cancelled.</li>
         * <li>required: Pending confirmation.</li>
         * <li>resolved: Resolved.</li>
         * <li>rejected: Rejected.</li>
         * <li>expired: Expired.</li>
         * <li>partial: Partially completed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>completed</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The title of the content block.</p>
         * 
         * <strong>example:</strong>
         * <p>Execute SQL query</p>
         */
        @NameInMap("title")
        public String title;

        /**
         * <p>The type of the content block. Valid values:</p>
         * <ul>
         * <li>table: Table.</li>
         * <li>progress: Execution progress.</li>
         * <li>reasoning: Reasoning process.</li>
         * <li>action: Pending confirmation operation.</li>
         * <li>agent_handoff: Agent handoff.</li>
         * <li>chart: Chart.</li>
         * <li>dashboard: Dashboard.</li>
         * <li>report: Report.</li>
         * <li>dataset: Dataset.</li>
         * <li>sql: SQL.</li>
         * <li>python: Python.</li>
         * <li>maxframe: MaxFrame.</li>
         * <li>udf: UDF.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>progress</p>
         */
        @NameInMap("type")
        public String type;

        public static GetConversationMessagesResponseBodyDataMessagesBlocks build(java.util.Map<String, ?> map) throws Exception {
            GetConversationMessagesResponseBodyDataMessagesBlocks self = new GetConversationMessagesResponseBodyDataMessagesBlocks();
            return TeaModel.build(map, self);
        }

        public GetConversationMessagesResponseBodyDataMessagesBlocks setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public GetConversationMessagesResponseBodyDataMessagesBlocks setData(java.util.Map<String, ?> data) {
            this.data = data;
            return this;
        }
        public java.util.Map<String, ?> getData() {
            return this.data;
        }

        public GetConversationMessagesResponseBodyDataMessagesBlocks setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetConversationMessagesResponseBodyDataMessagesBlocks setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

        public GetConversationMessagesResponseBodyDataMessagesBlocks setSource(java.util.Map<String, ?> source) {
            this.source = source;
            return this;
        }
        public java.util.Map<String, ?> getSource() {
            return this.source;
        }

        public GetConversationMessagesResponseBodyDataMessagesBlocks setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetConversationMessagesResponseBodyDataMessagesBlocks setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

        public GetConversationMessagesResponseBodyDataMessagesBlocks setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetConversationMessagesResponseBodyDataMessagesCommandSelection extends TeaModel {
        /**
         * <p>The analysis mode for this turn. Valid values:</p>
         * <ul>
         * <li>standard: Standard mode.</li>
         * <li>deep: Deep analysis mode.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        @NameInMap("analysisMode")
        public String analysisMode;

        /**
         * <p>The ID of the selected preset command. This field is not returned if no command is selected.</p>
         * 
         * <strong>example:</strong>
         * <p>task.analyze</p>
         */
        @NameInMap("commandId")
        public String commandId;

        /**
         * <p>The ID of the business domain associated with the command.</p>
         * 
         * <strong>example:</strong>
         * <p>domain-sales</p>
         */
        @NameInMap("domainId")
        public String domainId;

        /**
         * <p>The name of the skill associated with the command.</p>
         * 
         * <strong>example:</strong>
         * <p>sales-analysis</p>
         */
        @NameInMap("skillName")
        public String skillName;

        /**
         * <p>The command selection status. Valid values:</p>
         * <ul>
         * <li>accepted: Accepted.</li>
         * <li>activated: Activated.</li>
         * <li>rejected: Rejected.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>activated</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The ID of the turn to which the command selection belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>9f8e7d6c5b4a39281706f5e4d3c2b1a0</p>
         */
        @NameInMap("turnId")
        public String turnId;

        /**
         * <p>The workflow plan draft saved for the current conversation turn. The plan field contains the collected configurations, the missing field lists the parameters that still need to be supplemented, and the planVersion field identifies the saved plan version.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;workflowId&quot;:&quot;text-dedup&quot;,&quot;stage&quot;:&quot;plan&quot;,&quot;plan&quot;:{&quot;project&quot;:&quot;demo_project&quot;,&quot;schema&quot;:&quot;default&quot;,&quot;mode&quot;:&quot;training&quot;},&quot;missing&quot;:[&quot;table&quot;,&quot;id&quot;,&quot;text&quot;],&quot;planVersion&quot;:&quot;pv-example&quot;}</p>
         */
        @NameInMap("workflowDraft")
        public java.util.Map<String, ?> workflowDraft;

        /**
         * <p>The workflow execution information for the current conversation turn. The executionId field identifies this execution, the planVersion field associates the plan used, the action field indicates the executed operation, and the status field indicates whether the execution is accepted, started, or succeeded.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;executionId&quot;:&quot;run-0123456789abcdef0123456789abcdef&quot;,&quot;planVersion&quot;:&quot;pv-example&quot;,&quot;action&quot;:&quot;sample&quot;,&quot;status&quot;:&quot;started&quot;}</p>
         */
        @NameInMap("workflowExecution")
        public java.util.Map<String, ?> workflowExecution;

        /**
         * <p>The ID of the Solutions workflow associated with the command.</p>
         * 
         * <strong>example:</strong>
         * <p>wf-sales-review</p>
         */
        @NameInMap("workflowId")
        public String workflowId;

        public static GetConversationMessagesResponseBodyDataMessagesCommandSelection build(java.util.Map<String, ?> map) throws Exception {
            GetConversationMessagesResponseBodyDataMessagesCommandSelection self = new GetConversationMessagesResponseBodyDataMessagesCommandSelection();
            return TeaModel.build(map, self);
        }

        public GetConversationMessagesResponseBodyDataMessagesCommandSelection setAnalysisMode(String analysisMode) {
            this.analysisMode = analysisMode;
            return this;
        }
        public String getAnalysisMode() {
            return this.analysisMode;
        }

        public GetConversationMessagesResponseBodyDataMessagesCommandSelection setCommandId(String commandId) {
            this.commandId = commandId;
            return this;
        }
        public String getCommandId() {
            return this.commandId;
        }

        public GetConversationMessagesResponseBodyDataMessagesCommandSelection setDomainId(String domainId) {
            this.domainId = domainId;
            return this;
        }
        public String getDomainId() {
            return this.domainId;
        }

        public GetConversationMessagesResponseBodyDataMessagesCommandSelection setSkillName(String skillName) {
            this.skillName = skillName;
            return this;
        }
        public String getSkillName() {
            return this.skillName;
        }

        public GetConversationMessagesResponseBodyDataMessagesCommandSelection setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetConversationMessagesResponseBodyDataMessagesCommandSelection setTurnId(String turnId) {
            this.turnId = turnId;
            return this;
        }
        public String getTurnId() {
            return this.turnId;
        }

        public GetConversationMessagesResponseBodyDataMessagesCommandSelection setWorkflowDraft(java.util.Map<String, ?> workflowDraft) {
            this.workflowDraft = workflowDraft;
            return this;
        }
        public java.util.Map<String, ?> getWorkflowDraft() {
            return this.workflowDraft;
        }

        public GetConversationMessagesResponseBodyDataMessagesCommandSelection setWorkflowExecution(java.util.Map<String, ?> workflowExecution) {
            this.workflowExecution = workflowExecution;
            return this;
        }
        public java.util.Map<String, ?> getWorkflowExecution() {
            return this.workflowExecution;
        }

        public GetConversationMessagesResponseBodyDataMessagesCommandSelection setWorkflowId(String workflowId) {
            this.workflowId = workflowId;
            return this;
        }
        public String getWorkflowId() {
            return this.workflowId;
        }

    }

    public static class GetConversationMessagesResponseBodyDataMessages extends TeaModel {
        /**
         * <p>The presentation snapshot of the final reply, which includes segmented content and reference information used to render the final answer.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;version&quot;:1,&quot;answerId&quot;:&quot;answer:9f8e7d6c5b4a39281706f5e4d3c2b1a0&quot;,&quot;revision&quot;:1,&quot;status&quot;:&quot;completed&quot;,&quot;segments&quot;:[{&quot;id&quot;:&quot;answer:9f8e7d6c5b4a39281706f5e4d3c2b1a0:0&quot;,&quot;type&quot;:&quot;markdown&quot;,&quot;text&quot;:&quot;The analysis of sales trends over the past 30 days is as follows.\n\n&quot;},{&quot;id&quot;:&quot;answer:9f8e7d6c5b4a39281706f5e4d3c2b1a0:1&quot;,&quot;type&quot;:&quot;artifact_ref&quot;,&quot;state&quot;:&quot;resolved&quot;,&quot;title&quot;:&quot;Sales Trend Analysis Report for the Past 30 Days&quot;,&quot;artifactId&quot;:&quot;01J5ZKQ8M7N2P4R6T8V0W2X4Y6&quot;,&quot;blockId&quot;:&quot;report_0123456789abcdef0123456789abcdef&quot;,&quot;sha256&quot;:&quot;a1b2c3d4e5f60718293a4b5c6d7e8f90123456789abcdef0123456789abcdef0&quot;}]}</p>
         */
        @NameInMap("answerPresentation")
        public java.util.Map<String, ?> answerPresentation;

        /**
         * <p>The list of structured content blocks of the message, which carry the reasoning process, execution progress, pending confirmation operations, and analysis artifacts.</p>
         */
        @NameInMap("blocks")
        public java.util.List<GetConversationMessagesResponseBodyDataMessagesBlocks> blocks;

        /**
         * <p>The task command and display status selected by the server for this turn, which is used to restore the task entry point during history playback.</p>
         */
        @NameInMap("commandSelection")
        public GetConversationMessagesResponseBodyDataMessagesCommandSelection commandSelection;

        /**
         * <p>The text content of the message.</p>
         * 
         * <strong>example:</strong>
         * <p>The analysis of sales trends over the past 30 days is complete. See the chart below for the results</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <p>The time when the message was created. The time is displayed in UTC and follows the RFC 3339 format, such as 2026-08-27T08:53:38.000Z.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-08-27T08:53:38.000Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The message ID.</p>
         * 
         * <strong>example:</strong>
         * <p>msg_assistant_0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The name of the MaxCompute project associated with the message. This field is an empty string if no project is associated.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_project</p>
         */
        @NameInMap("projectName")
        public String projectName;

        /**
         * <p>The role of the message. Valid values:</p>
         * <ul>
         * <li>user: User message.</li>
         * <li>assistant: Agent reply.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>assistant</p>
         */
        @NameInMap("role")
        public String role;

        /**
         * <p>The status of the message. Valid values:</p>
         * <ul>
         * <li>running: Generating.</li>
         * <li>completed: Completed.</li>
         * <li>failed: Failed.</li>
         * <li>cancelled: Cancelled.</li>
         * <li>partial: Partially completed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>completed</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The list of message timeline entries, which record text snippets and content block references in chronological order to restore the complete display of the message.</p>
         */
        @NameInMap("timeline")
        public java.util.List<java.util.Map<String, ?>> timeline;

        /**
         * <p>The ID of the turn to which the message belongs. Messages generated by the same request share the same turn.</p>
         * 
         * <strong>example:</strong>
         * <p>9f8e7d6c5b4a39281706f5e4d3c2b1a0</p>
         */
        @NameInMap("turnId")
        public String turnId;

        /**
         * <p>The workflow stage results associated with the current message. The workflowId field identifies the workflow, and the stage field identifies the stage. The remaining fields are determined by the workflow and stage. For example, text deduplication returns the collected configurations and the parameters that still need to be supplemented during the planning stage.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;workflowId&quot;:&quot;text-dedup&quot;,&quot;stage&quot;:&quot;plan&quot;,&quot;plan&quot;:{&quot;project&quot;:&quot;demo_project&quot;,&quot;schema&quot;:&quot;default&quot;,&quot;mode&quot;:&quot;training&quot;},&quot;missing&quot;:[&quot;table&quot;,&quot;id&quot;,&quot;text&quot;]}</p>
         */
        @NameInMap("workflowResult")
        public java.util.Map<String, ?> workflowResult;

        /**
         * <p>The data format version of the workflow results, which is used to parse workflowResult. The current version is 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("workflowResultVersion")
        public Integer workflowResultVersion;

        public static GetConversationMessagesResponseBodyDataMessages build(java.util.Map<String, ?> map) throws Exception {
            GetConversationMessagesResponseBodyDataMessages self = new GetConversationMessagesResponseBodyDataMessages();
            return TeaModel.build(map, self);
        }

        public GetConversationMessagesResponseBodyDataMessages setAnswerPresentation(java.util.Map<String, ?> answerPresentation) {
            this.answerPresentation = answerPresentation;
            return this;
        }
        public java.util.Map<String, ?> getAnswerPresentation() {
            return this.answerPresentation;
        }

        public GetConversationMessagesResponseBodyDataMessages setBlocks(java.util.List<GetConversationMessagesResponseBodyDataMessagesBlocks> blocks) {
            this.blocks = blocks;
            return this;
        }
        public java.util.List<GetConversationMessagesResponseBodyDataMessagesBlocks> getBlocks() {
            return this.blocks;
        }

        public GetConversationMessagesResponseBodyDataMessages setCommandSelection(GetConversationMessagesResponseBodyDataMessagesCommandSelection commandSelection) {
            this.commandSelection = commandSelection;
            return this;
        }
        public GetConversationMessagesResponseBodyDataMessagesCommandSelection getCommandSelection() {
            return this.commandSelection;
        }

        public GetConversationMessagesResponseBodyDataMessages setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public GetConversationMessagesResponseBodyDataMessages setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetConversationMessagesResponseBodyDataMessages setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public GetConversationMessagesResponseBodyDataMessages setProjectName(String projectName) {
            this.projectName = projectName;
            return this;
        }
        public String getProjectName() {
            return this.projectName;
        }

        public GetConversationMessagesResponseBodyDataMessages setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

        public GetConversationMessagesResponseBodyDataMessages setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetConversationMessagesResponseBodyDataMessages setTimeline(java.util.List<java.util.Map<String, ?>> timeline) {
            this.timeline = timeline;
            return this;
        }
        public java.util.List<java.util.Map<String, ?>> getTimeline() {
            return this.timeline;
        }

        public GetConversationMessagesResponseBodyDataMessages setTurnId(String turnId) {
            this.turnId = turnId;
            return this;
        }
        public String getTurnId() {
            return this.turnId;
        }

        public GetConversationMessagesResponseBodyDataMessages setWorkflowResult(java.util.Map<String, ?> workflowResult) {
            this.workflowResult = workflowResult;
            return this;
        }
        public java.util.Map<String, ?> getWorkflowResult() {
            return this.workflowResult;
        }

        public GetConversationMessagesResponseBodyDataMessages setWorkflowResultVersion(Integer workflowResultVersion) {
            this.workflowResultVersion = workflowResultVersion;
            return this;
        }
        public Integer getWorkflowResultVersion() {
            return this.workflowResultVersion;
        }

    }

    public static class GetConversationMessagesResponseBodyDataRunRefresh extends TeaModel {
        /**
         * <p>The list of IDs of the runs that were successfully refreshed. A maximum of five IDs are returned.</p>
         */
        @NameInMap("refreshedRunIds")
        public java.util.List<String> refreshedRunIds;

        /**
         * <p>The refresh status. Valid values:</p>
         * <ul>
         * <li>refreshed: Refreshed.</li>
         * <li>partial: Partially refreshed.</li>
         * <li>unconfirmed: Unconfirmed.</li>
         * <li>not_needed: No refresh needed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>refreshed</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>The list of IDs of the runs whose latest status could not be confirmed. A maximum of five IDs are returned.</p>
         */
        @NameInMap("unconfirmedRunIds")
        public java.util.List<String> unconfirmedRunIds;

        public static GetConversationMessagesResponseBodyDataRunRefresh build(java.util.Map<String, ?> map) throws Exception {
            GetConversationMessagesResponseBodyDataRunRefresh self = new GetConversationMessagesResponseBodyDataRunRefresh();
            return TeaModel.build(map, self);
        }

        public GetConversationMessagesResponseBodyDataRunRefresh setRefreshedRunIds(java.util.List<String> refreshedRunIds) {
            this.refreshedRunIds = refreshedRunIds;
            return this;
        }
        public java.util.List<String> getRefreshedRunIds() {
            return this.refreshedRunIds;
        }

        public GetConversationMessagesResponseBodyDataRunRefresh setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public GetConversationMessagesResponseBodyDataRunRefresh setUnconfirmedRunIds(java.util.List<String> unconfirmedRunIds) {
            this.unconfirmedRunIds = unconfirmedRunIds;
            return this;
        }
        public java.util.List<String> getUnconfirmedRunIds() {
            return this.unconfirmedRunIds;
        }

    }

    public static class GetConversationMessagesResponseBodyData extends TeaModel {
        /**
         * <p>The public failure information of the execution when reading a shared system scheduled task conversation.</p>
         */
        @NameInMap("executionError")
        public GetConversationMessagesResponseBodyDataExecutionError executionError;

        /**
         * <p>The maximum number of entries to return for this request.</p>
         * 
         * <strong>example:</strong>
         * <p>50</p>
         */
        @NameInMap("maxResults")
        public Integer maxResults;

        /**
         * <p>The list of messages, sorted by creation time.</p>
         */
        @NameInMap("messages")
        public java.util.List<GetConversationMessagesResponseBodyDataMessages> messages;

        /**
         * <p>The pagination token for the next page. An empty string indicates that no more data is available.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJvZmZzZXQiOjUwfQ==</p>
         */
        @NameInMap("nextToken")
        public String nextToken;

        /**
         * <p>The refresh results of the analysis runs for this read operation. This field is returned only when the refreshRuns request parameter is set to true. It indicates the freshness of the refresh for this read operation and does not represent the execution results of the analysis jobs themselves.</p>
         */
        @NameInMap("runRefresh")
        public GetConversationMessagesResponseBodyDataRunRefresh runRefresh;

        /**
         * <p>The current status of the conversation. Valid values:</p>
         * <ul>
         * <li>idle: Idle.</li>
         * <li>running: Running.</li>
         * <li>waiting_approval: Waiting for confirmation.</li>
         * <li>completed: Completed.</li>
         * <li>failed: Failed.</li>
         * <li>cancelled: Cancelled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>idle</p>
         */
        @NameInMap("status")
        public String status;

        public static GetConversationMessagesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetConversationMessagesResponseBodyData self = new GetConversationMessagesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetConversationMessagesResponseBodyData setExecutionError(GetConversationMessagesResponseBodyDataExecutionError executionError) {
            this.executionError = executionError;
            return this;
        }
        public GetConversationMessagesResponseBodyDataExecutionError getExecutionError() {
            return this.executionError;
        }

        public GetConversationMessagesResponseBodyData setMaxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }
        public Integer getMaxResults() {
            return this.maxResults;
        }

        public GetConversationMessagesResponseBodyData setMessages(java.util.List<GetConversationMessagesResponseBodyDataMessages> messages) {
            this.messages = messages;
            return this;
        }
        public java.util.List<GetConversationMessagesResponseBodyDataMessages> getMessages() {
            return this.messages;
        }

        public GetConversationMessagesResponseBodyData setNextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }
        public String getNextToken() {
            return this.nextToken;
        }

        public GetConversationMessagesResponseBodyData setRunRefresh(GetConversationMessagesResponseBodyDataRunRefresh runRefresh) {
            this.runRefresh = runRefresh;
            return this;
        }
        public GetConversationMessagesResponseBodyDataRunRefresh getRunRefresh() {
            return this.runRefresh;
        }

        public GetConversationMessagesResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}

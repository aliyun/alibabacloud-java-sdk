// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms20250414.models;

import com.aliyun.tea.*;

public class ListCustomAgentResponseBody extends TeaModel {
    /**
     * <p>The returned struct.</p>
     */
    @NameInMap("Data")
    public ListCustomAgentResponseBodyData data;

    /**
     * <p>The error code.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("ErrorCode")
    public String errorCode;

    /**
     * <p>The error message returned when the call fails.</p>
     * 
     * <strong>example:</strong>
     * <p>Specified parameter Tid is not valid.</p>
     */
    @NameInMap("ErrorMessage")
    public String errorMessage;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>67E910F2-4B62-5B0C-ACA3-7547695C****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The request is successful.                                 </li>
     * <li><strong>false</strong>: The request fails.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static ListCustomAgentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListCustomAgentResponseBody self = new ListCustomAgentResponseBody();
        return TeaModel.build(map, self);
    }

    public ListCustomAgentResponseBody setData(ListCustomAgentResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ListCustomAgentResponseBodyData getData() {
        return this.data;
    }

    public ListCustomAgentResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ListCustomAgentResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public ListCustomAgentResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListCustomAgentResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ListCustomAgentResponseBodyDataContentCallbackConfig extends TeaModel {
        /**
         * <p>The parameters to invoke the callback tool calling.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ID&quot;:&quot;test&quot;}</p>
         */
        @NameInMap("CallbackArgs")
        public String callbackArgs;

        /**
         * <p>The prompt for generating parameters to invoke the callback tool calling.</p>
         * 
         * <strong>example:</strong>
         * <p>send report to <a href="mailto:123456@163.com">123456@163.com</a></p>
         */
        @NameInMap("CallbackPrompt")
        public String callbackPrompt;

        /**
         * <p>The timing to invoke the callback tool calling.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("CallbackTime")
        public Integer callbackTime;

        /**
         * <p>The callback tool identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>Mcp serverId (6te...g7a)</p>
         */
        @NameInMap("ToolId")
        public String toolId;

        /**
         * <p>The callback tool type.</p>
         * 
         * <strong>example:</strong>
         * <p>Mcp</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListCustomAgentResponseBodyDataContentCallbackConfig build(java.util.Map<String, ?> map) throws Exception {
            ListCustomAgentResponseBodyDataContentCallbackConfig self = new ListCustomAgentResponseBodyDataContentCallbackConfig();
            return TeaModel.build(map, self);
        }

        public ListCustomAgentResponseBodyDataContentCallbackConfig setCallbackArgs(String callbackArgs) {
            this.callbackArgs = callbackArgs;
            return this;
        }
        public String getCallbackArgs() {
            return this.callbackArgs;
        }

        public ListCustomAgentResponseBodyDataContentCallbackConfig setCallbackPrompt(String callbackPrompt) {
            this.callbackPrompt = callbackPrompt;
            return this;
        }
        public String getCallbackPrompt() {
            return this.callbackPrompt;
        }

        public ListCustomAgentResponseBodyDataContentCallbackConfig setCallbackTime(Integer callbackTime) {
            this.callbackTime = callbackTime;
            return this;
        }
        public Integer getCallbackTime() {
            return this.callbackTime;
        }

        public ListCustomAgentResponseBodyDataContentCallbackConfig setToolId(String toolId) {
            this.toolId = toolId;
            return this;
        }
        public String getToolId() {
            return this.toolId;
        }

        public ListCustomAgentResponseBodyDataContentCallbackConfig setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListCustomAgentResponseBodyDataContentExecutionConfig extends TeaModel {
        /**
         * <p>The tendency of the agent to ask follow-up questions to clarify requirements. <strong>This parameter takes effect only when SkipAskHuman is set to false and SkipPlan is set to false</strong>. Valid values: [0, 1].
         * The following are descriptions of some tendency values:</p>
         * <ul>
         * <li>0.0: Do not ask questions at all. The agent does not ask the user any questions, skips confirmation after generating the plan, and executes it directly.</li>
         * <li>0.1: Confirm the plan only. The agent confirms the generated plan only once and does not ask additional questions about requirements or details.</li>
         * <li>0.4: Ask questions when the task is blocked. The agent handles the task autonomously by default and asks questions only when the task cannot proceed or be completed.</li>
         * <li>0.7: Ask questions when key criteria are uncertain. The agent proactively asks questions when there are critical ambiguities in the objectives, scope, business criteria, or acceptance criteria.</li>
         * <li>1.0: Fully align throughout the process. The agent proactively clarifies requirements during planning and execution, and continuously confirms when encountering important ambiguities, assumptions, or solution branches.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1.0</p>
         */
        @NameInMap("ClarificationTendency")
        public Double clarificationTendency;

        /**
         * <p>Specifies whether to prohibit appending data sources during the session.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("ForbiddenAppendDataSource")
        public Boolean forbiddenAppendDataSource;

        /**
         * <p>Specifies whether to disable user inquiries during the process.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("SkipAskHuman")
        public Boolean skipAskHuman;

        /**
         * <p>Specifies whether to skip the plan confirmation step.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SkipPlan")
        public Boolean skipPlan;

        /**
         * <p>Specifies whether to skip all SQL confirmations.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("SkipSqlConfirm")
        public Boolean skipSqlConfirm;

        /**
         * <p>Specifies whether to skip the confirmation for generating the web report.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("SkipWebReportConfirm")
        public Boolean skipWebReportConfirm;

        public static ListCustomAgentResponseBodyDataContentExecutionConfig build(java.util.Map<String, ?> map) throws Exception {
            ListCustomAgentResponseBodyDataContentExecutionConfig self = new ListCustomAgentResponseBodyDataContentExecutionConfig();
            return TeaModel.build(map, self);
        }

        public ListCustomAgentResponseBodyDataContentExecutionConfig setClarificationTendency(Double clarificationTendency) {
            this.clarificationTendency = clarificationTendency;
            return this;
        }
        public Double getClarificationTendency() {
            return this.clarificationTendency;
        }

        public ListCustomAgentResponseBodyDataContentExecutionConfig setForbiddenAppendDataSource(Boolean forbiddenAppendDataSource) {
            this.forbiddenAppendDataSource = forbiddenAppendDataSource;
            return this;
        }
        public Boolean getForbiddenAppendDataSource() {
            return this.forbiddenAppendDataSource;
        }

        public ListCustomAgentResponseBodyDataContentExecutionConfig setSkipAskHuman(Boolean skipAskHuman) {
            this.skipAskHuman = skipAskHuman;
            return this;
        }
        public Boolean getSkipAskHuman() {
            return this.skipAskHuman;
        }

        public ListCustomAgentResponseBodyDataContentExecutionConfig setSkipPlan(Boolean skipPlan) {
            this.skipPlan = skipPlan;
            return this;
        }
        public Boolean getSkipPlan() {
            return this.skipPlan;
        }

        public ListCustomAgentResponseBodyDataContentExecutionConfig setSkipSqlConfirm(Boolean skipSqlConfirm) {
            this.skipSqlConfirm = skipSqlConfirm;
            return this;
        }
        public Boolean getSkipSqlConfirm() {
            return this.skipSqlConfirm;
        }

        public ListCustomAgentResponseBodyDataContentExecutionConfig setSkipWebReportConfirm(Boolean skipWebReportConfirm) {
            this.skipWebReportConfirm = skipWebReportConfirm;
            return this;
        }
        public Boolean getSkipWebReportConfirm() {
            return this.skipWebReportConfirm;
        }

    }

    public static class ListCustomAgentResponseBodyDataContentKnowledgeConfigList extends TeaModel {
        /**
         * <p>The access type. Valid values:</p>
         * <ul>
         * <li>mcp: Access through MCP.</li>
         * <li>dms_kb: Access through DMS knowledge base.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>mcp</p>
         */
        @NameInMap("AccessType")
        public String accessType;

        /**
         * <p>The knowledge base ID.</p>
         * 
         * <strong>example:</strong>
         * <p>kb-HZ-6anhdzx7hddf9*******obx</p>
         */
        @NameInMap("KbUuid")
        public String kbUuid;

        /**
         * <p>The ID of the MCP server.</p>
         * 
         * <strong>example:</strong>
         * <p>nhdpt9adf6ac**********ca</p>
         */
        @NameInMap("McpServerId")
        public String mcpServerId;

        public static ListCustomAgentResponseBodyDataContentKnowledgeConfigList build(java.util.Map<String, ?> map) throws Exception {
            ListCustomAgentResponseBodyDataContentKnowledgeConfigList self = new ListCustomAgentResponseBodyDataContentKnowledgeConfigList();
            return TeaModel.build(map, self);
        }

        public ListCustomAgentResponseBodyDataContentKnowledgeConfigList setAccessType(String accessType) {
            this.accessType = accessType;
            return this;
        }
        public String getAccessType() {
            return this.accessType;
        }

        public ListCustomAgentResponseBodyDataContentKnowledgeConfigList setKbUuid(String kbUuid) {
            this.kbUuid = kbUuid;
            return this;
        }
        public String getKbUuid() {
            return this.kbUuid;
        }

        public ListCustomAgentResponseBodyDataContentKnowledgeConfigList setMcpServerId(String mcpServerId) {
            this.mcpServerId = mcpServerId;
            return this;
        }
        public String getMcpServerId() {
            return this.mcpServerId;
        }

    }

    public static class ListCustomAgentResponseBodyDataContentKnowledgeSemanticConfigList extends TeaModel {
        /**
         * <p>The DMS database ID.</p>
         * 
         * <strong>example:</strong>
         * <p>69293629</p>
         */
        @NameInMap("DbId")
        public String dbId;

        /**
         * <p>The DMS instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>2979631</p>
         */
        @NameInMap("InstanceId")
        public String instanceId;

        /**
         * <p>The knowledge UUID.</p>
         * 
         * <strong>example:</strong>
         * <p>7ca8f50d78234******e87</p>
         */
        @NameInMap("KnowledgeUuid")
        public String knowledgeUuid;

        /**
         * <p>The knowledge semantic type. Valid values:</p>
         * <ul>
         * <li>sql_template: SQL template.</li>
         * <li>ossie_model: Ossie semantic view.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>sql_template</p>
         */
        @NameInMap("Type")
        public String type;

        public static ListCustomAgentResponseBodyDataContentKnowledgeSemanticConfigList build(java.util.Map<String, ?> map) throws Exception {
            ListCustomAgentResponseBodyDataContentKnowledgeSemanticConfigList self = new ListCustomAgentResponseBodyDataContentKnowledgeSemanticConfigList();
            return TeaModel.build(map, self);
        }

        public ListCustomAgentResponseBodyDataContentKnowledgeSemanticConfigList setDbId(String dbId) {
            this.dbId = dbId;
            return this;
        }
        public String getDbId() {
            return this.dbId;
        }

        public ListCustomAgentResponseBodyDataContentKnowledgeSemanticConfigList setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListCustomAgentResponseBodyDataContentKnowledgeSemanticConfigList setKnowledgeUuid(String knowledgeUuid) {
            this.knowledgeUuid = knowledgeUuid;
            return this;
        }
        public String getKnowledgeUuid() {
            return this.knowledgeUuid;
        }

        public ListCustomAgentResponseBodyDataContentKnowledgeSemanticConfigList setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListCustomAgentResponseBodyDataContentScheduleTaskConfig extends TeaModel {
        /**
         * <p>The cron expression for time-based scheduling.</p>
         * 
         * <strong>example:</strong>
         * <p>0 0 0 ? * 1-7</p>
         */
        @NameInMap("CronExpression")
        public String cronExpression;

        /**
         * <p>The question for the scheduled task.</p>
         * 
         * <strong>example:</strong>
         * <p>Analyze this data and provide a brief report</p>
         */
        @NameInMap("Query")
        public String query;

        /**
         * <p>The ID of the referenced historical session.</p>
         * 
         * <strong>example:</strong>
         * <p>4m24*****mg7j2v</p>
         */
        @NameInMap("RelatedSessionId")
        public String relatedSessionId;

        public static ListCustomAgentResponseBodyDataContentScheduleTaskConfig build(java.util.Map<String, ?> map) throws Exception {
            ListCustomAgentResponseBodyDataContentScheduleTaskConfig self = new ListCustomAgentResponseBodyDataContentScheduleTaskConfig();
            return TeaModel.build(map, self);
        }

        public ListCustomAgentResponseBodyDataContentScheduleTaskConfig setCronExpression(String cronExpression) {
            this.cronExpression = cronExpression;
            return this;
        }
        public String getCronExpression() {
            return this.cronExpression;
        }

        public ListCustomAgentResponseBodyDataContentScheduleTaskConfig setQuery(String query) {
            this.query = query;
            return this;
        }
        public String getQuery() {
            return this.query;
        }

        public ListCustomAgentResponseBodyDataContentScheduleTaskConfig setRelatedSessionId(String relatedSessionId) {
            this.relatedSessionId = relatedSessionId;
            return this;
        }
        public String getRelatedSessionId() {
            return this.relatedSessionId;
        }

    }

    public static class ListCustomAgentResponseBodyDataContent extends TeaModel {
        /**
         * <p>The type of the custom agent. Valid values:</p>
         * <ul>
         * <li>Default: System-built-in custom agent.</li>
         * <li>Common: Regular custom agent.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Common</p>
         */
        @NameInMap("AgentType")
        public String agentType;

        /**
         * <p>The Alibaba Cloud parent account ID.</p>
         * 
         * <strong>example:</strong>
         * <p>16738266********</p>
         */
        @NameInMap("AliyunParentId")
        public String aliyunParentId;

        /**
         * <p>The Alibaba Cloud account ID.</p>
         * 
         * <strong>example:</strong>
         * <p>20372822********</p>
         */
        @NameInMap("AliyunUid")
        public String aliyunUid;

        /**
         * <p>The callback configuration.</p>
         */
        @NameInMap("CallbackConfig")
        public ListCustomAgentResponseBodyDataContentCallbackConfig callbackConfig;

        /**
         * <p>The name of the creator.</p>
         * 
         * <strong>example:</strong>
         * <p>HaoY*****</p>
         */
        @NameInMap("CreatorUserName")
        public String creatorUserName;

        /**
         * <p>The ID of the custom agent.</p>
         * 
         * <strong>example:</strong>
         * <p>ca-4y3ca4khkcu**********ysf</p>
         */
        @NameInMap("CustomAgentId")
        public String customAgentId;

        /**
         * <p>The current DMS unit.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("DMSUnit")
        public String DMSUnit;

        /**
         * <p>The specified data scope in JSON string format.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;tableFlag&quot; : true,
         *   &quot;scope&quot; : &quot;personal&quot;,
         *   &quot;personal&quot; : {
         *     &quot;DataSourceType&quot; : &quot;remote_data_center&quot;,
         *     &quot;FileId&quot; : &quot;f-5qlrwaw10<strong><strong><strong><strong>s3gpw1z&quot;,
         *     &quot;Database&quot; : &quot;test</strong></strong></strong>.xlsx&quot;,
         *     &quot;Tables&quot; : [ &quot;Sheet1&quot; ],
         *     &quot;TableIds&quot; : [ &quot;</strong>****&quot; ],
         *     &quot;RegionId&quot; : &quot;cn-hangzhou&quot;
         *   }
         * }</p>
         */
        @NameInMap("DataJson")
        public String dataJson;

        /**
         * <p>Specifies whether the agent is displayed by default.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("DefaultAgent")
        public Integer defaultAgent;

        /**
         * <p>The description of the custom agent.</p>
         * 
         * <strong>example:</strong>
         * <p>Agent description</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The current DMS unit.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("DmsUnit")
        public String dmsUnit;

        /**
         * <p>The execution configuration.</p>
         */
        @NameInMap("ExecutionConfig")
        public ListCustomAgentResponseBodyDataContentExecutionConfig executionConfig;

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-12-11T14:04:32.000+00:00</p>
         */
        @NameInMap("GmtCreated")
        public String gmtCreated;

        /**
         * <p>The modification time.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-12-11T14:04:32.000+00:00</p>
         */
        @NameInMap("GmtModified")
        public String gmtModified;

        /**
         * <p>The instructions.</p>
         * 
         * <strong>example:</strong>
         * <p>Analysis framework:</p>
         * <ol>
         * <li>Monitor core metrics (GMV, order volume, UV, conversion rate) on a daily, weekly, and monthly basis, and analyze trend changes and year-over-year or month-over-month fluctuations.</li>
         * <li>Segment data by new and returning customers, channels, and regions to identify growth drivers and weaknesses.</li>
         * <li>Conduct funnel analysis based on the user behavior path (browse -&gt; add to cart -&gt; pay) to locate churn points</li>
         * </ol>
         */
        @NameInMap("Instruction")
        public String instruction;

        /**
         * <p>Specifies whether a scheduled task is configured.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("IsScheduleTask")
        public Boolean isScheduleTask;

        /**
         * <p>The knowledge.</p>
         * 
         * <strong>example:</strong>
         * <p>Core metric definitions:</p>
         * <ol>
         * <li>GMV (Gross Merchandise Volume) refers to the total order amount, including both paid and unpaid orders.</li>
         * <li>Order volume refers to the number of valid orders placed per day.</li>
         * <li>UV (Unique Visitors) refers to the number of deduplicated users who visit the website or app.</li>
         * <li>Conversion rate = Number of paid orders / UV, which reflects the traffic conversion efficiency</li>
         * </ol>
         */
        @NameInMap("Knowledge")
        public String knowledge;

        /**
         * <p>The external knowledge bases.</p>
         */
        @NameInMap("KnowledgeConfigList")
        public java.util.List<ListCustomAgentResponseBodyDataContentKnowledgeConfigList> knowledgeConfigList;

        /**
         * <p>The list of knowledge semantic configurations.</p>
         */
        @NameInMap("KnowledgeSemanticConfigList")
        public java.util.List<ListCustomAgentResponseBodyDataContentKnowledgeSemanticConfigList> knowledgeSemanticConfigList;

        /**
         * <p>The modifier.</p>
         * 
         * <strong>example:</strong>
         * <p>20372822********</p>
         */
        @NameInMap("Modifier")
        public String modifier;

        /**
         * <p>The name of the modifier.</p>
         * 
         * <strong>example:</strong>
         * <p>HaoY*****</p>
         */
        @NameInMap("ModifierUserName")
        public String modifierUserName;

        /**
         * <p>The name of the custom agent.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample agent name</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>The next run time of the scheduled task.</p>
         * 
         * <strong>example:</strong>
         * <p>1767715200</p>
         */
        @NameInMap("NextRuntime")
        public Long nextRuntime;

        /**
         * <p>The offline time.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-12-11T14:04:32.000+00:00</p>
         */
        @NameInMap("OfflineTime")
        public String offlineTime;

        /**
         * <p>The list of recommended questions.</p>
         * <ul>
         * <li>You can configure up to 10 recommended questions.</li>
         * </ul>
         */
        @NameInMap("RecommendQuestionList")
        public java.util.List<String> recommendQuestionList;

        /**
         * <p>The region.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The referenced historical session ID.</p>
         * 
         * <strong>example:</strong>
         * <p>99crainsjnve******vynid</p>
         */
        @NameInMap("RelatedSessionId")
        public String relatedSessionId;

        /**
         * <p>The release time.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-12-11T14:04:32.000+00:00</p>
         */
        @NameInMap("ReleaseTime")
        public String releaseTime;

        /**
         * <p>The scheduled task configuration.</p>
         */
        @NameInMap("ScheduleTaskConfig")
        public ListCustomAgentResponseBodyDataContentScheduleTaskConfig scheduleTaskConfig;

        /**
         * <p>The status of the custom agent.</p>
         * 
         * <strong>example:</strong>
         * <p>RELEASED</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The text report format.</p>
         * 
         * <strong>example:</strong>
         * <p>The text report requires all numbers to be written in Chinese characters instead of Arabic numerals</p>
         */
        @NameInMap("TextReportConfig")
        public String textReportConfig;

        /**
         * <p>The list of user-specified skills.</p>
         */
        @NameInMap("UserSpecifiedSkillList")
        public java.util.List<String> userSpecifiedSkillList;

        /**
         * <p>The web report format.</p>
         * 
         * <strong>example:</strong>
         * <p>The web report requires all numbers to be written in Chinese characters instead of Arabic numerals</p>
         */
        @NameInMap("WebReportConfig")
        public String webReportConfig;

        /**
         * <p>The web report theme. Valid values:</p>
         * <ul>
         * <li>default: Default.</li>
         * <li>journal: Journal.</li>
         * <li>legacy: Legacy.</li>
         * <li>neobrutalism: Neobrutalism.</li>
         * <li>infographic: Infographic.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        @NameInMap("WebReportTheme")
        public String webReportTheme;

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>56kv1pvl9uvt9**********bb</p>
         */
        @NameInMap("WorkspaceId")
        public String workspaceId;

        public static ListCustomAgentResponseBodyDataContent build(java.util.Map<String, ?> map) throws Exception {
            ListCustomAgentResponseBodyDataContent self = new ListCustomAgentResponseBodyDataContent();
            return TeaModel.build(map, self);
        }

        public ListCustomAgentResponseBodyDataContent setAgentType(String agentType) {
            this.agentType = agentType;
            return this;
        }
        public String getAgentType() {
            return this.agentType;
        }

        public ListCustomAgentResponseBodyDataContent setAliyunParentId(String aliyunParentId) {
            this.aliyunParentId = aliyunParentId;
            return this;
        }
        public String getAliyunParentId() {
            return this.aliyunParentId;
        }

        public ListCustomAgentResponseBodyDataContent setAliyunUid(String aliyunUid) {
            this.aliyunUid = aliyunUid;
            return this;
        }
        public String getAliyunUid() {
            return this.aliyunUid;
        }

        public ListCustomAgentResponseBodyDataContent setCallbackConfig(ListCustomAgentResponseBodyDataContentCallbackConfig callbackConfig) {
            this.callbackConfig = callbackConfig;
            return this;
        }
        public ListCustomAgentResponseBodyDataContentCallbackConfig getCallbackConfig() {
            return this.callbackConfig;
        }

        public ListCustomAgentResponseBodyDataContent setCreatorUserName(String creatorUserName) {
            this.creatorUserName = creatorUserName;
            return this;
        }
        public String getCreatorUserName() {
            return this.creatorUserName;
        }

        public ListCustomAgentResponseBodyDataContent setCustomAgentId(String customAgentId) {
            this.customAgentId = customAgentId;
            return this;
        }
        public String getCustomAgentId() {
            return this.customAgentId;
        }

        public ListCustomAgentResponseBodyDataContent setDMSUnit(String DMSUnit) {
            this.DMSUnit = DMSUnit;
            return this;
        }
        public String getDMSUnit() {
            return this.DMSUnit;
        }

        public ListCustomAgentResponseBodyDataContent setDataJson(String dataJson) {
            this.dataJson = dataJson;
            return this;
        }
        public String getDataJson() {
            return this.dataJson;
        }

        public ListCustomAgentResponseBodyDataContent setDefaultAgent(Integer defaultAgent) {
            this.defaultAgent = defaultAgent;
            return this;
        }
        public Integer getDefaultAgent() {
            return this.defaultAgent;
        }

        public ListCustomAgentResponseBodyDataContent setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListCustomAgentResponseBodyDataContent setDmsUnit(String dmsUnit) {
            this.dmsUnit = dmsUnit;
            return this;
        }
        public String getDmsUnit() {
            return this.dmsUnit;
        }

        public ListCustomAgentResponseBodyDataContent setExecutionConfig(ListCustomAgentResponseBodyDataContentExecutionConfig executionConfig) {
            this.executionConfig = executionConfig;
            return this;
        }
        public ListCustomAgentResponseBodyDataContentExecutionConfig getExecutionConfig() {
            return this.executionConfig;
        }

        public ListCustomAgentResponseBodyDataContent setGmtCreated(String gmtCreated) {
            this.gmtCreated = gmtCreated;
            return this;
        }
        public String getGmtCreated() {
            return this.gmtCreated;
        }

        public ListCustomAgentResponseBodyDataContent setGmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }
        public String getGmtModified() {
            return this.gmtModified;
        }

        public ListCustomAgentResponseBodyDataContent setInstruction(String instruction) {
            this.instruction = instruction;
            return this;
        }
        public String getInstruction() {
            return this.instruction;
        }

        public ListCustomAgentResponseBodyDataContent setIsScheduleTask(Boolean isScheduleTask) {
            this.isScheduleTask = isScheduleTask;
            return this;
        }
        public Boolean getIsScheduleTask() {
            return this.isScheduleTask;
        }

        public ListCustomAgentResponseBodyDataContent setKnowledge(String knowledge) {
            this.knowledge = knowledge;
            return this;
        }
        public String getKnowledge() {
            return this.knowledge;
        }

        public ListCustomAgentResponseBodyDataContent setKnowledgeConfigList(java.util.List<ListCustomAgentResponseBodyDataContentKnowledgeConfigList> knowledgeConfigList) {
            this.knowledgeConfigList = knowledgeConfigList;
            return this;
        }
        public java.util.List<ListCustomAgentResponseBodyDataContentKnowledgeConfigList> getKnowledgeConfigList() {
            return this.knowledgeConfigList;
        }

        public ListCustomAgentResponseBodyDataContent setKnowledgeSemanticConfigList(java.util.List<ListCustomAgentResponseBodyDataContentKnowledgeSemanticConfigList> knowledgeSemanticConfigList) {
            this.knowledgeSemanticConfigList = knowledgeSemanticConfigList;
            return this;
        }
        public java.util.List<ListCustomAgentResponseBodyDataContentKnowledgeSemanticConfigList> getKnowledgeSemanticConfigList() {
            return this.knowledgeSemanticConfigList;
        }

        public ListCustomAgentResponseBodyDataContent setModifier(String modifier) {
            this.modifier = modifier;
            return this;
        }
        public String getModifier() {
            return this.modifier;
        }

        public ListCustomAgentResponseBodyDataContent setModifierUserName(String modifierUserName) {
            this.modifierUserName = modifierUserName;
            return this;
        }
        public String getModifierUserName() {
            return this.modifierUserName;
        }

        public ListCustomAgentResponseBodyDataContent setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListCustomAgentResponseBodyDataContent setNextRuntime(Long nextRuntime) {
            this.nextRuntime = nextRuntime;
            return this;
        }
        public Long getNextRuntime() {
            return this.nextRuntime;
        }

        public ListCustomAgentResponseBodyDataContent setOfflineTime(String offlineTime) {
            this.offlineTime = offlineTime;
            return this;
        }
        public String getOfflineTime() {
            return this.offlineTime;
        }

        public ListCustomAgentResponseBodyDataContent setRecommendQuestionList(java.util.List<String> recommendQuestionList) {
            this.recommendQuestionList = recommendQuestionList;
            return this;
        }
        public java.util.List<String> getRecommendQuestionList() {
            return this.recommendQuestionList;
        }

        public ListCustomAgentResponseBodyDataContent setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public ListCustomAgentResponseBodyDataContent setRelatedSessionId(String relatedSessionId) {
            this.relatedSessionId = relatedSessionId;
            return this;
        }
        public String getRelatedSessionId() {
            return this.relatedSessionId;
        }

        public ListCustomAgentResponseBodyDataContent setReleaseTime(String releaseTime) {
            this.releaseTime = releaseTime;
            return this;
        }
        public String getReleaseTime() {
            return this.releaseTime;
        }

        public ListCustomAgentResponseBodyDataContent setScheduleTaskConfig(ListCustomAgentResponseBodyDataContentScheduleTaskConfig scheduleTaskConfig) {
            this.scheduleTaskConfig = scheduleTaskConfig;
            return this;
        }
        public ListCustomAgentResponseBodyDataContentScheduleTaskConfig getScheduleTaskConfig() {
            return this.scheduleTaskConfig;
        }

        public ListCustomAgentResponseBodyDataContent setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListCustomAgentResponseBodyDataContent setTextReportConfig(String textReportConfig) {
            this.textReportConfig = textReportConfig;
            return this;
        }
        public String getTextReportConfig() {
            return this.textReportConfig;
        }

        public ListCustomAgentResponseBodyDataContent setUserSpecifiedSkillList(java.util.List<String> userSpecifiedSkillList) {
            this.userSpecifiedSkillList = userSpecifiedSkillList;
            return this;
        }
        public java.util.List<String> getUserSpecifiedSkillList() {
            return this.userSpecifiedSkillList;
        }

        public ListCustomAgentResponseBodyDataContent setWebReportConfig(String webReportConfig) {
            this.webReportConfig = webReportConfig;
            return this;
        }
        public String getWebReportConfig() {
            return this.webReportConfig;
        }

        public ListCustomAgentResponseBodyDataContent setWebReportTheme(String webReportTheme) {
            this.webReportTheme = webReportTheme;
            return this;
        }
        public String getWebReportTheme() {
            return this.webReportTheme;
        }

        public ListCustomAgentResponseBodyDataContent setWorkspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }
        public String getWorkspaceId() {
            return this.workspaceId;
        }

    }

    public static class ListCustomAgentResponseBodyData extends TeaModel {
        /**
         * <p>The list of data content.</p>
         */
        @NameInMap("Content")
        public java.util.List<ListCustomAgentResponseBodyDataContent> content;

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("PageNumber")
        public Long pageNumber;

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        @NameInMap("PageSize")
        public Long pageSize;

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("TotalElements")
        public Long totalElements;

        /**
         * <p>The total number of pages.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("TotalPages")
        public Long totalPages;

        public static ListCustomAgentResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ListCustomAgentResponseBodyData self = new ListCustomAgentResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ListCustomAgentResponseBodyData setContent(java.util.List<ListCustomAgentResponseBodyDataContent> content) {
            this.content = content;
            return this;
        }
        public java.util.List<ListCustomAgentResponseBodyDataContent> getContent() {
            return this.content;
        }

        public ListCustomAgentResponseBodyData setPageNumber(Long pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }
        public Long getPageNumber() {
            return this.pageNumber;
        }

        public ListCustomAgentResponseBodyData setPageSize(Long pageSize) {
            this.pageSize = pageSize;
            return this;
        }
        public Long getPageSize() {
            return this.pageSize;
        }

        public ListCustomAgentResponseBodyData setTotalElements(Long totalElements) {
            this.totalElements = totalElements;
            return this;
        }
        public Long getTotalElements() {
            return this.totalElements;
        }

        public ListCustomAgentResponseBodyData setTotalPages(Long totalPages) {
            this.totalPages = totalPages;
            return this;
        }
        public Long getTotalPages() {
            return this.totalPages;
        }

    }

}

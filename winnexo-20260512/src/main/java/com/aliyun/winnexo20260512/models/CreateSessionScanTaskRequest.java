// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class CreateSessionScanTaskRequest extends TeaModel {
    /**
     * <p>The technical names of the positions. An empty array indicates no restrictions on positions.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;sales&quot;]</p>
     */
    @NameInMap("agents")
    public java.util.List<String> agents;

    /**
     * <p>Specifies whether to select all positions. Default value: true when no positions are specified.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("allPositions")
    public Boolean allPositions;

    /**
     * <p>The analysis configuration. Required for custom analysis. Disabled for semantic optimization.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;scenario&quot;:&quot;FEEDBACK&quot;,&quot;prompt&quot;:&quot;Summarize the reasons for user thumbs-down&quot;}</p>
     */
    @NameInMap("analysis")
    public CreateSessionScanTaskRequestAnalysis analysis;

    /**
     * <p>The analysis type. Valid values:</p>
     * <ul>
     * <li>SEMANTIC: Semantic optimization.</li>
     * <li>CUSTOM_ANALYSIS: Custom analysis.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>CUSTOM_ANALYSIS</p>
     */
    @NameInMap("analysisType")
    public String analysisType;

    /**
     * <p>The platform application token issued by the console. If specified, the task is executed as the user identified by opsUserId or opsUserCode.</p>
     * 
     * <strong>example:</strong>
     * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("appToken")
    public String appToken;

    /**
     * <p>The execution mode. Valid values:</p>
     * <ul>
     * <li>MANUAL: Manual.</li>
     * <li>SCHEDULED: Scheduled.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>MANUAL</p>
     */
    @NameInMap("executionMode")
    public String executionMode;

    /**
     * <p>The fixed time window. Required for manual tasks. The interval between the start and end time must be greater than zero and no more than 30 days.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;start&quot;:&quot;2026-12-12T00:00:00Z&quot;,&quot;end&quot;:&quot;2026-12-13T00:00:00Z&quot;}</p>
     */
    @NameInMap("fixedWindow")
    public CreateSessionScanTaskRequestFixedWindow fixedWindow;

    /**
     * <p>The technical name of the graph associated with the analysis.</p>
     * 
     * <strong>example:</strong>
     * <p>sales</p>
     */
    @NameInMap("graphName")
    public String graphName;

    /**
     * <p>Specifies whether to include collaboration groups. Default value: true when no positions are specified.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("includeCollaboration")
    public Boolean includeCollaboration;

    /**
     * <p>The number of additional retries after an execution failure. Valid values: 1 to 5. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("maxRetryCount")
    public Integer maxRetryCount;

    /**
     * <p>The task name. The name must be 1 to 30 characters in length after leading and trailing spaces are removed.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Weekly feedback analysis</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The proxy user identifier that corresponds to the identifier configured in the application credential, such as winnexo_uid, source_uid, or a user attribute code. Specify either this parameter or opsUserId. If both are specified, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The proxy user identifier that corresponds to the identifier configured in the application credential, such as winnexo_uid, source_uid, or a user attribute code. Specify either this parameter or opsUserCode. If both are specified, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>The idempotency key for the same submission. Must be 1 to 128 characters in length. Use the original value for retries and a new value for new operations.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>b67af4b4-23e9-4384-8bb1-1199fd2b67c4</p>
     */
    @NameInMap("requestKey")
    public String requestKey;

    /**
     * <p>The scheduling plan required for scheduled nodes. Scheduling is based on UTC+8.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;frequency&quot;:&quot;WEEKLY&quot;,&quot;weekday&quot;:1,&quot;runTime&quot;:&quot;09:00&quot;,&quot;lookbackDays&quot;:7}</p>
     */
    @NameInMap("schedule")
    public CreateSessionScanTaskRequestSchedule schedule;

    /**
     * <p>The session scope. The union of personal and workspace scopes. At least one scope must be enabled.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;personal&quot;:{&quot;enabled&quot;:true,&quot;feedbackUsers&quot;:[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]}}</p>
     */
    @NameInMap("scope")
    public CreateSessionScanTaskRequestScope scope;

    /**
     * <p>Specifies whether to submit the task for immediate first execution after creation. Default value: false. Can only be enabled for manual tasks.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("startImmediately")
    public Boolean startImmediately;

    /**
     * <p>The tenant ID. This is a common parameter. If not specified, the default tenant of the caller is used.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static CreateSessionScanTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSessionScanTaskRequest self = new CreateSessionScanTaskRequest();
        return TeaModel.build(map, self);
    }

    public CreateSessionScanTaskRequest setAgents(java.util.List<String> agents) {
        this.agents = agents;
        return this;
    }
    public java.util.List<String> getAgents() {
        return this.agents;
    }

    public CreateSessionScanTaskRequest setAllPositions(Boolean allPositions) {
        this.allPositions = allPositions;
        return this;
    }
    public Boolean getAllPositions() {
        return this.allPositions;
    }

    public CreateSessionScanTaskRequest setAnalysis(CreateSessionScanTaskRequestAnalysis analysis) {
        this.analysis = analysis;
        return this;
    }
    public CreateSessionScanTaskRequestAnalysis getAnalysis() {
        return this.analysis;
    }

    public CreateSessionScanTaskRequest setAnalysisType(String analysisType) {
        this.analysisType = analysisType;
        return this;
    }
    public String getAnalysisType() {
        return this.analysisType;
    }

    public CreateSessionScanTaskRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public CreateSessionScanTaskRequest setExecutionMode(String executionMode) {
        this.executionMode = executionMode;
        return this;
    }
    public String getExecutionMode() {
        return this.executionMode;
    }

    public CreateSessionScanTaskRequest setFixedWindow(CreateSessionScanTaskRequestFixedWindow fixedWindow) {
        this.fixedWindow = fixedWindow;
        return this;
    }
    public CreateSessionScanTaskRequestFixedWindow getFixedWindow() {
        return this.fixedWindow;
    }

    public CreateSessionScanTaskRequest setGraphName(String graphName) {
        this.graphName = graphName;
        return this;
    }
    public String getGraphName() {
        return this.graphName;
    }

    public CreateSessionScanTaskRequest setIncludeCollaboration(Boolean includeCollaboration) {
        this.includeCollaboration = includeCollaboration;
        return this;
    }
    public Boolean getIncludeCollaboration() {
        return this.includeCollaboration;
    }

    public CreateSessionScanTaskRequest setMaxRetryCount(Integer maxRetryCount) {
        this.maxRetryCount = maxRetryCount;
        return this;
    }
    public Integer getMaxRetryCount() {
        return this.maxRetryCount;
    }

    public CreateSessionScanTaskRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateSessionScanTaskRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public CreateSessionScanTaskRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public CreateSessionScanTaskRequest setRequestKey(String requestKey) {
        this.requestKey = requestKey;
        return this;
    }
    public String getRequestKey() {
        return this.requestKey;
    }

    public CreateSessionScanTaskRequest setSchedule(CreateSessionScanTaskRequestSchedule schedule) {
        this.schedule = schedule;
        return this;
    }
    public CreateSessionScanTaskRequestSchedule getSchedule() {
        return this.schedule;
    }

    public CreateSessionScanTaskRequest setScope(CreateSessionScanTaskRequestScope scope) {
        this.scope = scope;
        return this;
    }
    public CreateSessionScanTaskRequestScope getScope() {
        return this.scope;
    }

    public CreateSessionScanTaskRequest setStartImmediately(Boolean startImmediately) {
        this.startImmediately = startImmediately;
        return this;
    }
    public Boolean getStartImmediately() {
        return this.startImmediately;
    }

    public CreateSessionScanTaskRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

    public static class CreateSessionScanTaskRequestAnalysisSegments extends TeaModel {
        /**
         * <p>The text content. This parameter cannot be empty and can contain up to 20,000 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Summarize the reasons by position</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <p>The display name of the skill reference segment.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales report</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The unique code of the skill.</p>
         * 
         * <strong>example:</strong>
         * <p>sales-report</p>
         */
        @NameInMap("skillCode")
        public String skillCode;

        /**
         * <p>The reference segment type. Valid values:</p>
         * <ul>
         * <li>text: Text.</li>
         * <li>skill: Skill.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>text</p>
         */
        @NameInMap("type")
        public String type;

        public static CreateSessionScanTaskRequestAnalysisSegments build(java.util.Map<String, ?> map) throws Exception {
            CreateSessionScanTaskRequestAnalysisSegments self = new CreateSessionScanTaskRequestAnalysisSegments();
            return TeaModel.build(map, self);
        }

        public CreateSessionScanTaskRequestAnalysisSegments setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public CreateSessionScanTaskRequestAnalysisSegments setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateSessionScanTaskRequestAnalysisSegments setSkillCode(String skillCode) {
            this.skillCode = skillCode;
            return this;
        }
        public String getSkillCode() {
            return this.skillCode;
        }

        public CreateSessionScanTaskRequestAnalysisSegments setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateSessionScanTaskRequestAnalysis extends TeaModel {
        /**
         * <p>The model tier. Valid values:</p>
         * <ul>
         * <li>LIGHT: Lightweight.</li>
         * <li>STANDARD: Standard (default).</li>
         * <li>FLAGSHIP: Flagship.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>STANDARD</p>
         */
        @NameInMap("modelTier")
        public String modelTier;

        /**
         * <p>The analysis prompt. This parameter cannot be empty and can contain up to 20,000 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Summarize the reasons for user thumbs-down</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>The IDs of the accessible reference files. Maximum: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;file-01&quot;]</p>
         */
        @NameInMap("referenceFileIds")
        public java.util.List<String> referenceFileIds;

        /**
         * <p>The analysis scenario. Valid values:</p>
         * <ul>
         * <li>GENERAL: General analysis (default).</li>
         * <li>FEEDBACK: Thumbs-up/thumbs-down analysis.</li>
         * <li>CREDIT: Actual deduction analysis.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>FEEDBACK</p>
         */
        @NameInMap("scenario")
        public String scenario;

        /**
         * <p>The ordered text and skill reference segments. Maximum: 100.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;type&quot;:&quot;text&quot;,&quot;content&quot;:&quot;Summarize the reasons by position&quot;}]</p>
         */
        @NameInMap("segments")
        public java.util.List<CreateSessionScanTaskRequestAnalysisSegments> segments;

        /**
         * <p>The referenced skill codes. Maximum: 20. Must be consistent with the ordered reference segments.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;sales-report&quot;]</p>
         */
        @NameInMap("skillCodes")
        public java.util.List<String> skillCodes;

        /**
         * <p>The skill code to be analyzed. Can only be specified for CREDIT analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>sales-report</p>
         */
        @NameInMap("targetSkillCode")
        public String targetSkillCode;

        public static CreateSessionScanTaskRequestAnalysis build(java.util.Map<String, ?> map) throws Exception {
            CreateSessionScanTaskRequestAnalysis self = new CreateSessionScanTaskRequestAnalysis();
            return TeaModel.build(map, self);
        }

        public CreateSessionScanTaskRequestAnalysis setModelTier(String modelTier) {
            this.modelTier = modelTier;
            return this;
        }
        public String getModelTier() {
            return this.modelTier;
        }

        public CreateSessionScanTaskRequestAnalysis setPrompt(String prompt) {
            this.prompt = prompt;
            return this;
        }
        public String getPrompt() {
            return this.prompt;
        }

        public CreateSessionScanTaskRequestAnalysis setReferenceFileIds(java.util.List<String> referenceFileIds) {
            this.referenceFileIds = referenceFileIds;
            return this;
        }
        public java.util.List<String> getReferenceFileIds() {
            return this.referenceFileIds;
        }

        public CreateSessionScanTaskRequestAnalysis setScenario(String scenario) {
            this.scenario = scenario;
            return this;
        }
        public String getScenario() {
            return this.scenario;
        }

        public CreateSessionScanTaskRequestAnalysis setSegments(java.util.List<CreateSessionScanTaskRequestAnalysisSegments> segments) {
            this.segments = segments;
            return this;
        }
        public java.util.List<CreateSessionScanTaskRequestAnalysisSegments> getSegments() {
            return this.segments;
        }

        public CreateSessionScanTaskRequestAnalysis setSkillCodes(java.util.List<String> skillCodes) {
            this.skillCodes = skillCodes;
            return this;
        }
        public java.util.List<String> getSkillCodes() {
            return this.skillCodes;
        }

        public CreateSessionScanTaskRequestAnalysis setTargetSkillCode(String targetSkillCode) {
            this.targetSkillCode = targetSkillCode;
            return this;
        }
        public String getTargetSkillCode() {
            return this.targetSkillCode;
        }

    }

    public static class CreateSessionScanTaskRequestFixedWindow extends TeaModel {
        /**
         * <p>The exclusive end time in ISO 8601 format with time zone.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-13T00:00:00Z</p>
         */
        @NameInMap("end")
        public String end;

        /**
         * <p>The inclusive start time in ISO 8601 format with time zone.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-12T00:00:00Z</p>
         */
        @NameInMap("start")
        public String start;

        public static CreateSessionScanTaskRequestFixedWindow build(java.util.Map<String, ?> map) throws Exception {
            CreateSessionScanTaskRequestFixedWindow self = new CreateSessionScanTaskRequestFixedWindow();
            return TeaModel.build(map, self);
        }

        public CreateSessionScanTaskRequestFixedWindow setEnd(String end) {
            this.end = end;
            return this;
        }
        public String getEnd() {
            return this.end;
        }

        public CreateSessionScanTaskRequestFixedWindow setStart(String start) {
            this.start = start;
            return this;
        }
        public String getStart() {
            return this.start;
        }

    }

    public static class CreateSessionScanTaskRequestSchedule extends TeaModel {
        /**
         * <p>The schedule frequency. Valid values:</p>
         * <ul>
         * <li>DAILY: Daily.</li>
         * <li>WEEKLY: Weekly.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>WEEKLY</p>
         */
        @NameInMap("frequency")
        public String frequency;

        /**
         * <p>The number of days to look back. Valid values: 1 to 30. Default value: 1 for daily schedules and 7 for weekly schedules.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        @NameInMap("lookbackDays")
        public Integer lookbackDays;

        /**
         * <p>The runtime in UTC+8. Format: HH:mm.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>09:00</p>
         */
        @NameInMap("runTime")
        public String runTime;

        /**
         * <p>The schedule time zone. Fixed to Asia/Shanghai.</p>
         * 
         * <strong>example:</strong>
         * <p>Asia/Shanghai</p>
         */
        @NameInMap("timezone")
        public String timezone;

        /**
         * <p>The day of the week. Valid values: 1 to 7, which represent Monday to Sunday. Required only for weekly schedules.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("weekday")
        public Integer weekday;

        public static CreateSessionScanTaskRequestSchedule build(java.util.Map<String, ?> map) throws Exception {
            CreateSessionScanTaskRequestSchedule self = new CreateSessionScanTaskRequestSchedule();
            return TeaModel.build(map, self);
        }

        public CreateSessionScanTaskRequestSchedule setFrequency(String frequency) {
            this.frequency = frequency;
            return this;
        }
        public String getFrequency() {
            return this.frequency;
        }

        public CreateSessionScanTaskRequestSchedule setLookbackDays(Integer lookbackDays) {
            this.lookbackDays = lookbackDays;
            return this;
        }
        public Integer getLookbackDays() {
            return this.lookbackDays;
        }

        public CreateSessionScanTaskRequestSchedule setRunTime(String runTime) {
            this.runTime = runTime;
            return this;
        }
        public String getRunTime() {
            return this.runTime;
        }

        public CreateSessionScanTaskRequestSchedule setTimezone(String timezone) {
            this.timezone = timezone;
            return this;
        }
        public String getTimezone() {
            return this.timezone;
        }

        public CreateSessionScanTaskRequestSchedule setWeekday(Integer weekday) {
            this.weekday = weekday;
            return this;
        }
        public Integer getWeekday() {
            return this.weekday;
        }

    }

    public static class CreateSessionScanTaskRequestScopeGroupFeedbackUsers extends TeaModel {
        /**
         * <p>The feedback channel. Valid values:</p>
         * <ul>
         * <li>PC: Platform user.</li>
         * <li>DINGTALK: DingTalk user.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>PC</p>
         */
        @NameInMap("channel")
        public String channel;

        /**
         * <p>The feedback user identifier within the channel.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("userId")
        public String userId;

        public static CreateSessionScanTaskRequestScopeGroupFeedbackUsers build(java.util.Map<String, ?> map) throws Exception {
            CreateSessionScanTaskRequestScopeGroupFeedbackUsers self = new CreateSessionScanTaskRequestScopeGroupFeedbackUsers();
            return TeaModel.build(map, self);
        }

        public CreateSessionScanTaskRequestScopeGroupFeedbackUsers setChannel(String channel) {
            this.channel = channel;
            return this;
        }
        public String getChannel() {
            return this.channel;
        }

        public CreateSessionScanTaskRequestScopeGroupFeedbackUsers setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

    }

    public static class CreateSessionScanTaskRequestScopeGroup extends TeaModel {
        /**
         * <p>The conversation types. Valid values:</p>
         * <ul>
         * <li>CHAT: Regular conversation.</li>
         * <li>SKILL: Skill conversation.</li>
         * <li>AUTOMATION: Automation conversation.
         * If left empty, no restrictions apply.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[&quot;CHAT&quot;]</p>
         */
        @NameInMap("conversationTypes")
        public java.util.List<String> conversationTypes;

        /**
         * <p>Specifies whether to enable this scope. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The feedback users for thumbs-up/thumbs-down analysis. Maximum: 200. If left empty, no restrictions apply.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]</p>
         */
        @NameInMap("feedbackUsers")
        public java.util.List<CreateSessionScanTaskRequestScopeGroupFeedbackUsers> feedbackUsers;

        /**
         * <p>The initiator identifiers. If left empty, no restrictions apply. This parameter is disabled for thumbs-up/thumbs-down analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;123&quot;]</p>
         */
        @NameInMap("initiators")
        public java.util.List<String> initiators;

        public static CreateSessionScanTaskRequestScopeGroup build(java.util.Map<String, ?> map) throws Exception {
            CreateSessionScanTaskRequestScopeGroup self = new CreateSessionScanTaskRequestScopeGroup();
            return TeaModel.build(map, self);
        }

        public CreateSessionScanTaskRequestScopeGroup setConversationTypes(java.util.List<String> conversationTypes) {
            this.conversationTypes = conversationTypes;
            return this;
        }
        public java.util.List<String> getConversationTypes() {
            return this.conversationTypes;
        }

        public CreateSessionScanTaskRequestScopeGroup setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CreateSessionScanTaskRequestScopeGroup setFeedbackUsers(java.util.List<CreateSessionScanTaskRequestScopeGroupFeedbackUsers> feedbackUsers) {
            this.feedbackUsers = feedbackUsers;
            return this;
        }
        public java.util.List<CreateSessionScanTaskRequestScopeGroupFeedbackUsers> getFeedbackUsers() {
            return this.feedbackUsers;
        }

        public CreateSessionScanTaskRequestScopeGroup setInitiators(java.util.List<String> initiators) {
            this.initiators = initiators;
            return this;
        }
        public java.util.List<String> getInitiators() {
            return this.initiators;
        }

    }

    public static class CreateSessionScanTaskRequestScopePersonalFeedbackUsers extends TeaModel {
        /**
         * <p>The feedback channel. Valid values:</p>
         * <ul>
         * <li>PC: Platform user.</li>
         * <li>DINGTALK: DingTalk user.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>PC</p>
         */
        @NameInMap("channel")
        public String channel;

        /**
         * <p>The feedback user identifier within the channel.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("userId")
        public String userId;

        public static CreateSessionScanTaskRequestScopePersonalFeedbackUsers build(java.util.Map<String, ?> map) throws Exception {
            CreateSessionScanTaskRequestScopePersonalFeedbackUsers self = new CreateSessionScanTaskRequestScopePersonalFeedbackUsers();
            return TeaModel.build(map, self);
        }

        public CreateSessionScanTaskRequestScopePersonalFeedbackUsers setChannel(String channel) {
            this.channel = channel;
            return this;
        }
        public String getChannel() {
            return this.channel;
        }

        public CreateSessionScanTaskRequestScopePersonalFeedbackUsers setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

    }

    public static class CreateSessionScanTaskRequestScopePersonal extends TeaModel {
        /**
         * <p>The conversation types. Valid values:</p>
         * <ul>
         * <li>CHAT: Regular conversation.</li>
         * <li>SKILL: Skill conversation.</li>
         * <li>AUTOMATION: Automation conversation.
         * If left empty, no restrictions apply.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[&quot;CHAT&quot;]</p>
         */
        @NameInMap("conversationTypes")
        public java.util.List<String> conversationTypes;

        /**
         * <p>Specifies whether to enable this scope. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The feedback users for thumbs-up/thumbs-down analysis. Maximum: 200. If left empty, no restrictions apply.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]</p>
         */
        @NameInMap("feedbackUsers")
        public java.util.List<CreateSessionScanTaskRequestScopePersonalFeedbackUsers> feedbackUsers;

        /**
         * <p>The initiator identifiers. If left empty, no restrictions apply. This parameter is disabled for thumbs-up/thumbs-down analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;123&quot;]</p>
         */
        @NameInMap("initiators")
        public java.util.List<String> initiators;

        public static CreateSessionScanTaskRequestScopePersonal build(java.util.Map<String, ?> map) throws Exception {
            CreateSessionScanTaskRequestScopePersonal self = new CreateSessionScanTaskRequestScopePersonal();
            return TeaModel.build(map, self);
        }

        public CreateSessionScanTaskRequestScopePersonal setConversationTypes(java.util.List<String> conversationTypes) {
            this.conversationTypes = conversationTypes;
            return this;
        }
        public java.util.List<String> getConversationTypes() {
            return this.conversationTypes;
        }

        public CreateSessionScanTaskRequestScopePersonal setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CreateSessionScanTaskRequestScopePersonal setFeedbackUsers(java.util.List<CreateSessionScanTaskRequestScopePersonalFeedbackUsers> feedbackUsers) {
            this.feedbackUsers = feedbackUsers;
            return this;
        }
        public java.util.List<CreateSessionScanTaskRequestScopePersonalFeedbackUsers> getFeedbackUsers() {
            return this.feedbackUsers;
        }

        public CreateSessionScanTaskRequestScopePersonal setInitiators(java.util.List<String> initiators) {
            this.initiators = initiators;
            return this;
        }
        public java.util.List<String> getInitiators() {
            return this.initiators;
        }

    }

    public static class CreateSessionScanTaskRequestScope extends TeaModel {
        /**
         * <p>The workspace session scope. If not specified, this scope is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;enabled&quot;:true,&quot;feedbackUsers&quot;:[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]}</p>
         */
        @NameInMap("group")
        public CreateSessionScanTaskRequestScopeGroup group;

        /**
         * <p>The personal session scope. If not specified, this scope is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;enabled&quot;:true,&quot;feedbackUsers&quot;:[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]}</p>
         */
        @NameInMap("personal")
        public CreateSessionScanTaskRequestScopePersonal personal;

        public static CreateSessionScanTaskRequestScope build(java.util.Map<String, ?> map) throws Exception {
            CreateSessionScanTaskRequestScope self = new CreateSessionScanTaskRequestScope();
            return TeaModel.build(map, self);
        }

        public CreateSessionScanTaskRequestScope setGroup(CreateSessionScanTaskRequestScopeGroup group) {
            this.group = group;
            return this;
        }
        public CreateSessionScanTaskRequestScopeGroup getGroup() {
            return this.group;
        }

        public CreateSessionScanTaskRequestScope setPersonal(CreateSessionScanTaskRequestScopePersonal personal) {
            this.personal = personal;
            return this;
        }
        public CreateSessionScanTaskRequestScopePersonal getPersonal() {
            return this.personal;
        }

    }

}

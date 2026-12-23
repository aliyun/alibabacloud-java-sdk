// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class GetSessionScanTaskResponseBody extends TeaModel {
    /**
     * <p>The technical names of the positions. If you pass an empty array, all positions are included by default.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;sales&quot;]</p>
     */
    @NameInMap("agents")
    public java.util.List<String> agents;

    /**
     * <p>Specifies whether to select all positions. If no position is specified, this feature is enabled by default.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("allPositions")
    public Boolean allPositions;

    /**
     * <p>The analysis configuration required for custom analysis. This field is disabled for semantic optimization.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;scenario&quot;:&quot;FEEDBACK&quot;,&quot;prompt&quot;:&quot;Summarize the reasons why users give a thumbs-down&quot;}</p>
     */
    @NameInMap("analysis")
    public GetSessionScanTaskResponseBodyAnalysis analysis;

    /**
     * <p>The analysis type. Valid values:</p>
     * <ul>
     * <li>SEMANTIC: semantic optimization</li>
     * <li>CUSTOM_ANALYSIS: custom analysis</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>CUSTOM_ANALYSIS</p>
     */
    @NameInMap("analysisType")
    public String analysisType;

    /**
     * <p>The identifier of the reason why the operation cannot be performed. This field is empty when the operation can be performed.</p>
     * 
     * <strong>example:</strong>
     * <p>ANALYSIS_RESULT_NOT_READY</p>
     */
    @NameInMap("blockedReason")
    public String blockedReason;

    /**
     * <p>Specifies whether you are allowed to edit the current manual task.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("canEdit")
    public Boolean canEdit;

    /**
     * <p>Specifies whether you are allowed to manually run the current manual task.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("canRun")
    public Boolean canRun;

    /**
     * <p>The business status code. A value of 200 indicates success. A failure returns a backend error code, such as ERR.* or InvalidParameter.*.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The task definition ID returned by the create operation or the task list. The value must be a positive integer in string format.</p>
     * 
     * <strong>example:</strong>
     * <p>1024</p>
     */
    @NameInMap("definitionId")
    public String definitionId;

    /**
     * <p>The execution mode. Valid values:</p>
     * <ul>
     * <li>MANUAL: manual execution</li>
     * <li>SCHEDULED: scheduled execution</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>MANUAL</p>
     */
    @NameInMap("executionMode")
    public String executionMode;

    /**
     * <p>The fixed time window required for manual tasks. The interval between the start time and the end time must be greater than zero and cannot exceed 30 days.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;start&quot;:&quot;2026-12-12T00:00:00Z&quot;,&quot;end&quot;:&quot;2026-12-13T00:00:00Z&quot;}</p>
     */
    @NameInMap("fixedWindow")
    public GetSessionScanTaskResponseBodyFixedWindow fixedWindow;

    /**
     * <p>The technical name of the graph associated with the analysis.</p>
     * 
     * <strong>example:</strong>
     * <p>sales</p>
     */
    @NameInMap("graphName")
    public String graphName;

    /**
     * <p>Specifies whether to include collaboration groups. If no position is specified, this feature is enabled by default.</p>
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
     * <p>The error description. This field is empty when the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The task name. The name must be 1 to 30 characters in length after leading and trailing spaces are removed.</p>
     * 
     * <strong>example:</strong>
     * <p>Weekly feedback analysis</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The next scheduled execution time in UTC. This field is empty when the scheduled plan is disabled.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-21T01:00:00Z</p>
     */
    @NameInMap("nextRunAt")
    public String nextRunAt;

    /**
     * <p>The request tracking ID.</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Specifies whether you need to confirm the change in the data extraction criteria for historical tasks.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("requiresScopeConfirmation")
    public Boolean requiresScopeConfirmation;

    /**
     * <p>The analysis scenario. Valid values:</p>
     * <ul>
     * <li>GENERAL: general analysis. This is the default value.</li>
     * <li>FEEDBACK: thumbs-up and thumbs-down analysis</li>
     * <li>CREDIT: actual deduction analysis</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>FEEDBACK</p>
     */
    @NameInMap("scenario")
    public String scenario;

    /**
     * <p>The execution plan required for scheduled nodes. Scheduling is based on UTC+8.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;frequency&quot;:&quot;WEEKLY&quot;,&quot;weekday&quot;:1,&quot;runTime&quot;:&quot;09:00&quot;,&quot;lookbackDays&quot;:7}</p>
     */
    @NameInMap("schedule")
    public GetSessionScanTaskResponseBodySchedule schedule;

    /**
     * <p>Specifies whether the scheduled plan is enabled. If this feature is disabled, scheduled execution is not triggered.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("scheduleEnabled")
    public Boolean scheduleEnabled;

    /**
     * <p>The session scope. The union of personal and workspace scopes is used. At least one scope must be enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;personal&quot;:{&quot;enabled&quot;:true,&quot;feedbackUsers&quot;:[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]}}</p>
     */
    @NameInMap("scope")
    public GetSessionScanTaskResponseBodyScope scope;

    /**
     * <p>The time criteria for data extraction. The time is calculated based on the conversation creation time, response time, or feedback time.</p>
     * 
     * <strong>example:</strong>
     * <p>FEEDBACK_TIME_V1</p>
     */
    @NameInMap("scopeSemantics")
    public String scopeSemantics;

    /**
     * <p>The most recent update time of the configuration. The time is displayed in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-14T01:00:00Z</p>
     */
    @NameInMap("updatedAt")
    public String updatedAt;

    /**
     * <p>The current task version. When you update the task, pass the version number returned by the most recent query.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("version")
    public Integer version;

    public static GetSessionScanTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSessionScanTaskResponseBody self = new GetSessionScanTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSessionScanTaskResponseBody setAgents(java.util.List<String> agents) {
        this.agents = agents;
        return this;
    }
    public java.util.List<String> getAgents() {
        return this.agents;
    }

    public GetSessionScanTaskResponseBody setAllPositions(Boolean allPositions) {
        this.allPositions = allPositions;
        return this;
    }
    public Boolean getAllPositions() {
        return this.allPositions;
    }

    public GetSessionScanTaskResponseBody setAnalysis(GetSessionScanTaskResponseBodyAnalysis analysis) {
        this.analysis = analysis;
        return this;
    }
    public GetSessionScanTaskResponseBodyAnalysis getAnalysis() {
        return this.analysis;
    }

    public GetSessionScanTaskResponseBody setAnalysisType(String analysisType) {
        this.analysisType = analysisType;
        return this;
    }
    public String getAnalysisType() {
        return this.analysisType;
    }

    public GetSessionScanTaskResponseBody setBlockedReason(String blockedReason) {
        this.blockedReason = blockedReason;
        return this;
    }
    public String getBlockedReason() {
        return this.blockedReason;
    }

    public GetSessionScanTaskResponseBody setCanEdit(Boolean canEdit) {
        this.canEdit = canEdit;
        return this;
    }
    public Boolean getCanEdit() {
        return this.canEdit;
    }

    public GetSessionScanTaskResponseBody setCanRun(Boolean canRun) {
        this.canRun = canRun;
        return this;
    }
    public Boolean getCanRun() {
        return this.canRun;
    }

    public GetSessionScanTaskResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetSessionScanTaskResponseBody setDefinitionId(String definitionId) {
        this.definitionId = definitionId;
        return this;
    }
    public String getDefinitionId() {
        return this.definitionId;
    }

    public GetSessionScanTaskResponseBody setExecutionMode(String executionMode) {
        this.executionMode = executionMode;
        return this;
    }
    public String getExecutionMode() {
        return this.executionMode;
    }

    public GetSessionScanTaskResponseBody setFixedWindow(GetSessionScanTaskResponseBodyFixedWindow fixedWindow) {
        this.fixedWindow = fixedWindow;
        return this;
    }
    public GetSessionScanTaskResponseBodyFixedWindow getFixedWindow() {
        return this.fixedWindow;
    }

    public GetSessionScanTaskResponseBody setGraphName(String graphName) {
        this.graphName = graphName;
        return this;
    }
    public String getGraphName() {
        return this.graphName;
    }

    public GetSessionScanTaskResponseBody setIncludeCollaboration(Boolean includeCollaboration) {
        this.includeCollaboration = includeCollaboration;
        return this;
    }
    public Boolean getIncludeCollaboration() {
        return this.includeCollaboration;
    }

    public GetSessionScanTaskResponseBody setMaxRetryCount(Integer maxRetryCount) {
        this.maxRetryCount = maxRetryCount;
        return this;
    }
    public Integer getMaxRetryCount() {
        return this.maxRetryCount;
    }

    public GetSessionScanTaskResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetSessionScanTaskResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public GetSessionScanTaskResponseBody setNextRunAt(String nextRunAt) {
        this.nextRunAt = nextRunAt;
        return this;
    }
    public String getNextRunAt() {
        return this.nextRunAt;
    }

    public GetSessionScanTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetSessionScanTaskResponseBody setRequiresScopeConfirmation(Boolean requiresScopeConfirmation) {
        this.requiresScopeConfirmation = requiresScopeConfirmation;
        return this;
    }
    public Boolean getRequiresScopeConfirmation() {
        return this.requiresScopeConfirmation;
    }

    public GetSessionScanTaskResponseBody setScenario(String scenario) {
        this.scenario = scenario;
        return this;
    }
    public String getScenario() {
        return this.scenario;
    }

    public GetSessionScanTaskResponseBody setSchedule(GetSessionScanTaskResponseBodySchedule schedule) {
        this.schedule = schedule;
        return this;
    }
    public GetSessionScanTaskResponseBodySchedule getSchedule() {
        return this.schedule;
    }

    public GetSessionScanTaskResponseBody setScheduleEnabled(Boolean scheduleEnabled) {
        this.scheduleEnabled = scheduleEnabled;
        return this;
    }
    public Boolean getScheduleEnabled() {
        return this.scheduleEnabled;
    }

    public GetSessionScanTaskResponseBody setScope(GetSessionScanTaskResponseBodyScope scope) {
        this.scope = scope;
        return this;
    }
    public GetSessionScanTaskResponseBodyScope getScope() {
        return this.scope;
    }

    public GetSessionScanTaskResponseBody setScopeSemantics(String scopeSemantics) {
        this.scopeSemantics = scopeSemantics;
        return this;
    }
    public String getScopeSemantics() {
        return this.scopeSemantics;
    }

    public GetSessionScanTaskResponseBody setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public GetSessionScanTaskResponseBody setVersion(Integer version) {
        this.version = version;
        return this;
    }
    public Integer getVersion() {
        return this.version;
    }

    public static class GetSessionScanTaskResponseBodyAnalysisSegments extends TeaModel {
        /**
         * <p>The text content. This field cannot be empty and can contain up to 20,000 characters.</p>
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
         * <p>The type of the reference segment. Valid values:</p>
         * <ul>
         * <li>text: text</li>
         * <li>skill: skill</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>text</p>
         */
        @NameInMap("type")
        public String type;

        public static GetSessionScanTaskResponseBodyAnalysisSegments build(java.util.Map<String, ?> map) throws Exception {
            GetSessionScanTaskResponseBodyAnalysisSegments self = new GetSessionScanTaskResponseBodyAnalysisSegments();
            return TeaModel.build(map, self);
        }

        public GetSessionScanTaskResponseBodyAnalysisSegments setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public GetSessionScanTaskResponseBodyAnalysisSegments setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetSessionScanTaskResponseBodyAnalysisSegments setSkillCode(String skillCode) {
            this.skillCode = skillCode;
            return this;
        }
        public String getSkillCode() {
            return this.skillCode;
        }

        public GetSessionScanTaskResponseBodyAnalysisSegments setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetSessionScanTaskResponseBodyAnalysis extends TeaModel {
        /**
         * <p>The model tier. Valid values:</p>
         * <ul>
         * <li>LIGHT: lightweight</li>
         * <li>STANDARD: standard. This is the default value.</li>
         * <li>FLAGSHIP: flagship</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>STANDARD</p>
         */
        @NameInMap("modelTier")
        public String modelTier;

        /**
         * <p>The analysis prompt. This field cannot be empty and can contain up to 20,000 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Summarize the reasons why users give a thumbs-down</p>
         */
        @NameInMap("prompt")
        public String prompt;

        /**
         * <p>The IDs of the accessible reference files. You can specify up to 20 IDs.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;file-01&quot;]</p>
         */
        @NameInMap("referenceFileIds")
        public java.util.List<String> referenceFileIds;

        /**
         * <p>The analysis scenario. Valid values:</p>
         * <ul>
         * <li>GENERAL: general analysis. This is the default value.</li>
         * <li>FEEDBACK: thumbs-up and thumbs-down analysis</li>
         * <li>CREDIT: actual deduction analysis</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>FEEDBACK</p>
         */
        @NameInMap("scenario")
        public String scenario;

        /**
         * <p>The ordered text and skill reference segments. You can specify up to 100 segments.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;type&quot;:&quot;text&quot;,&quot;content&quot;:&quot;Summarize the reasons by position&quot;}]</p>
         */
        @NameInMap("segments")
        public java.util.List<GetSessionScanTaskResponseBodyAnalysisSegments> segments;

        /**
         * <p>The codes of the referenced skills. You can specify up to 20 codes, which must be consistent with the ordered reference segments.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;sales-report&quot;]</p>
         */
        @NameInMap("skillCodes")
        public java.util.List<String> skillCodes;

        /**
         * <p>The code of the skill to be analyzed. This field can be specified only for CREDIT analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>sales-report</p>
         */
        @NameInMap("targetSkillCode")
        public String targetSkillCode;

        public static GetSessionScanTaskResponseBodyAnalysis build(java.util.Map<String, ?> map) throws Exception {
            GetSessionScanTaskResponseBodyAnalysis self = new GetSessionScanTaskResponseBodyAnalysis();
            return TeaModel.build(map, self);
        }

        public GetSessionScanTaskResponseBodyAnalysis setModelTier(String modelTier) {
            this.modelTier = modelTier;
            return this;
        }
        public String getModelTier() {
            return this.modelTier;
        }

        public GetSessionScanTaskResponseBodyAnalysis setPrompt(String prompt) {
            this.prompt = prompt;
            return this;
        }
        public String getPrompt() {
            return this.prompt;
        }

        public GetSessionScanTaskResponseBodyAnalysis setReferenceFileIds(java.util.List<String> referenceFileIds) {
            this.referenceFileIds = referenceFileIds;
            return this;
        }
        public java.util.List<String> getReferenceFileIds() {
            return this.referenceFileIds;
        }

        public GetSessionScanTaskResponseBodyAnalysis setScenario(String scenario) {
            this.scenario = scenario;
            return this;
        }
        public String getScenario() {
            return this.scenario;
        }

        public GetSessionScanTaskResponseBodyAnalysis setSegments(java.util.List<GetSessionScanTaskResponseBodyAnalysisSegments> segments) {
            this.segments = segments;
            return this;
        }
        public java.util.List<GetSessionScanTaskResponseBodyAnalysisSegments> getSegments() {
            return this.segments;
        }

        public GetSessionScanTaskResponseBodyAnalysis setSkillCodes(java.util.List<String> skillCodes) {
            this.skillCodes = skillCodes;
            return this;
        }
        public java.util.List<String> getSkillCodes() {
            return this.skillCodes;
        }

        public GetSessionScanTaskResponseBodyAnalysis setTargetSkillCode(String targetSkillCode) {
            this.targetSkillCode = targetSkillCode;
            return this;
        }
        public String getTargetSkillCode() {
            return this.targetSkillCode;
        }

    }

    public static class GetSessionScanTaskResponseBodyFixedWindow extends TeaModel {
        /**
         * <p>The exclusive end time in ISO 8601 format with time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-13T00:00:00Z</p>
         */
        @NameInMap("end")
        public String end;

        /**
         * <p>The inclusive start time in ISO 8601 format with time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-12T00:00:00Z</p>
         */
        @NameInMap("start")
        public String start;

        public static GetSessionScanTaskResponseBodyFixedWindow build(java.util.Map<String, ?> map) throws Exception {
            GetSessionScanTaskResponseBodyFixedWindow self = new GetSessionScanTaskResponseBodyFixedWindow();
            return TeaModel.build(map, self);
        }

        public GetSessionScanTaskResponseBodyFixedWindow setEnd(String end) {
            this.end = end;
            return this;
        }
        public String getEnd() {
            return this.end;
        }

        public GetSessionScanTaskResponseBodyFixedWindow setStart(String start) {
            this.start = start;
            return this;
        }
        public String getStart() {
            return this.start;
        }

    }

    public static class GetSessionScanTaskResponseBodySchedule extends TeaModel {
        /**
         * <p>The scheduling frequency. Valid values:</p>
         * <ul>
         * <li>DAILY: every day</li>
         * <li>WEEKLY: every week</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>WEEKLY</p>
         */
        @NameInMap("frequency")
        public String frequency;

        /**
         * <p>The number of days to look back. Valid values: 1 to 30. The default value is 1 for daily plans and 7 for weekly plans.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        @NameInMap("lookbackDays")
        public Integer lookbackDays;

        /**
         * <p>The runtime in UTC+8. The format is HH:mm.</p>
         * 
         * <strong>example:</strong>
         * <p>09:00</p>
         */
        @NameInMap("runTime")
        public String runTime;

        /**
         * <p>The scheduling time zone. The value is fixed to Asia/Shanghai.</p>
         * 
         * <strong>example:</strong>
         * <p>Asia/Shanghai</p>
         */
        @NameInMap("timezone")
        public String timezone;

        /**
         * <p>The day of the week. Valid values: 1 to 7, which represent Monday to Sunday. This field is required only for weekly plans.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("weekday")
        public Integer weekday;

        public static GetSessionScanTaskResponseBodySchedule build(java.util.Map<String, ?> map) throws Exception {
            GetSessionScanTaskResponseBodySchedule self = new GetSessionScanTaskResponseBodySchedule();
            return TeaModel.build(map, self);
        }

        public GetSessionScanTaskResponseBodySchedule setFrequency(String frequency) {
            this.frequency = frequency;
            return this;
        }
        public String getFrequency() {
            return this.frequency;
        }

        public GetSessionScanTaskResponseBodySchedule setLookbackDays(Integer lookbackDays) {
            this.lookbackDays = lookbackDays;
            return this;
        }
        public Integer getLookbackDays() {
            return this.lookbackDays;
        }

        public GetSessionScanTaskResponseBodySchedule setRunTime(String runTime) {
            this.runTime = runTime;
            return this;
        }
        public String getRunTime() {
            return this.runTime;
        }

        public GetSessionScanTaskResponseBodySchedule setTimezone(String timezone) {
            this.timezone = timezone;
            return this;
        }
        public String getTimezone() {
            return this.timezone;
        }

        public GetSessionScanTaskResponseBodySchedule setWeekday(Integer weekday) {
            this.weekday = weekday;
            return this;
        }
        public Integer getWeekday() {
            return this.weekday;
        }

    }

    public static class GetSessionScanTaskResponseBodyScopeGroupFeedbackUsers extends TeaModel {
        /**
         * <p>The feedback channel. Valid values:</p>
         * <ul>
         * <li>PC: platform user</li>
         * <li>DINGTALK: DingTalk user</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PC</p>
         */
        @NameInMap("channel")
        public String channel;

        /**
         * <p>The identifier of the feedback user within the channel.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("userId")
        public String userId;

        public static GetSessionScanTaskResponseBodyScopeGroupFeedbackUsers build(java.util.Map<String, ?> map) throws Exception {
            GetSessionScanTaskResponseBodyScopeGroupFeedbackUsers self = new GetSessionScanTaskResponseBodyScopeGroupFeedbackUsers();
            return TeaModel.build(map, self);
        }

        public GetSessionScanTaskResponseBodyScopeGroupFeedbackUsers setChannel(String channel) {
            this.channel = channel;
            return this;
        }
        public String getChannel() {
            return this.channel;
        }

        public GetSessionScanTaskResponseBodyScopeGroupFeedbackUsers setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

    }

    public static class GetSessionScanTaskResponseBodyScopeGroup extends TeaModel {
        /**
         * <p>The conversation types. Valid values:</p>
         * <ul>
         * <li>CHAT: regular conversation</li>
         * <li>SKILL: skill conversation</li>
         * <li>AUTOMATION: automation conversation
         * If you leave this field empty, all conversation types are included.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[&quot;CHAT&quot;]</p>
         */
        @NameInMap("conversationTypes")
        public java.util.List<String> conversationTypes;

        /**
         * <p>Specifies whether to enable the personal scope. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The users who provide feedback for thumbs-up and thumbs-down analysis. You can specify up to 200 users. If you leave this field empty, all feedback users are included.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]</p>
         */
        @NameInMap("feedbackUsers")
        public java.util.List<GetSessionScanTaskResponseBodyScopeGroupFeedbackUsers> feedbackUsers;

        /**
         * <p>The initiator identifiers. If you leave this field empty, all initiators are included. This field is disabled for thumbs-up and thumbs-down analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;123&quot;]</p>
         */
        @NameInMap("initiators")
        public java.util.List<String> initiators;

        public static GetSessionScanTaskResponseBodyScopeGroup build(java.util.Map<String, ?> map) throws Exception {
            GetSessionScanTaskResponseBodyScopeGroup self = new GetSessionScanTaskResponseBodyScopeGroup();
            return TeaModel.build(map, self);
        }

        public GetSessionScanTaskResponseBodyScopeGroup setConversationTypes(java.util.List<String> conversationTypes) {
            this.conversationTypes = conversationTypes;
            return this;
        }
        public java.util.List<String> getConversationTypes() {
            return this.conversationTypes;
        }

        public GetSessionScanTaskResponseBodyScopeGroup setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetSessionScanTaskResponseBodyScopeGroup setFeedbackUsers(java.util.List<GetSessionScanTaskResponseBodyScopeGroupFeedbackUsers> feedbackUsers) {
            this.feedbackUsers = feedbackUsers;
            return this;
        }
        public java.util.List<GetSessionScanTaskResponseBodyScopeGroupFeedbackUsers> getFeedbackUsers() {
            return this.feedbackUsers;
        }

        public GetSessionScanTaskResponseBodyScopeGroup setInitiators(java.util.List<String> initiators) {
            this.initiators = initiators;
            return this;
        }
        public java.util.List<String> getInitiators() {
            return this.initiators;
        }

    }

    public static class GetSessionScanTaskResponseBodyScopePersonalFeedbackUsers extends TeaModel {
        /**
         * <p>The feedback channel. Valid values:</p>
         * <ul>
         * <li>PC: platform user</li>
         * <li>DINGTALK: DingTalk user</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PC</p>
         */
        @NameInMap("channel")
        public String channel;

        /**
         * <p>The identifier of the feedback user within the channel.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("userId")
        public String userId;

        public static GetSessionScanTaskResponseBodyScopePersonalFeedbackUsers build(java.util.Map<String, ?> map) throws Exception {
            GetSessionScanTaskResponseBodyScopePersonalFeedbackUsers self = new GetSessionScanTaskResponseBodyScopePersonalFeedbackUsers();
            return TeaModel.build(map, self);
        }

        public GetSessionScanTaskResponseBodyScopePersonalFeedbackUsers setChannel(String channel) {
            this.channel = channel;
            return this;
        }
        public String getChannel() {
            return this.channel;
        }

        public GetSessionScanTaskResponseBodyScopePersonalFeedbackUsers setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

    }

    public static class GetSessionScanTaskResponseBodyScopePersonal extends TeaModel {
        /**
         * <p>The conversation types. Valid values:</p>
         * <ul>
         * <li>CHAT: regular conversation</li>
         * <li>SKILL: skill conversation</li>
         * <li>AUTOMATION: automation conversation
         * If you leave this field empty, all conversation types are included.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[&quot;CHAT&quot;]</p>
         */
        @NameInMap("conversationTypes")
        public java.util.List<String> conversationTypes;

        /**
         * <p>Specifies whether to enable the personal scope. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The users who provide feedback for thumbs-up and thumbs-down analysis. You can specify up to 200 users. If you leave this field empty, all feedback users are included.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]</p>
         */
        @NameInMap("feedbackUsers")
        public java.util.List<GetSessionScanTaskResponseBodyScopePersonalFeedbackUsers> feedbackUsers;

        /**
         * <p>The initiator identifiers. If you leave this field empty, all initiators are included. This field is disabled for thumbs-up and thumbs-down analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;123&quot;]</p>
         */
        @NameInMap("initiators")
        public java.util.List<String> initiators;

        public static GetSessionScanTaskResponseBodyScopePersonal build(java.util.Map<String, ?> map) throws Exception {
            GetSessionScanTaskResponseBodyScopePersonal self = new GetSessionScanTaskResponseBodyScopePersonal();
            return TeaModel.build(map, self);
        }

        public GetSessionScanTaskResponseBodyScopePersonal setConversationTypes(java.util.List<String> conversationTypes) {
            this.conversationTypes = conversationTypes;
            return this;
        }
        public java.util.List<String> getConversationTypes() {
            return this.conversationTypes;
        }

        public GetSessionScanTaskResponseBodyScopePersonal setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetSessionScanTaskResponseBodyScopePersonal setFeedbackUsers(java.util.List<GetSessionScanTaskResponseBodyScopePersonalFeedbackUsers> feedbackUsers) {
            this.feedbackUsers = feedbackUsers;
            return this;
        }
        public java.util.List<GetSessionScanTaskResponseBodyScopePersonalFeedbackUsers> getFeedbackUsers() {
            return this.feedbackUsers;
        }

        public GetSessionScanTaskResponseBodyScopePersonal setInitiators(java.util.List<String> initiators) {
            this.initiators = initiators;
            return this;
        }
        public java.util.List<String> getInitiators() {
            return this.initiators;
        }

    }

    public static class GetSessionScanTaskResponseBodyScope extends TeaModel {
        /**
         * <p>The workspace session scope. If this parameter is not specified, the workspace scope is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;enabled&quot;:true,&quot;feedbackUsers&quot;:[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]}</p>
         */
        @NameInMap("group")
        public GetSessionScanTaskResponseBodyScopeGroup group;

        /**
         * <p>The personal session scope. If this parameter is not specified, the personal scope is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;enabled&quot;:true,&quot;feedbackUsers&quot;:[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]}</p>
         */
        @NameInMap("personal")
        public GetSessionScanTaskResponseBodyScopePersonal personal;

        public static GetSessionScanTaskResponseBodyScope build(java.util.Map<String, ?> map) throws Exception {
            GetSessionScanTaskResponseBodyScope self = new GetSessionScanTaskResponseBodyScope();
            return TeaModel.build(map, self);
        }

        public GetSessionScanTaskResponseBodyScope setGroup(GetSessionScanTaskResponseBodyScopeGroup group) {
            this.group = group;
            return this;
        }
        public GetSessionScanTaskResponseBodyScopeGroup getGroup() {
            return this.group;
        }

        public GetSessionScanTaskResponseBodyScope setPersonal(GetSessionScanTaskResponseBodyScopePersonal personal) {
            this.personal = personal;
            return this;
        }
        public GetSessionScanTaskResponseBodyScopePersonal getPersonal() {
            return this.personal;
        }

    }

}

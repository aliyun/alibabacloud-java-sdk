// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class UpdateSessionScanTaskRequest extends TeaModel {
    /**
     * <p>The technical names of the positions. If an empty array is passed, all positions are included by default.</p>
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
     * <p>The analysis configuration required for custom analysis. This parameter is disabled for semantic optimization.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;scenario&quot;:&quot;FEEDBACK&quot;,&quot;prompt&quot;:&quot;Summarize the reasons for user thumbs-down&quot;}</p>
     */
    @NameInMap("analysis")
    public UpdateSessionScanTaskRequestAnalysis analysis;

    /**
     * <p>The analysis type. Valid values: SEMANTIC for semantic optimization and CUSTOM_ANALYSIS for custom analysis.</p>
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
     * <p>Specifies whether to confirm the upgrade of the data extraction criteria for historical scans. Default value: false. This feature is enabled only after confirmation.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("confirmScopeChange")
    public Boolean confirmScopeChange;

    /**
     * <p>The ID of the task definition, which is returned by the create or list task operation. The value is a positive integer in text format.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1024</p>
     */
    @NameInMap("definitionId")
    public String definitionId;

    /**
     * <p>The execution mode. Only manual tasks can be updated. Set the value to MANUAL.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>MANUAL</p>
     */
    @NameInMap("executionMode")
    public String executionMode;

    /**
     * <p>The fixed time window required for manual tasks. The interval between the start time and end time must be greater than zero and no more than 30 days.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;start&quot;:&quot;2026-12-12T00:00:00Z&quot;,&quot;end&quot;:&quot;2026-12-13T00:00:00Z&quot;}</p>
     */
    @NameInMap("fixedWindow")
    public UpdateSessionScanTaskRequestFixedWindow fixedWindow;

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
     * <p>The name of the task. The name must be 1 to 30 characters in length after leading and trailing spaces are removed.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Weekly feedback analysis</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The identifier value of the proxy user, which corresponds to the identifier configured in the application credentials, such as winnexo_uid, source_uid, or user attribute code. Specify either this parameter or opsUserId. If both are specified, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>alice</p>
     */
    @NameInMap("opsUserCode")
    public String opsUserCode;

    /**
     * <p>The identifier value of the proxy user, which corresponds to the identifier configured in the application credentials, such as winnexo_uid, source_uid, or user attribute code. Specify either this parameter or opsUserCode. If both are specified, opsUserId takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("opsUserId")
    public String opsUserId;

    /**
     * <p>The session scope. The union of personal and workspace scopes. At least one scope must be enabled.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;personal&quot;:{&quot;enabled&quot;:true,&quot;feedbackUsers&quot;:[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]}}</p>
     */
    @NameInMap("scope")
    public UpdateSessionScanTaskRequestScope scope;

    /**
     * <p>The tenant ID. This is a common parameter. If not specified, the default tenant of the caller is used.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    /**
     * <p>The current version of the task. When updating, pass the version number returned by the most recent query.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("version")
    public Integer version;

    public static UpdateSessionScanTaskRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateSessionScanTaskRequest self = new UpdateSessionScanTaskRequest();
        return TeaModel.build(map, self);
    }

    public UpdateSessionScanTaskRequest setAgents(java.util.List<String> agents) {
        this.agents = agents;
        return this;
    }
    public java.util.List<String> getAgents() {
        return this.agents;
    }

    public UpdateSessionScanTaskRequest setAllPositions(Boolean allPositions) {
        this.allPositions = allPositions;
        return this;
    }
    public Boolean getAllPositions() {
        return this.allPositions;
    }

    public UpdateSessionScanTaskRequest setAnalysis(UpdateSessionScanTaskRequestAnalysis analysis) {
        this.analysis = analysis;
        return this;
    }
    public UpdateSessionScanTaskRequestAnalysis getAnalysis() {
        return this.analysis;
    }

    public UpdateSessionScanTaskRequest setAnalysisType(String analysisType) {
        this.analysisType = analysisType;
        return this;
    }
    public String getAnalysisType() {
        return this.analysisType;
    }

    public UpdateSessionScanTaskRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public UpdateSessionScanTaskRequest setConfirmScopeChange(Boolean confirmScopeChange) {
        this.confirmScopeChange = confirmScopeChange;
        return this;
    }
    public Boolean getConfirmScopeChange() {
        return this.confirmScopeChange;
    }

    public UpdateSessionScanTaskRequest setDefinitionId(String definitionId) {
        this.definitionId = definitionId;
        return this;
    }
    public String getDefinitionId() {
        return this.definitionId;
    }

    public UpdateSessionScanTaskRequest setExecutionMode(String executionMode) {
        this.executionMode = executionMode;
        return this;
    }
    public String getExecutionMode() {
        return this.executionMode;
    }

    public UpdateSessionScanTaskRequest setFixedWindow(UpdateSessionScanTaskRequestFixedWindow fixedWindow) {
        this.fixedWindow = fixedWindow;
        return this;
    }
    public UpdateSessionScanTaskRequestFixedWindow getFixedWindow() {
        return this.fixedWindow;
    }

    public UpdateSessionScanTaskRequest setGraphName(String graphName) {
        this.graphName = graphName;
        return this;
    }
    public String getGraphName() {
        return this.graphName;
    }

    public UpdateSessionScanTaskRequest setIncludeCollaboration(Boolean includeCollaboration) {
        this.includeCollaboration = includeCollaboration;
        return this;
    }
    public Boolean getIncludeCollaboration() {
        return this.includeCollaboration;
    }

    public UpdateSessionScanTaskRequest setMaxRetryCount(Integer maxRetryCount) {
        this.maxRetryCount = maxRetryCount;
        return this;
    }
    public Integer getMaxRetryCount() {
        return this.maxRetryCount;
    }

    public UpdateSessionScanTaskRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateSessionScanTaskRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public UpdateSessionScanTaskRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public UpdateSessionScanTaskRequest setScope(UpdateSessionScanTaskRequestScope scope) {
        this.scope = scope;
        return this;
    }
    public UpdateSessionScanTaskRequestScope getScope() {
        return this.scope;
    }

    public UpdateSessionScanTaskRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

    public UpdateSessionScanTaskRequest setVersion(Integer version) {
        this.version = version;
        return this;
    }
    public Integer getVersion() {
        return this.version;
    }

    public static class UpdateSessionScanTaskRequestAnalysisSegments extends TeaModel {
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
         * <p>The type of the reference segment. Valid values: text for text and skill for skill.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>text</p>
         */
        @NameInMap("type")
        public String type;

        public static UpdateSessionScanTaskRequestAnalysisSegments build(java.util.Map<String, ?> map) throws Exception {
            UpdateSessionScanTaskRequestAnalysisSegments self = new UpdateSessionScanTaskRequestAnalysisSegments();
            return TeaModel.build(map, self);
        }

        public UpdateSessionScanTaskRequestAnalysisSegments setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public UpdateSessionScanTaskRequestAnalysisSegments setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateSessionScanTaskRequestAnalysisSegments setSkillCode(String skillCode) {
            this.skillCode = skillCode;
            return this;
        }
        public String getSkillCode() {
            return this.skillCode;
        }

        public UpdateSessionScanTaskRequestAnalysisSegments setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateSessionScanTaskRequestAnalysis extends TeaModel {
        /**
         * <p>The model tier. Valid values: LIGHT for lightweight, STANDARD for standard (default), and FLAGSHIP for flagship.</p>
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
         * <p>The IDs of the accessible reference files. A maximum of 20 IDs can be specified.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;file-01&quot;]</p>
         */
        @NameInMap("referenceFileIds")
        public java.util.List<String> referenceFileIds;

        /**
         * <p>The analysis scenario. Valid values: GENERAL for general analysis (default), FEEDBACK for thumbs-up and thumbs-down analysis, and CREDIT for actual deduction analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>FEEDBACK</p>
         */
        @NameInMap("scenario")
        public String scenario;

        /**
         * <p>The ordered text and skill reference segments. A maximum of 100 segments can be specified.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;type&quot;:&quot;text&quot;,&quot;content&quot;:&quot;Summarize the reasons by position&quot;}]</p>
         */
        @NameInMap("segments")
        public java.util.List<UpdateSessionScanTaskRequestAnalysisSegments> segments;

        /**
         * <p>The codes of the referenced skills. A maximum of 20 codes can be specified, which must be consistent with the ordered reference segments.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;sales-report&quot;]</p>
         */
        @NameInMap("skillCodes")
        public java.util.List<String> skillCodes;

        /**
         * <p>The code of the skill to be analyzed. This parameter can be specified only for CREDIT analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>sales-report</p>
         */
        @NameInMap("targetSkillCode")
        public String targetSkillCode;

        public static UpdateSessionScanTaskRequestAnalysis build(java.util.Map<String, ?> map) throws Exception {
            UpdateSessionScanTaskRequestAnalysis self = new UpdateSessionScanTaskRequestAnalysis();
            return TeaModel.build(map, self);
        }

        public UpdateSessionScanTaskRequestAnalysis setModelTier(String modelTier) {
            this.modelTier = modelTier;
            return this;
        }
        public String getModelTier() {
            return this.modelTier;
        }

        public UpdateSessionScanTaskRequestAnalysis setPrompt(String prompt) {
            this.prompt = prompt;
            return this;
        }
        public String getPrompt() {
            return this.prompt;
        }

        public UpdateSessionScanTaskRequestAnalysis setReferenceFileIds(java.util.List<String> referenceFileIds) {
            this.referenceFileIds = referenceFileIds;
            return this;
        }
        public java.util.List<String> getReferenceFileIds() {
            return this.referenceFileIds;
        }

        public UpdateSessionScanTaskRequestAnalysis setScenario(String scenario) {
            this.scenario = scenario;
            return this;
        }
        public String getScenario() {
            return this.scenario;
        }

        public UpdateSessionScanTaskRequestAnalysis setSegments(java.util.List<UpdateSessionScanTaskRequestAnalysisSegments> segments) {
            this.segments = segments;
            return this;
        }
        public java.util.List<UpdateSessionScanTaskRequestAnalysisSegments> getSegments() {
            return this.segments;
        }

        public UpdateSessionScanTaskRequestAnalysis setSkillCodes(java.util.List<String> skillCodes) {
            this.skillCodes = skillCodes;
            return this;
        }
        public java.util.List<String> getSkillCodes() {
            return this.skillCodes;
        }

        public UpdateSessionScanTaskRequestAnalysis setTargetSkillCode(String targetSkillCode) {
            this.targetSkillCode = targetSkillCode;
            return this;
        }
        public String getTargetSkillCode() {
            return this.targetSkillCode;
        }

    }

    public static class UpdateSessionScanTaskRequestFixedWindow extends TeaModel {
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

        public static UpdateSessionScanTaskRequestFixedWindow build(java.util.Map<String, ?> map) throws Exception {
            UpdateSessionScanTaskRequestFixedWindow self = new UpdateSessionScanTaskRequestFixedWindow();
            return TeaModel.build(map, self);
        }

        public UpdateSessionScanTaskRequestFixedWindow setEnd(String end) {
            this.end = end;
            return this;
        }
        public String getEnd() {
            return this.end;
        }

        public UpdateSessionScanTaskRequestFixedWindow setStart(String start) {
            this.start = start;
            return this;
        }
        public String getStart() {
            return this.start;
        }

    }

    public static class UpdateSessionScanTaskRequestScopeGroupFeedbackUsers extends TeaModel {
        /**
         * <p>The feedback channel. Valid values: PC for platform users and DINGTALK for DingTalk users.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>PC</p>
         */
        @NameInMap("channel")
        public String channel;

        /**
         * <p>The identifier of the user who provides feedback within the channel.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("userId")
        public String userId;

        public static UpdateSessionScanTaskRequestScopeGroupFeedbackUsers build(java.util.Map<String, ?> map) throws Exception {
            UpdateSessionScanTaskRequestScopeGroupFeedbackUsers self = new UpdateSessionScanTaskRequestScopeGroupFeedbackUsers();
            return TeaModel.build(map, self);
        }

        public UpdateSessionScanTaskRequestScopeGroupFeedbackUsers setChannel(String channel) {
            this.channel = channel;
            return this;
        }
        public String getChannel() {
            return this.channel;
        }

        public UpdateSessionScanTaskRequestScopeGroupFeedbackUsers setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

    }

    public static class UpdateSessionScanTaskRequestScopeGroup extends TeaModel {
        /**
         * <p>The conversation types. Valid values: CHAT for regular conversations, SKILL for skill conversations, and AUTOMATION for automation conversations. If left empty, all types are included.</p>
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
         * <p>The users who provide feedback for thumbs-up and thumbs-down analysis. A maximum of 200 users can be specified. If left empty, all users are included.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]</p>
         */
        @NameInMap("feedbackUsers")
        public java.util.List<UpdateSessionScanTaskRequestScopeGroupFeedbackUsers> feedbackUsers;

        /**
         * <p>The identifiers of the initiators. If left empty, all initiators are included. This parameter is disabled for thumbs-up and thumbs-down analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;123&quot;]</p>
         */
        @NameInMap("initiators")
        public java.util.List<String> initiators;

        public static UpdateSessionScanTaskRequestScopeGroup build(java.util.Map<String, ?> map) throws Exception {
            UpdateSessionScanTaskRequestScopeGroup self = new UpdateSessionScanTaskRequestScopeGroup();
            return TeaModel.build(map, self);
        }

        public UpdateSessionScanTaskRequestScopeGroup setConversationTypes(java.util.List<String> conversationTypes) {
            this.conversationTypes = conversationTypes;
            return this;
        }
        public java.util.List<String> getConversationTypes() {
            return this.conversationTypes;
        }

        public UpdateSessionScanTaskRequestScopeGroup setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public UpdateSessionScanTaskRequestScopeGroup setFeedbackUsers(java.util.List<UpdateSessionScanTaskRequestScopeGroupFeedbackUsers> feedbackUsers) {
            this.feedbackUsers = feedbackUsers;
            return this;
        }
        public java.util.List<UpdateSessionScanTaskRequestScopeGroupFeedbackUsers> getFeedbackUsers() {
            return this.feedbackUsers;
        }

        public UpdateSessionScanTaskRequestScopeGroup setInitiators(java.util.List<String> initiators) {
            this.initiators = initiators;
            return this;
        }
        public java.util.List<String> getInitiators() {
            return this.initiators;
        }

    }

    public static class UpdateSessionScanTaskRequestScopePersonalFeedbackUsers extends TeaModel {
        /**
         * <p>The feedback channel. Valid values: PC for platform users and DINGTALK for DingTalk users.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>PC</p>
         */
        @NameInMap("channel")
        public String channel;

        /**
         * <p>The identifier of the user who provides feedback within the channel.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        @NameInMap("userId")
        public String userId;

        public static UpdateSessionScanTaskRequestScopePersonalFeedbackUsers build(java.util.Map<String, ?> map) throws Exception {
            UpdateSessionScanTaskRequestScopePersonalFeedbackUsers self = new UpdateSessionScanTaskRequestScopePersonalFeedbackUsers();
            return TeaModel.build(map, self);
        }

        public UpdateSessionScanTaskRequestScopePersonalFeedbackUsers setChannel(String channel) {
            this.channel = channel;
            return this;
        }
        public String getChannel() {
            return this.channel;
        }

        public UpdateSessionScanTaskRequestScopePersonalFeedbackUsers setUserId(String userId) {
            this.userId = userId;
            return this;
        }
        public String getUserId() {
            return this.userId;
        }

    }

    public static class UpdateSessionScanTaskRequestScopePersonal extends TeaModel {
        /**
         * <p>The conversation types. Valid values: CHAT for regular conversations, SKILL for skill conversations, and AUTOMATION for automation conversations. If left empty, all types are included.</p>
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
         * <p>The users who provide feedback for thumbs-up and thumbs-down analysis. A maximum of 200 users can be specified. If left empty, all users are included.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]</p>
         */
        @NameInMap("feedbackUsers")
        public java.util.List<UpdateSessionScanTaskRequestScopePersonalFeedbackUsers> feedbackUsers;

        /**
         * <p>The identifiers of the initiators. If left empty, all initiators are included. This parameter is disabled for thumbs-up and thumbs-down analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;123&quot;]</p>
         */
        @NameInMap("initiators")
        public java.util.List<String> initiators;

        public static UpdateSessionScanTaskRequestScopePersonal build(java.util.Map<String, ?> map) throws Exception {
            UpdateSessionScanTaskRequestScopePersonal self = new UpdateSessionScanTaskRequestScopePersonal();
            return TeaModel.build(map, self);
        }

        public UpdateSessionScanTaskRequestScopePersonal setConversationTypes(java.util.List<String> conversationTypes) {
            this.conversationTypes = conversationTypes;
            return this;
        }
        public java.util.List<String> getConversationTypes() {
            return this.conversationTypes;
        }

        public UpdateSessionScanTaskRequestScopePersonal setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public UpdateSessionScanTaskRequestScopePersonal setFeedbackUsers(java.util.List<UpdateSessionScanTaskRequestScopePersonalFeedbackUsers> feedbackUsers) {
            this.feedbackUsers = feedbackUsers;
            return this;
        }
        public java.util.List<UpdateSessionScanTaskRequestScopePersonalFeedbackUsers> getFeedbackUsers() {
            return this.feedbackUsers;
        }

        public UpdateSessionScanTaskRequestScopePersonal setInitiators(java.util.List<String> initiators) {
            this.initiators = initiators;
            return this;
        }
        public java.util.List<String> getInitiators() {
            return this.initiators;
        }

    }

    public static class UpdateSessionScanTaskRequestScope extends TeaModel {
        /**
         * <p>The workspace session scope. If not specified, this scope is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;enabled&quot;:true,&quot;feedbackUsers&quot;:[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]}</p>
         */
        @NameInMap("group")
        public UpdateSessionScanTaskRequestScopeGroup group;

        /**
         * <p>The personal session scope. If not specified, this scope is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;enabled&quot;:true,&quot;feedbackUsers&quot;:[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]}</p>
         */
        @NameInMap("personal")
        public UpdateSessionScanTaskRequestScopePersonal personal;

        public static UpdateSessionScanTaskRequestScope build(java.util.Map<String, ?> map) throws Exception {
            UpdateSessionScanTaskRequestScope self = new UpdateSessionScanTaskRequestScope();
            return TeaModel.build(map, self);
        }

        public UpdateSessionScanTaskRequestScope setGroup(UpdateSessionScanTaskRequestScopeGroup group) {
            this.group = group;
            return this;
        }
        public UpdateSessionScanTaskRequestScopeGroup getGroup() {
            return this.group;
        }

        public UpdateSessionScanTaskRequestScope setPersonal(UpdateSessionScanTaskRequestScopePersonal personal) {
            this.personal = personal;
            return this;
        }
        public UpdateSessionScanTaskRequestScopePersonal getPersonal() {
            return this.personal;
        }

    }

}

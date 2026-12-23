// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class CreateSessionScanTaskShrinkRequest extends TeaModel {
    /**
     * <p>The technical names of the positions. An empty array indicates no restrictions on positions.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;sales&quot;]</p>
     */
    @NameInMap("agents")
    public String agentsShrink;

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
    public String analysisShrink;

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
    public String fixedWindowShrink;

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
    public String scheduleShrink;

    /**
     * <p>The session scope. The union of personal and workspace scopes. At least one scope must be enabled.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;personal&quot;:{&quot;enabled&quot;:true,&quot;feedbackUsers&quot;:[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]}}</p>
     */
    @NameInMap("scope")
    public String scopeShrink;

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

    public static CreateSessionScanTaskShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateSessionScanTaskShrinkRequest self = new CreateSessionScanTaskShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateSessionScanTaskShrinkRequest setAgentsShrink(String agentsShrink) {
        this.agentsShrink = agentsShrink;
        return this;
    }
    public String getAgentsShrink() {
        return this.agentsShrink;
    }

    public CreateSessionScanTaskShrinkRequest setAllPositions(Boolean allPositions) {
        this.allPositions = allPositions;
        return this;
    }
    public Boolean getAllPositions() {
        return this.allPositions;
    }

    public CreateSessionScanTaskShrinkRequest setAnalysisShrink(String analysisShrink) {
        this.analysisShrink = analysisShrink;
        return this;
    }
    public String getAnalysisShrink() {
        return this.analysisShrink;
    }

    public CreateSessionScanTaskShrinkRequest setAnalysisType(String analysisType) {
        this.analysisType = analysisType;
        return this;
    }
    public String getAnalysisType() {
        return this.analysisType;
    }

    public CreateSessionScanTaskShrinkRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public CreateSessionScanTaskShrinkRequest setExecutionMode(String executionMode) {
        this.executionMode = executionMode;
        return this;
    }
    public String getExecutionMode() {
        return this.executionMode;
    }

    public CreateSessionScanTaskShrinkRequest setFixedWindowShrink(String fixedWindowShrink) {
        this.fixedWindowShrink = fixedWindowShrink;
        return this;
    }
    public String getFixedWindowShrink() {
        return this.fixedWindowShrink;
    }

    public CreateSessionScanTaskShrinkRequest setGraphName(String graphName) {
        this.graphName = graphName;
        return this;
    }
    public String getGraphName() {
        return this.graphName;
    }

    public CreateSessionScanTaskShrinkRequest setIncludeCollaboration(Boolean includeCollaboration) {
        this.includeCollaboration = includeCollaboration;
        return this;
    }
    public Boolean getIncludeCollaboration() {
        return this.includeCollaboration;
    }

    public CreateSessionScanTaskShrinkRequest setMaxRetryCount(Integer maxRetryCount) {
        this.maxRetryCount = maxRetryCount;
        return this;
    }
    public Integer getMaxRetryCount() {
        return this.maxRetryCount;
    }

    public CreateSessionScanTaskShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateSessionScanTaskShrinkRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public CreateSessionScanTaskShrinkRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public CreateSessionScanTaskShrinkRequest setRequestKey(String requestKey) {
        this.requestKey = requestKey;
        return this;
    }
    public String getRequestKey() {
        return this.requestKey;
    }

    public CreateSessionScanTaskShrinkRequest setScheduleShrink(String scheduleShrink) {
        this.scheduleShrink = scheduleShrink;
        return this;
    }
    public String getScheduleShrink() {
        return this.scheduleShrink;
    }

    public CreateSessionScanTaskShrinkRequest setScopeShrink(String scopeShrink) {
        this.scopeShrink = scopeShrink;
        return this;
    }
    public String getScopeShrink() {
        return this.scopeShrink;
    }

    public CreateSessionScanTaskShrinkRequest setStartImmediately(Boolean startImmediately) {
        this.startImmediately = startImmediately;
        return this;
    }
    public Boolean getStartImmediately() {
        return this.startImmediately;
    }

    public CreateSessionScanTaskShrinkRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}

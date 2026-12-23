// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class UpdateSessionScanTaskShrinkRequest extends TeaModel {
    /**
     * <p>The technical names of the positions. If an empty array is passed, all positions are included by default.</p>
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
     * <p>The analysis configuration required for custom analysis. This parameter is disabled for semantic optimization.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;scenario&quot;:&quot;FEEDBACK&quot;,&quot;prompt&quot;:&quot;Summarize the reasons for user thumbs-down&quot;}</p>
     */
    @NameInMap("analysis")
    public String analysisShrink;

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
    public String scopeShrink;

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

    public static UpdateSessionScanTaskShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateSessionScanTaskShrinkRequest self = new UpdateSessionScanTaskShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateSessionScanTaskShrinkRequest setAgentsShrink(String agentsShrink) {
        this.agentsShrink = agentsShrink;
        return this;
    }
    public String getAgentsShrink() {
        return this.agentsShrink;
    }

    public UpdateSessionScanTaskShrinkRequest setAllPositions(Boolean allPositions) {
        this.allPositions = allPositions;
        return this;
    }
    public Boolean getAllPositions() {
        return this.allPositions;
    }

    public UpdateSessionScanTaskShrinkRequest setAnalysisShrink(String analysisShrink) {
        this.analysisShrink = analysisShrink;
        return this;
    }
    public String getAnalysisShrink() {
        return this.analysisShrink;
    }

    public UpdateSessionScanTaskShrinkRequest setAnalysisType(String analysisType) {
        this.analysisType = analysisType;
        return this;
    }
    public String getAnalysisType() {
        return this.analysisType;
    }

    public UpdateSessionScanTaskShrinkRequest setAppToken(String appToken) {
        this.appToken = appToken;
        return this;
    }
    public String getAppToken() {
        return this.appToken;
    }

    public UpdateSessionScanTaskShrinkRequest setConfirmScopeChange(Boolean confirmScopeChange) {
        this.confirmScopeChange = confirmScopeChange;
        return this;
    }
    public Boolean getConfirmScopeChange() {
        return this.confirmScopeChange;
    }

    public UpdateSessionScanTaskShrinkRequest setDefinitionId(String definitionId) {
        this.definitionId = definitionId;
        return this;
    }
    public String getDefinitionId() {
        return this.definitionId;
    }

    public UpdateSessionScanTaskShrinkRequest setExecutionMode(String executionMode) {
        this.executionMode = executionMode;
        return this;
    }
    public String getExecutionMode() {
        return this.executionMode;
    }

    public UpdateSessionScanTaskShrinkRequest setFixedWindowShrink(String fixedWindowShrink) {
        this.fixedWindowShrink = fixedWindowShrink;
        return this;
    }
    public String getFixedWindowShrink() {
        return this.fixedWindowShrink;
    }

    public UpdateSessionScanTaskShrinkRequest setGraphName(String graphName) {
        this.graphName = graphName;
        return this;
    }
    public String getGraphName() {
        return this.graphName;
    }

    public UpdateSessionScanTaskShrinkRequest setIncludeCollaboration(Boolean includeCollaboration) {
        this.includeCollaboration = includeCollaboration;
        return this;
    }
    public Boolean getIncludeCollaboration() {
        return this.includeCollaboration;
    }

    public UpdateSessionScanTaskShrinkRequest setMaxRetryCount(Integer maxRetryCount) {
        this.maxRetryCount = maxRetryCount;
        return this;
    }
    public Integer getMaxRetryCount() {
        return this.maxRetryCount;
    }

    public UpdateSessionScanTaskShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdateSessionScanTaskShrinkRequest setOpsUserCode(String opsUserCode) {
        this.opsUserCode = opsUserCode;
        return this;
    }
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    public UpdateSessionScanTaskShrinkRequest setOpsUserId(String opsUserId) {
        this.opsUserId = opsUserId;
        return this;
    }
    public String getOpsUserId() {
        return this.opsUserId;
    }

    public UpdateSessionScanTaskShrinkRequest setScopeShrink(String scopeShrink) {
        this.scopeShrink = scopeShrink;
        return this;
    }
    public String getScopeShrink() {
        return this.scopeShrink;
    }

    public UpdateSessionScanTaskShrinkRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

    public UpdateSessionScanTaskShrinkRequest setVersion(Integer version) {
        this.version = version;
        return this;
    }
    public Integer getVersion() {
        return this.version;
    }

}

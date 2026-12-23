// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class GetSessionScanExecutionResponseBody extends TeaModel {
    /**
     * <p>The analysis type. Valid values: SEMANTIC (semantic optimization) and CUSTOM_ANALYSIS (custom analysis).</p>
     * 
     * <strong>example:</strong>
     * <p>CUSTOM_ANALYSIS</p>
     */
    @NameInMap("analysisType")
    public String analysisType;

    /**
     * <p>The identifier of the reason why the operation cannot be executed. This parameter is empty if the operation can be executed.</p>
     * 
     * <strong>example:</strong>
     * <p>ANALYSIS_RESULT_NOT_READY</p>
     */
    @NameInMap("blockedReason")
    public String blockedReason;

    /**
     * <p>Specifies whether the current execution allows a new round of follow-up questions. This value is always false for semantic optimization.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("canContinue")
    public Boolean canContinue;

    /**
     * <p>The business status code. A value of 200 indicates success. A backend error code such as ERR.* or InvalidParameter.* indicates failure.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The count unit. Valid values: TURN (Q&amp;A turn) and CONVERSATION (conversation).</p>
     * 
     * <strong>example:</strong>
     * <p>TURN</p>
     */
    @NameInMap("countUnit")
    public String countUnit;

    /**
     * <p>The time when the record was created. The time is displayed in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-14T01:00:00Z</p>
     */
    @NameInMap("createdAt")
    public String createdAt;

    /**
     * <p>The task definition ID, which is returned by the create operation or the task list. The value is a positive integer in text format.</p>
     * 
     * <strong>example:</strong>
     * <p>1024</p>
     */
    @NameInMap("definitionId")
    public String definitionId;

    /**
     * <p>The task definition version used for the current execution.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("definitionVersion")
    public Integer definitionVersion;

    /**
     * <p>The scheduling and delivery status. The status changes asynchronously after the request is accepted.</p>
     * 
     * <strong>example:</strong>
     * <p>SUBMITTED</p>
     */
    @NameInMap("dispatchStatus")
    public String dispatchStatus;

    /**
     * <p>The execution end time. The time is displayed in UTC. This parameter is empty if the execution has not ended.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-14T01:01:00Z</p>
     */
    @NameInMap("endedAt")
    public String endedAt;

    /**
     * <p>The execution mode. Valid values: MANUAL (manual) and SCHEDULED (scheduled).</p>
     * 
     * <strong>example:</strong>
     * <p>MANUAL</p>
     */
    @NameInMap("executionMode")
    public String executionMode;

    /**
     * <p>The public failure reason. This parameter is empty if the execution is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Analysis materials are unavailable</p>
     */
    @NameInMap("failureReason")
    public String failureReason;

    /**
     * <p>The error description. This parameter is empty if the request is successful.</p>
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
     * <p>The current processing phase of the scan.</p>
     * 
     * <strong>example:</strong>
     * <p>ANALYSIS</p>
     */
    @NameInMap("progressPhase")
    public String progressPhase;

    /**
     * <p>The request tracking ID.</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The artifact type. Valid values: NONE (no artifact), SEMANTIC_SUGGESTIONS (suggestions), and ANALYSIS_CONVERSATION (analysis conversation).</p>
     * 
     * <strong>example:</strong>
     * <p>ANALYSIS_CONVERSATION</p>
     */
    @NameInMap("resultType")
    public String resultType;

    /**
     * <p>The description of the scan coverage and skipped records.</p>
     * 
     * <strong>example:</strong>
     * <p>Skipped 1 unassociated Q&amp;A turn</p>
     */
    @NameInMap("scanNotice")
    public String scanNotice;

    /**
     * <p>The number of scanned records. For the unit, see countUnit.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("scannedCount")
    public Integer scannedCount;

    /**
     * <p>The analysis scenario. Valid values: GENERAL (general analysis, default), FEEDBACK (upvote and downvote analysis), and CREDIT (actual deduction analysis).</p>
     * 
     * <strong>example:</strong>
     * <p>FEEDBACK</p>
     */
    @NameInMap("scenario")
    public String scenario;

    /**
     * <p>The actual start time. The time is displayed in UTC. This parameter is empty if the execution has not started.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-14T01:00:01Z</p>
     */
    @NameInMap("startedAt")
    public String startedAt;

    /**
     * <p>The scan status. Valid values: QUEUED (queued), RUNNING (running), SUCCESS (successful), FAILED (failed), and CANCELLED (canceled).</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The execution ID of a scan, which is returned by the run operation or the execution record list.</p>
     * 
     * <strong>example:</strong>
     * <p>SCAN-20261214-0123456789ab</p>
     */
    @NameInMap("taskKey")
    public String taskKey;

    /**
     * <p>The target number of records for the current scan. This parameter is empty if the number is unknown.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("totalCount")
    public Integer totalCount;

    /**
     * <p>The trigger source of the current execution.</p>
     * 
     * <strong>example:</strong>
     * <p>MANUAL_START</p>
     */
    @NameInMap("triggerType")
    public String triggerType;

    /**
     * <p>The end time of the current scan window, exclusive. The time is displayed in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-13T00:00:00Z</p>
     */
    @NameInMap("windowEnd")
    public String windowEnd;

    /**
     * <p>The start time of the current scan window, inclusive. The time is displayed in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-12T00:00:00Z</p>
     */
    @NameInMap("windowStart")
    public String windowStart;

    public static GetSessionScanExecutionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSessionScanExecutionResponseBody self = new GetSessionScanExecutionResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSessionScanExecutionResponseBody setAnalysisType(String analysisType) {
        this.analysisType = analysisType;
        return this;
    }
    public String getAnalysisType() {
        return this.analysisType;
    }

    public GetSessionScanExecutionResponseBody setBlockedReason(String blockedReason) {
        this.blockedReason = blockedReason;
        return this;
    }
    public String getBlockedReason() {
        return this.blockedReason;
    }

    public GetSessionScanExecutionResponseBody setCanContinue(Boolean canContinue) {
        this.canContinue = canContinue;
        return this;
    }
    public Boolean getCanContinue() {
        return this.canContinue;
    }

    public GetSessionScanExecutionResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetSessionScanExecutionResponseBody setCountUnit(String countUnit) {
        this.countUnit = countUnit;
        return this;
    }
    public String getCountUnit() {
        return this.countUnit;
    }

    public GetSessionScanExecutionResponseBody setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public String getCreatedAt() {
        return this.createdAt;
    }

    public GetSessionScanExecutionResponseBody setDefinitionId(String definitionId) {
        this.definitionId = definitionId;
        return this;
    }
    public String getDefinitionId() {
        return this.definitionId;
    }

    public GetSessionScanExecutionResponseBody setDefinitionVersion(Integer definitionVersion) {
        this.definitionVersion = definitionVersion;
        return this;
    }
    public Integer getDefinitionVersion() {
        return this.definitionVersion;
    }

    public GetSessionScanExecutionResponseBody setDispatchStatus(String dispatchStatus) {
        this.dispatchStatus = dispatchStatus;
        return this;
    }
    public String getDispatchStatus() {
        return this.dispatchStatus;
    }

    public GetSessionScanExecutionResponseBody setEndedAt(String endedAt) {
        this.endedAt = endedAt;
        return this;
    }
    public String getEndedAt() {
        return this.endedAt;
    }

    public GetSessionScanExecutionResponseBody setExecutionMode(String executionMode) {
        this.executionMode = executionMode;
        return this;
    }
    public String getExecutionMode() {
        return this.executionMode;
    }

    public GetSessionScanExecutionResponseBody setFailureReason(String failureReason) {
        this.failureReason = failureReason;
        return this;
    }
    public String getFailureReason() {
        return this.failureReason;
    }

    public GetSessionScanExecutionResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetSessionScanExecutionResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public GetSessionScanExecutionResponseBody setProgressPhase(String progressPhase) {
        this.progressPhase = progressPhase;
        return this;
    }
    public String getProgressPhase() {
        return this.progressPhase;
    }

    public GetSessionScanExecutionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetSessionScanExecutionResponseBody setResultType(String resultType) {
        this.resultType = resultType;
        return this;
    }
    public String getResultType() {
        return this.resultType;
    }

    public GetSessionScanExecutionResponseBody setScanNotice(String scanNotice) {
        this.scanNotice = scanNotice;
        return this;
    }
    public String getScanNotice() {
        return this.scanNotice;
    }

    public GetSessionScanExecutionResponseBody setScannedCount(Integer scannedCount) {
        this.scannedCount = scannedCount;
        return this;
    }
    public Integer getScannedCount() {
        return this.scannedCount;
    }

    public GetSessionScanExecutionResponseBody setScenario(String scenario) {
        this.scenario = scenario;
        return this;
    }
    public String getScenario() {
        return this.scenario;
    }

    public GetSessionScanExecutionResponseBody setStartedAt(String startedAt) {
        this.startedAt = startedAt;
        return this;
    }
    public String getStartedAt() {
        return this.startedAt;
    }

    public GetSessionScanExecutionResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public GetSessionScanExecutionResponseBody setTaskKey(String taskKey) {
        this.taskKey = taskKey;
        return this;
    }
    public String getTaskKey() {
        return this.taskKey;
    }

    public GetSessionScanExecutionResponseBody setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public GetSessionScanExecutionResponseBody setTriggerType(String triggerType) {
        this.triggerType = triggerType;
        return this;
    }
    public String getTriggerType() {
        return this.triggerType;
    }

    public GetSessionScanExecutionResponseBody setWindowEnd(String windowEnd) {
        this.windowEnd = windowEnd;
        return this;
    }
    public String getWindowEnd() {
        return this.windowEnd;
    }

    public GetSessionScanExecutionResponseBody setWindowStart(String windowStart) {
        this.windowStart = windowStart;
        return this;
    }
    public String getWindowStart() {
        return this.windowStart;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class AlertTargetConflictDetection extends TeaModel {
    /**
     * <p>The time when the detection succeeded or failed, in ISO 8601 format with time zone. This field is empty while the detection is running.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-17T17:02:07+08:00</p>
     */
    @NameInMap("completedAt")
    public String completedAt;

    /**
     * <p>The opaque identifier of the most recent detection. This is not a credential for querying arbitrary historical tasks.</p>
     * 
     * <strong>example:</strong>
     * <p>det-20261117-0001</p>
     */
    @NameInMap("detectionId")
    public String detectionId;

    /**
     * <p>The number of evaluations. The same identity can be evaluated multiple times, so this value does not equal the final number of deduplicated objects.</p>
     * 
     * <strong>example:</strong>
     * <p>256</p>
     */
    @NameInMap("evaluatedCount")
    public Long evaluatedCount;

    /**
     * <p>The sanitized failure description. When a failure occurs, a security code and a general description are returned. This does not include SQL statements, raw configurations, credentials, or parsed causes. This field can be empty for other states.</p>
     * 
     * <strong>if can be null:</strong>
     * <p>true</p>
     */
    @NameInMap("failure")
    public AlertTargetConflictFailure failure;

    /**
     * <p>The detection phase. Valid values:</p>
     * <ul>
     * <li>READ_AND_COMPARE: Read and compare.</li>
     * <li>FINALIZE: Freeze results and summarize.</li>
     * <li>PUBLISH: Atomic publishing.
     * This field can be empty when the detection is queued.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PUBLISH</p>
     */
    @NameInMap("phase")
    public String phase;

    /**
     * <p>The progress count of processed source rows. This is not the total number of independent objects and cannot be used to calculate an exact percentage.</p>
     * 
     * <strong>example:</strong>
     * <p>128</p>
     */
    @NameInMap("processedRows")
    public Long processedRows;

    /**
     * <p>The time when the detection was persistently accepted, in ISO 8601 format with time zone. This does not indicate that reading has started.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-17T17:00:02+08:00</p>
     */
    @NameInMap("queuedAt")
    public String queuedAt;

    /**
     * <p>The time when reading was completed, in ISO 8601 format with time zone. This field is empty if reading is not completed.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-17T17:02:07+08:00</p>
     */
    @NameInMap("readCompletedAt")
    public String readCompletedAt;

    /**
     * <p>The time when reading started, in ISO 8601 format with time zone. This is not the account-wide consistency snapshot time.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-17T17:00:02+08:00</p>
     */
    @NameInMap("readStartedAt")
    public String readStartedAt;

    /**
     * <p>The time when the detection started, in ISO 8601 format with time zone. This field is empty if the detection has not started.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-17T17:00:02+08:00</p>
     */
    @NameInMap("startedAt")
    public String startedAt;

    /**
     * <p>The detection status. Valid values:</p>
     * <ul>
     * <li>QUEUED: Persistently accepted.</li>
     * <li>RUNNING: Detection in progress.</li>
     * <li>SUCCESS: Full detection and successful publishing. This does not indicate the absence of conflicts.</li>
     * <li>FAILED: Detection failed. The previous successful result remains unchanged.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("state")
    public String state;

    public static AlertTargetConflictDetection build(java.util.Map<String, ?> map) throws Exception {
        AlertTargetConflictDetection self = new AlertTargetConflictDetection();
        return TeaModel.build(map, self);
    }

    public AlertTargetConflictDetection setCompletedAt(String completedAt) {
        this.completedAt = completedAt;
        return this;
    }
    public String getCompletedAt() {
        return this.completedAt;
    }

    public AlertTargetConflictDetection setDetectionId(String detectionId) {
        this.detectionId = detectionId;
        return this;
    }
    public String getDetectionId() {
        return this.detectionId;
    }

    public AlertTargetConflictDetection setEvaluatedCount(Long evaluatedCount) {
        this.evaluatedCount = evaluatedCount;
        return this;
    }
    public Long getEvaluatedCount() {
        return this.evaluatedCount;
    }

    public AlertTargetConflictDetection setFailure(AlertTargetConflictFailure failure) {
        this.failure = failure;
        return this;
    }
    public AlertTargetConflictFailure getFailure() {
        return this.failure;
    }

    public AlertTargetConflictDetection setPhase(String phase) {
        this.phase = phase;
        return this;
    }
    public String getPhase() {
        return this.phase;
    }

    public AlertTargetConflictDetection setProcessedRows(Long processedRows) {
        this.processedRows = processedRows;
        return this;
    }
    public Long getProcessedRows() {
        return this.processedRows;
    }

    public AlertTargetConflictDetection setQueuedAt(String queuedAt) {
        this.queuedAt = queuedAt;
        return this;
    }
    public String getQueuedAt() {
        return this.queuedAt;
    }

    public AlertTargetConflictDetection setReadCompletedAt(String readCompletedAt) {
        this.readCompletedAt = readCompletedAt;
        return this;
    }
    public String getReadCompletedAt() {
        return this.readCompletedAt;
    }

    public AlertTargetConflictDetection setReadStartedAt(String readStartedAt) {
        this.readStartedAt = readStartedAt;
        return this;
    }
    public String getReadStartedAt() {
        return this.readStartedAt;
    }

    public AlertTargetConflictDetection setStartedAt(String startedAt) {
        this.startedAt = startedAt;
        return this;
    }
    public String getStartedAt() {
        return this.startedAt;
    }

    public AlertTargetConflictDetection setState(String state) {
        this.state = state;
        return this;
    }
    public String getState() {
        return this.state;
    }

}

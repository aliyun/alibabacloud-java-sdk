// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class JobStatus extends TeaModel {
    /**
     * <p>The current status of the instance. Valid values:</p>
     * <ul>
     * <li>STARTING: Starting.</li>
     * <li>RUNNING: Running.</li>
     * <li>CANCELLING: Stopping.</li>
     * <li>FAILED: Failed.</li>
     * <li>CANCELLED: Stopped.</li>
     * <li>FINISHED: Completed.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>RUNNING</p>
     */
    @NameInMap("currentJobStatus")
    public String currentJobStatus;

    /**
     * <p>The instance failure information. This data structure has a value when the job status is FAILED.</p>
     */
    @NameInMap("failure")
    public JobFailure failure;

    /**
     * <p>The health score. The value ranges from 0 to 100 when it is not empty.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("healthScore")
    public Integer healthScore;

    /**
     * <p>The risk level.</p>
     * 
     * <strong>example:</strong>
     * <p>RISK_LEVEL_LOW</p>
     */
    @NameInMap("riskLevel")
    public String riskLevel;

    /**
     * <p>The instance running information. This data structure has a value when the job status is RUNNING.</p>
     */
    @NameInMap("running")
    public JobStatusRunning running;

    public static JobStatus build(java.util.Map<String, ?> map) throws Exception {
        JobStatus self = new JobStatus();
        return TeaModel.build(map, self);
    }

    public JobStatus setCurrentJobStatus(String currentJobStatus) {
        this.currentJobStatus = currentJobStatus;
        return this;
    }
    public String getCurrentJobStatus() {
        return this.currentJobStatus;
    }

    public JobStatus setFailure(JobFailure failure) {
        this.failure = failure;
        return this;
    }
    public JobFailure getFailure() {
        return this.failure;
    }

    public JobStatus setHealthScore(Integer healthScore) {
        this.healthScore = healthScore;
        return this;
    }
    public Integer getHealthScore() {
        return this.healthScore;
    }

    public JobStatus setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
        return this;
    }
    public String getRiskLevel() {
        return this.riskLevel;
    }

    public JobStatus setRunning(JobStatusRunning running) {
        this.running = running;
        return this;
    }
    public JobStatusRunning getRunning() {
        return this.running;
    }

}

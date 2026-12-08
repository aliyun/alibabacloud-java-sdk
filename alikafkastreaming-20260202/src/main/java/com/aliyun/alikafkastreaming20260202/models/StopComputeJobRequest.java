// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alikafkastreaming20260202.models;

import com.aliyun.tea.*;

public class StopComputeJobRequest extends TeaModel {
    /**
     * <p>The ID of the computing instance, excluding the region name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>alikafka_streaming-cn-pe333xxxxxx</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The name of the computing job.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>order_enrichment</p>
     */
    @NameInMap("JobName")
    public String jobName;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The job stop strategy. Default value: <code>CANCEL</code> if omitted.</p>
     * <ul>
     * <li><code>CANCEL</code>: Stops the job directly and skips the current savepoint.</li>
     * <li><code>STOP_WITH_SAVEPOINT</code>: Creates a savepoint and then stops the job.</li>
     * <li><code>STOP_WITH_DRAIN</code>: Stops the job in drain mode and creates a savepoint, triggering the output of event time windows.</li>
     * </ul>
     * <p>Strategies with savepoints apply only to running production jobs.</p>
     * 
     * <strong>example:</strong>
     * <p>STOP_WITH_SAVEPOINT</p>
     */
    @NameInMap("StopStrategy")
    public String stopStrategy;

    public static StopComputeJobRequest build(java.util.Map<String, ?> map) throws Exception {
        StopComputeJobRequest self = new StopComputeJobRequest();
        return TeaModel.build(map, self);
    }

    public StopComputeJobRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public StopComputeJobRequest setJobName(String jobName) {
        this.jobName = jobName;
        return this;
    }
    public String getJobName() {
        return this.jobName;
    }

    public StopComputeJobRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public StopComputeJobRequest setStopStrategy(String stopStrategy) {
        this.stopStrategy = stopStrategy;
        return this;
    }
    public String getStopStrategy() {
        return this.stopStrategy;
    }

}

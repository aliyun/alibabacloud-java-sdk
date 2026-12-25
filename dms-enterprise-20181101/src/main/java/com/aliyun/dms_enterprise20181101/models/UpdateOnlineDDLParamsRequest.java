// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class UpdateOnlineDDLParamsRequest extends TeaModel {
    /**
     * <p>The cleanup strategy for the original table after table cutover is completed. Valid values:</p>
     * <ul>
     * <li>DROP: Automatically deletes the invalidated original table.</li>
     * <li>MOVE: Moves the invalidated original table to the test database for manual cleanup.</li>
     * <li>NOTHING: Retains the invalidated original table in the original database for manual cleanup.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>DROP</p>
     */
    @NameInMap("CleanStrategy")
    public String cleanStrategy;

    /**
     * <p>The full copy strategy. Valid values:</p>
     * <ul>
     * <li>AUTO: DMS dynamically adjusts the single copy size based on database performance. Do not specify CopyChunkSize at the same time.</li>
     * <li>RUNNING: Copies data at a specified fixed size. You must specify CopyChunkSize at the same time.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>RUNNING</p>
     */
    @NameInMap("CopyChunkMode")
    public String copyChunkMode;

    /**
     * <p>The number of rows for a single full copy. Pass this parameter as a string of an integer. Valid values: 1 to 60000. Set this parameter only when CopyChunkMode is set to RUNNING, and you must specify this parameter together with CopyChunkMode. A larger number of rows per copy usually shortens the full copy time but has a greater impact on your business.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("CopyChunkSize")
    public String copyChunkSize;

    /**
     * <p>The number of retries when table cutover fails. Pass this parameter as a string of an integer. Valid values: 1 to 30.</p>
     * 
     * <strong>example:</strong>
     * <p>3</p>
     */
    @NameInMap("CutoverFailRetryTimes")
    public String cutoverFailRetryTimes;

    /**
     * <p>The lock timeout period during table cutover, in seconds. Pass this parameter as a string of an integer. Valid values: 1 to 30.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("CutoverLockTimeSeconds")
    public String cutoverLockTimeSeconds;

    /**
     * <p>The end time of the table cutover time window, in the HH:mm:ss format. You must specify this parameter together with CutoverWindowStartTime. The end time must be later than the start time by at least 30 minutes. Cross-day windows are not supported.</p>
     * 
     * <strong>example:</strong>
     * <p>13:00:00</p>
     */
    @NameInMap("CutoverWindowEndTime")
    public String cutoverWindowEndTime;

    /**
     * <p>The start time of the table cutover time window, in the HH:mm:ss format. You must specify this parameter together with CutoverWindowEndTime. The end time must be later than the start time by at least 30 minutes. Cross-day windows are not supported. After the task meets the cutover conditions, the cutover is performed only within the specified window.</p>
     * 
     * <strong>example:</strong>
     * <p>12:00:00</p>
     */
    @NameInMap("CutoverWindowStartTime")
    public String cutoverWindowStartTime;

    /**
     * <p>The task details ID of the lock-free structure change SQL statement. Pass this parameter as a numeric string. You can call ListDBTaskSQLJobDetail to obtain this parameter. This parameter is the same as the JobDetailId in GetOnlineDDLProgress.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>15***</p>
     */
    @NameInMap("JobDetailId")
    public String jobDetailId;

    /**
     * <p>The DMS tenant ID. You can view the tenant information by clicking the avatar in the upper-right corner of the DMS console. If this parameter is not specified, the default tenant to which the current caller belongs is used.</p>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    public static UpdateOnlineDDLParamsRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateOnlineDDLParamsRequest self = new UpdateOnlineDDLParamsRequest();
        return TeaModel.build(map, self);
    }

    public UpdateOnlineDDLParamsRequest setCleanStrategy(String cleanStrategy) {
        this.cleanStrategy = cleanStrategy;
        return this;
    }
    public String getCleanStrategy() {
        return this.cleanStrategy;
    }

    public UpdateOnlineDDLParamsRequest setCopyChunkMode(String copyChunkMode) {
        this.copyChunkMode = copyChunkMode;
        return this;
    }
    public String getCopyChunkMode() {
        return this.copyChunkMode;
    }

    public UpdateOnlineDDLParamsRequest setCopyChunkSize(String copyChunkSize) {
        this.copyChunkSize = copyChunkSize;
        return this;
    }
    public String getCopyChunkSize() {
        return this.copyChunkSize;
    }

    public UpdateOnlineDDLParamsRequest setCutoverFailRetryTimes(String cutoverFailRetryTimes) {
        this.cutoverFailRetryTimes = cutoverFailRetryTimes;
        return this;
    }
    public String getCutoverFailRetryTimes() {
        return this.cutoverFailRetryTimes;
    }

    public UpdateOnlineDDLParamsRequest setCutoverLockTimeSeconds(String cutoverLockTimeSeconds) {
        this.cutoverLockTimeSeconds = cutoverLockTimeSeconds;
        return this;
    }
    public String getCutoverLockTimeSeconds() {
        return this.cutoverLockTimeSeconds;
    }

    public UpdateOnlineDDLParamsRequest setCutoverWindowEndTime(String cutoverWindowEndTime) {
        this.cutoverWindowEndTime = cutoverWindowEndTime;
        return this;
    }
    public String getCutoverWindowEndTime() {
        return this.cutoverWindowEndTime;
    }

    public UpdateOnlineDDLParamsRequest setCutoverWindowStartTime(String cutoverWindowStartTime) {
        this.cutoverWindowStartTime = cutoverWindowStartTime;
        return this;
    }
    public String getCutoverWindowStartTime() {
        return this.cutoverWindowStartTime;
    }

    public UpdateOnlineDDLParamsRequest setJobDetailId(String jobDetailId) {
        this.jobDetailId = jobDetailId;
        return this;
    }
    public String getJobDetailId() {
        return this.jobDetailId;
    }

    public UpdateOnlineDDLParamsRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

}

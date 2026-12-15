// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class GetGpuClusterListAlarmRecordRequest extends TeaModel {
    /**
     * <p>The cluster to query, such as cluster1. To query multiple clusters, separate the cluster IDs with commas, such as cluster1,cluster2,cluster3.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;cluster1&quot;</p>
     */
    @NameInMap("alarmCluster")
    public String alarmCluster;

    /**
     * <p>Filters anomalies by instance ID or container.</p>
     * 
     * <strong>example:</strong>
     * <p>instance id</p>
     */
    @NameInMap("alarmExtInfo")
    public String alarmExtInfo;

    /**
     * <p>The task to query, such as task1. To query multiple tasks, separate the task IDs with commas, such as task1,task2,task3.</p>
     * 
     * <strong>example:</strong>
     * <p>task id</p>
     */
    @NameInMap("alarmTask")
    public String alarmTask;

    /**
     * <p>The specific time to query, such as 2025-08-22 18:16:25. To query a time range, use the start,end format, such as 2025-08-22 18:16:25,2025-08-23 18:16:25.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;2025-08-22 18:16:25,2025-08-23 18:16:25&quot;</p>
     */
    @NameInMap("alarmTime")
    public String alarmTime;

    /**
     * <p>The anomaly type used to filter results, such as GPU memory out-of-bounds access or task hang.</p>
     * 
     * <strong>example:</strong>
     * <p>cuda error</p>
     */
    @NameInMap("alarmType")
    public String alarmType;

    /**
     * <p>The current page number for pagination.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("current")
    public Long current;

    /**
     * <p>The number of entries per page for pagination.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("pageSize")
    public Long pageSize;

    /**
     * <p>The task status used to filter results, such as blocking, running, exited, and restart.</p>
     * 
     * <strong>example:</strong>
     * <p>Running</p>
     */
    @NameInMap("status")
    public String status;

    public static GetGpuClusterListAlarmRecordRequest build(java.util.Map<String, ?> map) throws Exception {
        GetGpuClusterListAlarmRecordRequest self = new GetGpuClusterListAlarmRecordRequest();
        return TeaModel.build(map, self);
    }

    public GetGpuClusterListAlarmRecordRequest setAlarmCluster(String alarmCluster) {
        this.alarmCluster = alarmCluster;
        return this;
    }
    public String getAlarmCluster() {
        return this.alarmCluster;
    }

    public GetGpuClusterListAlarmRecordRequest setAlarmExtInfo(String alarmExtInfo) {
        this.alarmExtInfo = alarmExtInfo;
        return this;
    }
    public String getAlarmExtInfo() {
        return this.alarmExtInfo;
    }

    public GetGpuClusterListAlarmRecordRequest setAlarmTask(String alarmTask) {
        this.alarmTask = alarmTask;
        return this;
    }
    public String getAlarmTask() {
        return this.alarmTask;
    }

    public GetGpuClusterListAlarmRecordRequest setAlarmTime(String alarmTime) {
        this.alarmTime = alarmTime;
        return this;
    }
    public String getAlarmTime() {
        return this.alarmTime;
    }

    public GetGpuClusterListAlarmRecordRequest setAlarmType(String alarmType) {
        this.alarmType = alarmType;
        return this;
    }
    public String getAlarmType() {
        return this.alarmType;
    }

    public GetGpuClusterListAlarmRecordRequest setCurrent(Long current) {
        this.current = current;
        return this;
    }
    public Long getCurrent() {
        return this.current;
    }

    public GetGpuClusterListAlarmRecordRequest setPageSize(Long pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Long getPageSize() {
        return this.pageSize;
    }

    public GetGpuClusterListAlarmRecordRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}

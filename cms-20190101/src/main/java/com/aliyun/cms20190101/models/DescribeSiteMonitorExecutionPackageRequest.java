// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeSiteMonitorExecutionPackageRequest extends TeaModel {
    /**
     * <p>The end time of the query interval, specified as a UNIX timestamp in milliseconds. If either StartTime or EndTime is not specified, the data from the last 10 minutes is queried.</p>
     * 
     * <strong>example:</strong>
     * <p>1798011060000</p>
     */
    @NameInMap("EndTime")
    public Long endTime;

    /**
     * <p>The source IP address of the detection point used for the task execution.</p>
     * 
     * <strong>example:</strong>
     * <p>192.0.2.24</p>
     */
    @NameInMap("ProbeIp")
    public String probeIp;

    /**
     * <p>The start time of the query interval, specified as a UNIX timestamp in milliseconds. If either StartTime or EndTime is not specified, the data from the last 10 minutes is queried.</p>
     * 
     * <strong>example:</strong>
     * <p>1798011000000</p>
     */
    @NameInMap("StartTime")
    public Long startTime;

    /**
     * <p>The ID of the site monitoring task to query.</p>
     * 
     * <strong>example:</strong>
     * <p>6f79d2a1-4b5c-48e2-9d13-0ac57f6b802e</p>
     */
    @NameInMap("TaskId")
    public String taskId;

    /**
     * <p>The transaction ID of a single execution of the site monitoring task.</p>
     * 
     * <strong>example:</strong>
     * <p>b2464c8e-91de-4a20-8f37-6c28e0a5791b</p>
     */
    @NameInMap("TransactionId")
    public String transactionId;

    public static DescribeSiteMonitorExecutionPackageRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSiteMonitorExecutionPackageRequest self = new DescribeSiteMonitorExecutionPackageRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSiteMonitorExecutionPackageRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public DescribeSiteMonitorExecutionPackageRequest setProbeIp(String probeIp) {
        this.probeIp = probeIp;
        return this;
    }
    public String getProbeIp() {
        return this.probeIp;
    }

    public DescribeSiteMonitorExecutionPackageRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public DescribeSiteMonitorExecutionPackageRequest setTaskId(String taskId) {
        this.taskId = taskId;
        return this;
    }
    public String getTaskId() {
        return this.taskId;
    }

    public DescribeSiteMonitorExecutionPackageRequest setTransactionId(String transactionId) {
        this.transactionId = transactionId;
        return this;
    }
    public String getTransactionId() {
        return this.transactionId;
    }

}

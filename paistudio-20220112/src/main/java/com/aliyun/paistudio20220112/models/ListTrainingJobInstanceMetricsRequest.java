// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.paistudio20220112.models;

import com.aliyun.tea.*;

public class ListTrainingJobInstanceMetricsRequest extends TeaModel {
    /**
     * <p>The end time in UTC. The time must be in the ISO 8601 format. If this parameter is left empty, the current time is used.</p>
     * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
     * 
     * <strong>example:</strong>
     * <p>2020-11-08T16:00:00Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The instance ID.</p>
     * 
     * <strong>example:</strong>
     * <p>trains930928remn-master-0</p>
     */
    @NameInMap("InstanceId")
    public String instanceId;

    /**
     * <p>The metric type. Valid values:</p>
     * <ul>
     * <li>GpuCoreUsage: the GPU utilization of the pod.</li>
     * <li>GpuMemoryUsage: the GPU memory utilization of the pod.</li>
     * <li>CpuCoreUsage: the CPU utilization of the pod.</li>
     * <li>MemoryUsage: the memory utilization of the pod.</li>
     * <li>NetworkInputRate: the network inbound rate (TCP/IP) of the pod (MB/s).</li>
     * <li>NetworkOutputRate: the network outbound rate (TCP/IP) of the pod (MB/s).</li>
     * <li>DiskReadRate: the disk read rate of the pod (MB/s).</li>
     * <li>DiskWriteRate: the disk write rate of the pod (MB/s).</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>GpuCoreUsage</p>
     */
    @NameInMap("MetricType")
    public String metricType;

    /**
     * <p>The start time in UTC. The time must be in the ISO 8601 format. If this parameter is left empty, the start time of the job is used.</p>
     * <p>Use the UTC time format: yyyy-MM-ddTHH:mmZ</p>
     * 
     * <strong>example:</strong>
     * <p>2020-11-08T16:00:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>The metric collection interval. Valid values: 1h, 30m, 5m, and 10s. h indicates hours, m indicates minutes, and s indicates seconds.</p>
     * 
     * <strong>example:</strong>
     * <p>10s</p>
     */
    @NameInMap("TimeStep")
    public String timeStep;

    public static ListTrainingJobInstanceMetricsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListTrainingJobInstanceMetricsRequest self = new ListTrainingJobInstanceMetricsRequest();
        return TeaModel.build(map, self);
    }

    public ListTrainingJobInstanceMetricsRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public ListTrainingJobInstanceMetricsRequest setInstanceId(String instanceId) {
        this.instanceId = instanceId;
        return this;
    }
    public String getInstanceId() {
        return this.instanceId;
    }

    public ListTrainingJobInstanceMetricsRequest setMetricType(String metricType) {
        this.metricType = metricType;
        return this;
    }
    public String getMetricType() {
        return this.metricType;
    }

    public ListTrainingJobInstanceMetricsRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public ListTrainingJobInstanceMetricsRequest setTimeStep(String timeStep) {
        this.timeStep = timeStep;
        return this;
    }
    public String getTimeStep() {
        return this.timeStep;
    }

}

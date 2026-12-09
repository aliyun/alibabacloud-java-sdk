// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class GetJobPagedLogsResponseBody extends TeaModel {
    /**
     * <p>The information about the containers that may be involved in the node.</p>
     */
    @NameInMap("ContainerInfo")
    public ContainerInfo containerInfo;

    /**
     * <p>The names of the containers whose logs are filtered. Separate multiple container names with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>pytorch,aimaster-worker</p>
     */
    @NameInMap("Containers")
    public String containers;

    /**
     * <p>The end time of the current log query. The time is in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2023-08-29T6:20:27Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The job ID.</p>
     * 
     * <strong>example:</strong>
     * <p>dlcxxxxxx</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The offset of the last log entry in the current query.</p>
     * 
     * <strong>example:</strong>
     * <p>109</p>
     */
    @NameInMap("LatestLogOffset")
    public Integer latestLogOffset;

    /**
     * <p>The list of DLC job logs returned in this query.</p>
     */
    @NameInMap("Logs")
    public java.util.List<LogInfo> logs;

    /**
     * <p>The number of log entries returned in the current query.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaxLines")
    public Integer maxLines;

    /**
     * <p>The list of requested pod IDs.</p>
     */
    @NameInMap("Pods")
    public java.util.List<String> pods;

    /**
     * <p>The request ID, which is used for diagnostics and troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Specifies whether the logs are sorted in descending order. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The logs are sorted in descending order.</li>
     * <li><strong>false</strong>: The logs are sorted in ascending order.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Reverse")
    public Boolean reverse;

    /**
     * <p>The start time of the aggregated logs. The time is in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2023-08-29T4:20:27Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>The total number of aggregated log entries that match the current query.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("TotalLogsCount")
    public Integer totalLogsCount;

    public static GetJobPagedLogsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetJobPagedLogsResponseBody self = new GetJobPagedLogsResponseBody();
        return TeaModel.build(map, self);
    }

    public GetJobPagedLogsResponseBody setContainerInfo(ContainerInfo containerInfo) {
        this.containerInfo = containerInfo;
        return this;
    }
    public ContainerInfo getContainerInfo() {
        return this.containerInfo;
    }

    public GetJobPagedLogsResponseBody setContainers(String containers) {
        this.containers = containers;
        return this;
    }
    public String getContainers() {
        return this.containers;
    }

    public GetJobPagedLogsResponseBody setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public GetJobPagedLogsResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public GetJobPagedLogsResponseBody setLatestLogOffset(Integer latestLogOffset) {
        this.latestLogOffset = latestLogOffset;
        return this;
    }
    public Integer getLatestLogOffset() {
        return this.latestLogOffset;
    }

    public GetJobPagedLogsResponseBody setLogs(java.util.List<LogInfo> logs) {
        this.logs = logs;
        return this;
    }
    public java.util.List<LogInfo> getLogs() {
        return this.logs;
    }

    public GetJobPagedLogsResponseBody setMaxLines(Integer maxLines) {
        this.maxLines = maxLines;
        return this;
    }
    public Integer getMaxLines() {
        return this.maxLines;
    }

    public GetJobPagedLogsResponseBody setPods(java.util.List<String> pods) {
        this.pods = pods;
        return this;
    }
    public java.util.List<String> getPods() {
        return this.pods;
    }

    public GetJobPagedLogsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetJobPagedLogsResponseBody setReverse(Boolean reverse) {
        this.reverse = reverse;
        return this;
    }
    public Boolean getReverse() {
        return this.reverse;
    }

    public GetJobPagedLogsResponseBody setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public GetJobPagedLogsResponseBody setTotalLogsCount(Integer totalLogsCount) {
        this.totalLogsCount = totalLogsCount;
        return this;
    }
    public Integer getTotalLogsCount() {
        return this.totalLogsCount;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class GetPodPagedLogsResponseBody extends TeaModel {
    /**
     * <p>The name of the container used to filter logs.</p>
     * 
     * <strong>example:</strong>
     * <p>pytorch</p>
     */
    @NameInMap("Container")
    public String container;

    /**
     * <p>The information about the containers that may be associated with the node.</p>
     */
    @NameInMap("ContainerInfo")
    public ContainerInfo containerInfo;

    /**
     * <p>The end time of the current log query. The time is in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2023-11-09T16:00:00Z</p>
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
     * <p>The list of DLC job logs returned in the current query.</p>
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
     * <p>The ID of the task node that contains the logs to query.</p>
     * 
     * <strong>example:</strong>
     * <p>dlcxxxxxx-master-0</p>
     */
    @NameInMap("PodId")
    public String podId;

    /**
     * <p>The UIDs of the requested pods.</p>
     */
    @NameInMap("PodUids")
    public java.util.List<String> podUids;

    /**
     * <p>The request ID used for diagnostics and troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the logs are sorted in descending order. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The logs are sorted in descending order.</li>
     * <li><strong>false</strong>: The logs are sorted in ascending order.</li>
     * </ul>
     */
    @NameInMap("Reverse")
    public Boolean reverse;

    /**
     * <p>The start time of the current log query. The time is in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2023-11-08T16:00:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>The total number of aggregated log entries in the current query.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("TotalLogsCount")
    public Integer totalLogsCount;

    public static GetPodPagedLogsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetPodPagedLogsResponseBody self = new GetPodPagedLogsResponseBody();
        return TeaModel.build(map, self);
    }

    public GetPodPagedLogsResponseBody setContainer(String container) {
        this.container = container;
        return this;
    }
    public String getContainer() {
        return this.container;
    }

    public GetPodPagedLogsResponseBody setContainerInfo(ContainerInfo containerInfo) {
        this.containerInfo = containerInfo;
        return this;
    }
    public ContainerInfo getContainerInfo() {
        return this.containerInfo;
    }

    public GetPodPagedLogsResponseBody setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public GetPodPagedLogsResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public GetPodPagedLogsResponseBody setLatestLogOffset(Integer latestLogOffset) {
        this.latestLogOffset = latestLogOffset;
        return this;
    }
    public Integer getLatestLogOffset() {
        return this.latestLogOffset;
    }

    public GetPodPagedLogsResponseBody setLogs(java.util.List<LogInfo> logs) {
        this.logs = logs;
        return this;
    }
    public java.util.List<LogInfo> getLogs() {
        return this.logs;
    }

    public GetPodPagedLogsResponseBody setMaxLines(Integer maxLines) {
        this.maxLines = maxLines;
        return this;
    }
    public Integer getMaxLines() {
        return this.maxLines;
    }

    public GetPodPagedLogsResponseBody setPodId(String podId) {
        this.podId = podId;
        return this;
    }
    public String getPodId() {
        return this.podId;
    }

    public GetPodPagedLogsResponseBody setPodUids(java.util.List<String> podUids) {
        this.podUids = podUids;
        return this;
    }
    public java.util.List<String> getPodUids() {
        return this.podUids;
    }

    public GetPodPagedLogsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetPodPagedLogsResponseBody setReverse(Boolean reverse) {
        this.reverse = reverse;
        return this;
    }
    public Boolean getReverse() {
        return this.reverse;
    }

    public GetPodPagedLogsResponseBody setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public GetPodPagedLogsResponseBody setTotalLogsCount(Integer totalLogsCount) {
        this.totalLogsCount = totalLogsCount;
        return this;
    }
    public Integer getTotalLogsCount() {
        return this.totalLogsCount;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class GetPodPagedEventsResponseBody extends TeaModel {
    /**
     * <p>The end time of the event query. The time is in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2020-11-08T18:00:00Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The list of job events returned in this query.</p>
     */
    @NameInMap("Events")
    public java.util.List<EventInfo> events;

    /**
     * <p>The job ID.</p>
     * 
     * <strong>example:</strong>
     * <p>dlcxxxxxx</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The offset of the last event in this query.</p>
     * 
     * <strong>example:</strong>
     * <p>109</p>
     */
    @NameInMap("LatestEventOffset")
    public Integer latestEventOffset;

    /**
     * <p>The number of events returned in this query.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaxLines")
    public Integer maxLines;

    /**
     * <p>The ID of the job node to which the events to be queried belong.</p>
     * 
     * <strong>example:</strong>
     * <p>dlcxxxxxx-master-0</p>
     */
    @NameInMap("PodId")
    public String podId;

    /**
     * <p>The list of pod UIDs in the request.</p>
     */
    @NameInMap("PodUids")
    public java.util.List<String> podUids;

    /**
     * <p>The request ID, which is used for diagnostics and troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Specifies whether to sort events in descending order. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: Sorts events in descending order.</li>
     * <li><strong>false</strong>: Sorts events in ascending order.</li>
     * </ul>
     */
    @NameInMap("Reverse")
    public Boolean reverse;

    /**
     * <p>The start time of the event query. The time is in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2020-11-08T16:00:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>The total number of events that match this query.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("TotalEventsCount")
    public Integer totalEventsCount;

    public static GetPodPagedEventsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetPodPagedEventsResponseBody self = new GetPodPagedEventsResponseBody();
        return TeaModel.build(map, self);
    }

    public GetPodPagedEventsResponseBody setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public GetPodPagedEventsResponseBody setEvents(java.util.List<EventInfo> events) {
        this.events = events;
        return this;
    }
    public java.util.List<EventInfo> getEvents() {
        return this.events;
    }

    public GetPodPagedEventsResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public GetPodPagedEventsResponseBody setLatestEventOffset(Integer latestEventOffset) {
        this.latestEventOffset = latestEventOffset;
        return this;
    }
    public Integer getLatestEventOffset() {
        return this.latestEventOffset;
    }

    public GetPodPagedEventsResponseBody setMaxLines(Integer maxLines) {
        this.maxLines = maxLines;
        return this;
    }
    public Integer getMaxLines() {
        return this.maxLines;
    }

    public GetPodPagedEventsResponseBody setPodId(String podId) {
        this.podId = podId;
        return this;
    }
    public String getPodId() {
        return this.podId;
    }

    public GetPodPagedEventsResponseBody setPodUids(java.util.List<String> podUids) {
        this.podUids = podUids;
        return this;
    }
    public java.util.List<String> getPodUids() {
        return this.podUids;
    }

    public GetPodPagedEventsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetPodPagedEventsResponseBody setReverse(Boolean reverse) {
        this.reverse = reverse;
        return this;
    }
    public Boolean getReverse() {
        return this.reverse;
    }

    public GetPodPagedEventsResponseBody setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public GetPodPagedEventsResponseBody setTotalEventsCount(Integer totalEventsCount) {
        this.totalEventsCount = totalEventsCount;
        return this;
    }
    public Integer getTotalEventsCount() {
        return this.totalEventsCount;
    }

}

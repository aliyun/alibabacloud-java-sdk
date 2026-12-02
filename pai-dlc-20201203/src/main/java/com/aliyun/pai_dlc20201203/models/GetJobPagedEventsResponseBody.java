// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class GetJobPagedEventsResponseBody extends TeaModel {
    /**
     * <p>The end time of the current event query. The time is in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2020-11-08T18:00:00Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The task events returned in the current query.</p>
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
     * <p>The offset of the last event in the current query.</p>
     * 
     * <strong>example:</strong>
     * <p>109</p>
     */
    @NameInMap("LatestEventOffest")
    public Integer latestEventOffest;

    /**
     * <p>The number of events returned in the current query.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaxLines")
    public Integer maxLines;

    /**
     * <p>The IDs of the requested pods.</p>
     */
    @NameInMap("Pods")
    public java.util.List<String> pods;

    /**
     * <p>The ID of the request. You can use the ID for troubleshooting and diagnostics.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the events are sorted in descending order. Valid values:</p>
     * <ul>
     * <li><strong>true</strong>: The events are sorted in descending order.</li>
     * <li><strong>false</strong>: The events are sorted in ascending order.</li>
     * </ul>
     */
    @NameInMap("Reverse")
    public Boolean reverse;

    /**
     * <p>The start time of the current event query. The time is in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2020-11-08T16:00:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>The total number of events that match the current query.</p>
     * 
     * <strong>example:</strong>
     * <p>1000</p>
     */
    @NameInMap("TotalEventsCount")
    public Integer totalEventsCount;

    public static GetJobPagedEventsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetJobPagedEventsResponseBody self = new GetJobPagedEventsResponseBody();
        return TeaModel.build(map, self);
    }

    public GetJobPagedEventsResponseBody setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public GetJobPagedEventsResponseBody setEvents(java.util.List<EventInfo> events) {
        this.events = events;
        return this;
    }
    public java.util.List<EventInfo> getEvents() {
        return this.events;
    }

    public GetJobPagedEventsResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public GetJobPagedEventsResponseBody setLatestEventOffest(Integer latestEventOffest) {
        this.latestEventOffest = latestEventOffest;
        return this;
    }
    public Integer getLatestEventOffest() {
        return this.latestEventOffest;
    }

    public GetJobPagedEventsResponseBody setMaxLines(Integer maxLines) {
        this.maxLines = maxLines;
        return this;
    }
    public Integer getMaxLines() {
        return this.maxLines;
    }

    public GetJobPagedEventsResponseBody setPods(java.util.List<String> pods) {
        this.pods = pods;
        return this;
    }
    public java.util.List<String> getPods() {
        return this.pods;
    }

    public GetJobPagedEventsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetJobPagedEventsResponseBody setReverse(Boolean reverse) {
        this.reverse = reverse;
        return this;
    }
    public Boolean getReverse() {
        return this.reverse;
    }

    public GetJobPagedEventsResponseBody setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public GetJobPagedEventsResponseBody setTotalEventsCount(Integer totalEventsCount) {
        this.totalEventsCount = totalEventsCount;
        return this;
    }
    public Integer getTotalEventsCount() {
        return this.totalEventsCount;
    }

}

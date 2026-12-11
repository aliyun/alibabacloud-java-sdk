// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class GetPodContextEventsResponseBody extends TeaModel {
    /**
     * <p>The list of context events retrieved in this query.</p>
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
     * <p>The ID of the task node to which the queried event belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>dlcxxxxxx-master-0</p>
     */
    @NameInMap("PodId")
    public String podId;

    /**
     * <p>The ID of the request, which is used for diagnostics and troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0DE3C83E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GetPodContextEventsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetPodContextEventsResponseBody self = new GetPodContextEventsResponseBody();
        return TeaModel.build(map, self);
    }

    public GetPodContextEventsResponseBody setEvents(java.util.List<EventInfo> events) {
        this.events = events;
        return this;
    }
    public java.util.List<EventInfo> getEvents() {
        return this.events;
    }

    public GetPodContextEventsResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public GetPodContextEventsResponseBody setPodId(String podId) {
        this.podId = podId;
        return this;
    }
    public String getPodId() {
        return this.podId;
    }

    public GetPodContextEventsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

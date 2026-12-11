// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class GetJobPagedEventsRequest extends TeaModel {
    /**
     * <p>The end time of the query range. Events within the [StartTime, EndTime) range are queried. The time is in UTC. If the task is running, the default value is the current time. If the task has finished or stopped, the default value is the end time of the task.</p>
     * 
     * <strong>example:</strong>
     * <p>2020-11-08T18:00:00Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>The search keyword. If you specify this parameter, the filtered events are returned. Default value: empty. If this parameter is left empty, all events are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>Error</p>
     */
    @NameInMap("KeyWords")
    public String keyWords;

    /**
     * <p>The maximum number of events to return.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaxLines")
    public Integer maxLines;

    /**
     * <p>The offset for the paging query of events. Valid values start from 0. Default value: 0.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Offset")
    public Integer offset;

    /**
     * <p>The IDs of the pods to query. Separate multiple pod IDs with commas (,). Default value: empty. If this parameter is left empty, events of all nodes are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>dlcxxxxxxx-master-0,dlcxxxxxxx-worker-0</p>
     */
    @NameInMap("Pods")
    public String pods;

    /**
     * <p>Specifies whether to search logs in reverse order. If you set this parameter to true, logs with an offset less than the specified value are searched, and the returned logs are sorted in reverse chronological order. If you set this parameter to false, logs are returned in chronological order.</p>
     */
    @NameInMap("Reverse")
    public Boolean reverse;

    /**
     * <p>The start time of the query range. Events within the [StartTime, EndTime) range are queried. Default value: the start time of the task.</p>
     * 
     * <strong>example:</strong>
     * <p>2020-11-08T16:00:00Z</p>
     */
    @NameInMap("StartTime")
    public String startTime;

    /**
     * <p>The temporary token used for authentication.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9*****</p>
     */
    @NameInMap("Token")
    public String token;

    public static GetJobPagedEventsRequest build(java.util.Map<String, ?> map) throws Exception {
        GetJobPagedEventsRequest self = new GetJobPagedEventsRequest();
        return TeaModel.build(map, self);
    }

    public GetJobPagedEventsRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public GetJobPagedEventsRequest setKeyWords(String keyWords) {
        this.keyWords = keyWords;
        return this;
    }
    public String getKeyWords() {
        return this.keyWords;
    }

    public GetJobPagedEventsRequest setMaxLines(Integer maxLines) {
        this.maxLines = maxLines;
        return this;
    }
    public Integer getMaxLines() {
        return this.maxLines;
    }

    public GetJobPagedEventsRequest setOffset(Integer offset) {
        this.offset = offset;
        return this;
    }
    public Integer getOffset() {
        return this.offset;
    }

    public GetJobPagedEventsRequest setPods(String pods) {
        this.pods = pods;
        return this;
    }
    public String getPods() {
        return this.pods;
    }

    public GetJobPagedEventsRequest setReverse(Boolean reverse) {
        this.reverse = reverse;
        return this;
    }
    public Boolean getReverse() {
        return this.reverse;
    }

    public GetJobPagedEventsRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public GetJobPagedEventsRequest setToken(String token) {
        this.token = token;
        return this;
    }
    public String getToken() {
        return this.token;
    }

}

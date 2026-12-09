// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class GetPodPagedLogsRequest extends TeaModel {
    /**
     * <p>Filters logs by specified containers. Separate multiple container names with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>pytorch,aimaster-worker</p>
     */
    @NameInMap("Containers")
    public String containers;

    /**
     * <p>The end time of the time range for the query. The system queries logs within the [StartTime, EndTime) range. The time is in UTC. If the job is running, the default value is the current time. If the job has finished or stopped, the default value is the end time of the job.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-09T16:00:00Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>Specifies whether to ignore log truncation. If you set this parameter to false, single log entries that exceed a specific length threshold are truncated. If you set this parameter to true, no log entries are truncated, but the logs may be returned early.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IgnoreTruncate")
    public Boolean ignoreTruncate;

    /**
     * <p>The keyword for search. If this parameter is not empty, only logs that contain the keyword are returned. Default value: empty, which means all logs are retrieved. For more information about search rules, see <a href="https://www.alibabacloud.com/help/en/pai/view-training-jobs#2d60e12b946si">View task logs</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>Error</p>
     */
    @NameInMap("KeyWords")
    public String keyWords;

    /**
     * <p>The number of log lines to return for a paging query of logs. Valid values: 0 to 500. Default value: 100. A larger value results in a longer response time. Recommended value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaxLines")
    public Integer maxLines;

    /**
     * <p>The offset for the paging query of logs. The starting value is 0. Default value: 0.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Offset")
    public Integer offset;

    /**
     * <p>The UIDs of the historical nodes to aggregate. If you leave this parameter empty, the system queries the aggregate logs of the current pod and historical pods by default. Separate multiple UIDs with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>5e4afefa-cc1e-49cf-bc87-xxxx,3ba4f9de-c4a8-45d3-972a-75645bxxxx</p>
     */
    @NameInMap("PodUids")
    public String podUids;

    /**
     * <p>Specifies whether to search logs in reverse order. If this parameter is set to true, the system searches for logs with an offset less than the specified value and returns the logs in reverse chronological order. If this parameter is set to false, the logs are returned in normal chronological order.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("Reverse")
    public Boolean reverse;

    /**
     * <p>The log source. Valid values:</p>
     * <ul>
     * <li>stdout: Standard output. </li>
     * <li>stderr: Standard error.
     * If this parameter is left empty, logs from all sources are returned.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>stderr</p>
     */
    @NameInMap("Source")
    public String source;

    /**
     * <p>The start time of the time range for the query. The system queries logs within the [StartTime, EndTime) range. If this parameter is left empty, the start time of the job is used by default.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-11-08T16:00:00Z</p>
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

    public static GetPodPagedLogsRequest build(java.util.Map<String, ?> map) throws Exception {
        GetPodPagedLogsRequest self = new GetPodPagedLogsRequest();
        return TeaModel.build(map, self);
    }

    public GetPodPagedLogsRequest setContainers(String containers) {
        this.containers = containers;
        return this;
    }
    public String getContainers() {
        return this.containers;
    }

    public GetPodPagedLogsRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public GetPodPagedLogsRequest setIgnoreTruncate(Boolean ignoreTruncate) {
        this.ignoreTruncate = ignoreTruncate;
        return this;
    }
    public Boolean getIgnoreTruncate() {
        return this.ignoreTruncate;
    }

    public GetPodPagedLogsRequest setKeyWords(String keyWords) {
        this.keyWords = keyWords;
        return this;
    }
    public String getKeyWords() {
        return this.keyWords;
    }

    public GetPodPagedLogsRequest setMaxLines(Integer maxLines) {
        this.maxLines = maxLines;
        return this;
    }
    public Integer getMaxLines() {
        return this.maxLines;
    }

    public GetPodPagedLogsRequest setOffset(Integer offset) {
        this.offset = offset;
        return this;
    }
    public Integer getOffset() {
        return this.offset;
    }

    public GetPodPagedLogsRequest setPodUids(String podUids) {
        this.podUids = podUids;
        return this;
    }
    public String getPodUids() {
        return this.podUids;
    }

    public GetPodPagedLogsRequest setReverse(Boolean reverse) {
        this.reverse = reverse;
        return this;
    }
    public Boolean getReverse() {
        return this.reverse;
    }

    public GetPodPagedLogsRequest setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public GetPodPagedLogsRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public GetPodPagedLogsRequest setToken(String token) {
        this.token = token;
        return this;
    }
    public String getToken() {
        return this.token;
    }

}

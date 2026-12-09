// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class GetJobPagedLogsRequest extends TeaModel {
    /**
     * <p>The names of the containers whose logs you want to filter. Separate multiple container names with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>pytorch,aimaster-worker</p>
     */
    @NameInMap("Containers")
    public String containers;

    /**
     * <p>The end time of the time range for the query. The system queries logs within the [StartTime, EndTime) time range. The time must be in UTC.
     * If the job is running, the default value is the current time. If the job is completed or stopped, the default value is the end time of the job.</p>
     * 
     * <strong>example:</strong>
     * <p>2023-08-29T6:20:27Z</p>
     */
    @NameInMap("EndTime")
    public String endTime;

    /**
     * <p>Specifies whether to ignore log truncation. If this parameter is set to false, single log entries that exceed a specific length threshold are truncated in the response. If this parameter is set to true, no logs are truncated, but the logs may be returned in advance.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("IgnoreTruncate")
    public Boolean ignoreTruncate;

    /**
     * <p>The keyword used for search. If this parameter is not empty, only logs that contain the keyword are returned. The default value is empty, which means all logs are retrieved. For more information about search rules, see <a href="https://www.alibabacloud.com/help/en/pai/view-training-jobs#2d60e12b946si">View node logs</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>Error</p>
     */
    @NameInMap("KeyWords")
    public String keyWords;

    /**
     * <p>The number of log entries to return for paging in a paged query of logs. Valid values: 0 to 500. Default value: 100. A larger value results in a longer response time. The recommended value is 100.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaxLines")
    public Integer maxLines;

    /**
     * <p>The bias for paging in a paged query of logs. The starting value is 0. Default value: 0.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("Offset")
    public Integer offset;

    /**
     * <p>The IDs of the pods whose logs are to be aggregated. Separate multiple pod IDs with commas (,). If this parameter is left empty, the aggregated logs of all nodes are returned.</p>
     * 
     * <strong>example:</strong>
     * <p>dlcxxxxxxx-master-0,dlcxxxxxxx-worker-0</p>
     */
    @NameInMap("Pods")
    public String pods;

    /**
     * <p>Specifies whether to search logs in reverse order. If this parameter is set to true, the system searches for logs with an offset less than the specified value and returns the logs in reverse chronological order. If this parameter is set to false, the logs are returned in normal chronological order.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Reverse")
    public Boolean reverse;

    /**
     * <p>The log source. Valid values:</p>
     * <ul>
     * <li>stdout: standard output. </li>
     * <li>stderr: standard error.</li>
     * <li>Empty: all sources.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>stdout</p>
     */
    @NameInMap("Source")
    public String source;

    /**
     * <p>The start time of the time range for the query. The system queries logs within the [StartTime, EndTime) time range. The time must be in UTC.
     * If this parameter is left empty, the default value is the start time of the job.</p>
     * 
     * <strong>example:</strong>
     * <p>2023-08-29T4:20:27Z</p>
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

    public static GetJobPagedLogsRequest build(java.util.Map<String, ?> map) throws Exception {
        GetJobPagedLogsRequest self = new GetJobPagedLogsRequest();
        return TeaModel.build(map, self);
    }

    public GetJobPagedLogsRequest setContainers(String containers) {
        this.containers = containers;
        return this;
    }
    public String getContainers() {
        return this.containers;
    }

    public GetJobPagedLogsRequest setEndTime(String endTime) {
        this.endTime = endTime;
        return this;
    }
    public String getEndTime() {
        return this.endTime;
    }

    public GetJobPagedLogsRequest setIgnoreTruncate(Boolean ignoreTruncate) {
        this.ignoreTruncate = ignoreTruncate;
        return this;
    }
    public Boolean getIgnoreTruncate() {
        return this.ignoreTruncate;
    }

    public GetJobPagedLogsRequest setKeyWords(String keyWords) {
        this.keyWords = keyWords;
        return this;
    }
    public String getKeyWords() {
        return this.keyWords;
    }

    public GetJobPagedLogsRequest setMaxLines(Integer maxLines) {
        this.maxLines = maxLines;
        return this;
    }
    public Integer getMaxLines() {
        return this.maxLines;
    }

    public GetJobPagedLogsRequest setOffset(Integer offset) {
        this.offset = offset;
        return this;
    }
    public Integer getOffset() {
        return this.offset;
    }

    public GetJobPagedLogsRequest setPods(String pods) {
        this.pods = pods;
        return this;
    }
    public String getPods() {
        return this.pods;
    }

    public GetJobPagedLogsRequest setReverse(Boolean reverse) {
        this.reverse = reverse;
        return this;
    }
    public Boolean getReverse() {
        return this.reverse;
    }

    public GetJobPagedLogsRequest setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public GetJobPagedLogsRequest setStartTime(String startTime) {
        this.startTime = startTime;
        return this;
    }
    public String getStartTime() {
        return this.startTime;
    }

    public GetJobPagedLogsRequest setToken(String token) {
        this.token = token;
        return this;
    }
    public String getToken() {
        return this.token;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class ListTasksRequest extends TeaModel {
    /**
     * <p>The ID of the blueprint used to exactly filter tasks.</p>
     * 
     * <strong>example:</strong>
     * <p>cron-daily-check</p>
     */
    @NameInMap("blueprintId")
    public String blueprintId;

    /**
     * <p>The end time of the query used to filter tasks by trigger time. The value is a UNIX timestamp in milliseconds, inclusive. If specified along with startTime, it must be greater than or equal to startTime.</p>
     * 
     * <strong>example:</strong>
     * <p>1780358400000</p>
     */
    @NameInMap("endTime")
    public Long endTime;

    /**
     * <p>The maximum number of records to return per page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination cursor token. Pass the nextToken value returned from the previous query to retrieve the next page of results.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJpZCI6MTAwfQ</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The start time of the query used to filter tasks by trigger time. The value is a UNIX timestamp in milliseconds, inclusive. If you specify startTime, you must also specify endTime, and endTime must be greater than or equal to startTime.</p>
     * 
     * <strong>example:</strong>
     * <p>1780272000000</p>
     */
    @NameInMap("startTime")
    public Long startTime;

    /**
     * <p>The task status used for filtering. Valid values:</p>
     * <ul>
     * <li>ready: Pending.</li>
     * <li>running: Running.</li>
     * <li>completed: Completed.</li>
     * <li>failed: Failed.</li>
     * <li>cancelled: Canceled.</li>
     * <li>timeout: Timed out.</li>
     * <li>suspended: Suspended.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>completed</p>
     */
    @NameInMap("status")
    public String status;

    public static ListTasksRequest build(java.util.Map<String, ?> map) throws Exception {
        ListTasksRequest self = new ListTasksRequest();
        return TeaModel.build(map, self);
    }

    public ListTasksRequest setBlueprintId(String blueprintId) {
        this.blueprintId = blueprintId;
        return this;
    }
    public String getBlueprintId() {
        return this.blueprintId;
    }

    public ListTasksRequest setEndTime(Long endTime) {
        this.endTime = endTime;
        return this;
    }
    public Long getEndTime() {
        return this.endTime;
    }

    public ListTasksRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListTasksRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListTasksRequest setStartTime(Long startTime) {
        this.startTime = startTime;
        return this;
    }
    public Long getStartTime() {
        return this.startTime;
    }

    public ListTasksRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}

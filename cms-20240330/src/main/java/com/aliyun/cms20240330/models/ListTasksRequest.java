// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListTasksRequest extends TeaModel {
    /**
     * <p>The ID of the blueprint used to filter tasks. Specify the ID of a blueprint in the mission to query the execution tasks of the blueprint.</p>
     * 
     * <strong>example:</strong>
     * <p>ca</p>
     */
    @NameInMap("blueprintId")
    public String blueprintId;

    /**
     * <p>The upper limit of the task trigger time, inclusive. Use a UNIX timestamp in milliseconds. You can set the upper limit separately. When specified together with startTime, the value must be greater than or equal to startTime.</p>
     * 
     * <strong>example:</strong>
     * <p>1769904000000</p>
     */
    @NameInMap("endTime")
    public Long endTime;

    /**
     * <p>The maximum number of tasks to return per page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. You can leave this parameter empty when you query the first page. To query the next page, pass the nextToken value returned in the previous response as is.</p>
     * 
     * <strong>example:</strong>
     * <p>cmF3LW90cy1uZXh0LXRva2Vu</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The lower limit of the task trigger time, inclusive. Use a UNIX timestamp in milliseconds. When you set a positive lower limit, you must also specify an endTime that is greater than or equal to it.</p>
     * 
     * <strong>example:</strong>
     * <p>1767225600000</p>
     */
    @NameInMap("startTime")
    public Long startTime;

    /**
     * <p>The single status used to filter tasks. Common values include <code>ready</code> (pending), <code>running</code> (running), <code>completed</code> (completed), <code>failed</code> (failed), <code>cancelled</code> (cancelled), <code>timeout</code> (timed out), and <code>suspended</code> (suspended).</p>
     * 
     * <strong>example:</strong>
     * <p>failed</p>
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

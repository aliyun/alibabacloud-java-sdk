// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListIncidentTimelinesResponseBody extends TeaModel {
    /**
     * <p>The maximum number of records returned for the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token used to retrieve the next page of results. To query the next page, pass this value as the nextToken request parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>dGltZWxpbmUtcGFnZS1leGFtcGxl</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>A1234567-1234-1234-1234-123456789012</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The list of incident timeline events.</p>
     */
    @NameInMap("timelineList")
    public java.util.List<IncidentTimelineForView> timelineList;

    /**
     * <p>The total number of records.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("total")
    public Long total;

    public static ListIncidentTimelinesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentTimelinesResponseBody self = new ListIncidentTimelinesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListIncidentTimelinesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListIncidentTimelinesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListIncidentTimelinesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListIncidentTimelinesResponseBody setTimelineList(java.util.List<IncidentTimelineForView> timelineList) {
        this.timelineList = timelineList;
        return this;
    }
    public java.util.List<IncidentTimelineForView> getTimelineList() {
        return this.timelineList;
    }

    public ListIncidentTimelinesResponseBody setTotal(Long total) {
        this.total = total;
        return this;
    }
    public Long getTotal() {
        return this.total;
    }

}

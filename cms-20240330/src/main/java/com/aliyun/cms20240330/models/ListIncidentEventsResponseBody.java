// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListIncidentEventsResponseBody extends TeaModel {
    /**
     * <p>The list of events associated with the incident.</p>
     */
    @NameInMap("eventList")
    public java.util.List<IncidentEventForView> eventList;

    /**
     * <p>The maximum number of records returned for the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJjdXJzb3IiOjEwfQ==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>3B311FD9-A60B-55E0-A896-A0C73*********</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The total number of records.</p>
     * 
     * <strong>example:</strong>
     * <p>8</p>
     */
    @NameInMap("total")
    public Long total;

    public static ListIncidentEventsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListIncidentEventsResponseBody self = new ListIncidentEventsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListIncidentEventsResponseBody setEventList(java.util.List<IncidentEventForView> eventList) {
        this.eventList = eventList;
        return this;
    }
    public java.util.List<IncidentEventForView> getEventList() {
        return this.eventList;
    }

    public ListIncidentEventsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListIncidentEventsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListIncidentEventsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListIncidentEventsResponseBody setTotal(Long total) {
        this.total = total;
        return this;
    }
    public Long getTotal() {
        return this.total;
    }

}

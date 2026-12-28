// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListNotifyStrategiesResponseBody extends TeaModel {
    /**
     * <p>The maximum number of records returned in this request.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next page. A value of null indicates that no more pages are available.</p>
     * 
     * <strong>example:</strong>
     * <p>VGhpcy1pcy1hLXNhbXBsZQ==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The list of notification policies.</p>
     */
    @NameInMap("notifyStrategyList")
    public java.util.List<NotifyStrategyForView> notifyStrategyList;

    /**
     * <p>The unique ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>264C3E89-XXXX-XXXX-XXXX-CE9C2196C7DC</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListNotifyStrategiesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListNotifyStrategiesResponseBody self = new ListNotifyStrategiesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListNotifyStrategiesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListNotifyStrategiesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListNotifyStrategiesResponseBody setNotifyStrategyList(java.util.List<NotifyStrategyForView> notifyStrategyList) {
        this.notifyStrategyList = notifyStrategyList;
        return this;
    }
    public java.util.List<NotifyStrategyForView> getNotifyStrategyList() {
        return this.notifyStrategyList;
    }

    public ListNotifyStrategiesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

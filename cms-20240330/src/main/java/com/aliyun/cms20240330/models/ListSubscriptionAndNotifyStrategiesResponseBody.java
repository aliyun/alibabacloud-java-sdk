// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListSubscriptionAndNotifyStrategiesResponseBody extends TeaModel {
    /**
     * <p>The maximum number of entries returned in the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token used to query the next page. To query the next page, pass this value as the <code>nextToken</code> parameter in the next request. If an empty string is returned, no more pages are available.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJwIjoyLCJzIjoyMH0</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>3e1b8cb2-32eb-4b56-99dd-36b891cf4ec4</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The list of subscription and notification policies returned on the current page.</p>
     */
    @NameInMap("subscriptionAndNotifyStrategyList")
    public java.util.List<SubscriptionAndNotifyStrategyForListView> subscriptionAndNotifyStrategyList;

    /**
     * <p>The total number of entries. The actual total number is returned on the first page, and -1 is returned on subsequent pages.</p>
     * 
     * <strong>example:</strong>
     * <p>58</p>
     */
    @NameInMap("totalCount")
    public Long totalCount;

    public static ListSubscriptionAndNotifyStrategiesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSubscriptionAndNotifyStrategiesResponseBody self = new ListSubscriptionAndNotifyStrategiesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSubscriptionAndNotifyStrategiesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListSubscriptionAndNotifyStrategiesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListSubscriptionAndNotifyStrategiesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListSubscriptionAndNotifyStrategiesResponseBody setSubscriptionAndNotifyStrategyList(java.util.List<SubscriptionAndNotifyStrategyForListView> subscriptionAndNotifyStrategyList) {
        this.subscriptionAndNotifyStrategyList = subscriptionAndNotifyStrategyList;
        return this;
    }
    public java.util.List<SubscriptionAndNotifyStrategyForListView> getSubscriptionAndNotifyStrategyList() {
        return this.subscriptionAndNotifyStrategyList;
    }

    public ListSubscriptionAndNotifyStrategiesResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

}

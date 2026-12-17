// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListSubscriptionAndNotifyStrategiesRequest extends TeaModel {
    /**
     * <p>The maximum number of entries to return per page. If you do not specify this parameter or specify a value less than or equal to 0, the default value 20 is used. If you specify a value greater than 100, the value 100 is used.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The search keyword for the subscription and notification policy name. Fuzzy matching is supported.</p>
     * 
     * <strong>example:</strong>
     * <p>Core</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The pagination token. This parameter is optional when you query the first page. To query the next page, pass the <code>nextToken</code> value returned in the previous response.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJwIjoyLCJzIjoyMH0</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The field used to sort the results. <code>createTime</code> sorts the results by creation time, and <code>updateTime</code> sorts the results by update time. If this parameter is not specified, the results are sorted by creation time.</p>
     * 
     * <strong>example:</strong>
     * <p>updateTime</p>
     */
    @NameInMap("orderBy")
    public String orderBy;

    /**
     * <p>The sort order. <code>asc</code> indicates ascending order, and <code>desc</code> indicates descending order. If this parameter is not specified, the results are sorted in descending order.</p>
     * 
     * <strong>example:</strong>
     * <p>asc</p>
     */
    @NameInMap("orderDesc")
    public String orderDesc;

    /**
     * <p>The identifier of the workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace-test-001</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ListSubscriptionAndNotifyStrategiesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListSubscriptionAndNotifyStrategiesRequest self = new ListSubscriptionAndNotifyStrategiesRequest();
        return TeaModel.build(map, self);
    }

    public ListSubscriptionAndNotifyStrategiesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListSubscriptionAndNotifyStrategiesRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ListSubscriptionAndNotifyStrategiesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListSubscriptionAndNotifyStrategiesRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public ListSubscriptionAndNotifyStrategiesRequest setOrderDesc(String orderDesc) {
        this.orderDesc = orderDesc;
        return this;
    }
    public String getOrderDesc() {
        return this.orderDesc;
    }

    public ListSubscriptionAndNotifyStrategiesRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}

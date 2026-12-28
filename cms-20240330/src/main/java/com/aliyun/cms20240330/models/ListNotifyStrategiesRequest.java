// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListNotifyStrategiesRequest extends TeaModel {
    /**
     * <p>The sort order. Valid values:</p>
     * <ul>
     * <li><strong>asc</strong>: Ascending order.</li>
     * <li><strong>desc</strong>: Descending order.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>asc</p>
     */
    @NameInMap("direction")
    public String direction;

    /**
     * <p>Specifies whether the policy is enabled.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("enable")
    public Boolean enable;

    /**
     * <p>The maximum number of results per page.</p>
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
     * <p>VGhpcy1pcy1hLXNhbXBsZQ==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The UUID of the notification policy.</p>
     * 
     * <strong>example:</strong>
     * <p>12312-31-23-123-1-23123</p>
     */
    @NameInMap("notifyStrategyId")
    public String notifyStrategyId;

    /**
     * <p>The list of notification policy IDs. The example shows only a single policy ID in string format. The current list processing logic does not use this field for filtering. To filter by ID, use notifyStrategyId.</p>
     * 
     * <strong>example:</strong>
     * <p>12312-31-23-123-1-23123</p>
     */
    @NameInMap("notifyStrategyIds")
    public String notifyStrategyIds;

    /**
     * <p>The policy name.</p>
     * 
     * <strong>example:</strong>
     * <p>Test policy</p>
     */
    @NameInMap("notifyStrategyName")
    public String notifyStrategyName;

    /**
     * <p>The field by which to sort the results. Valid values:</p>
     * <ul>
     * <li>createTime</li>
     * <li>updateTime</li>
     * <li>enable</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>enable</p>
     */
    @NameInMap("orderBy")
    public String orderBy;

    /**
     * <p>The workspace name.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace-test</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ListNotifyStrategiesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListNotifyStrategiesRequest self = new ListNotifyStrategiesRequest();
        return TeaModel.build(map, self);
    }

    public ListNotifyStrategiesRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public ListNotifyStrategiesRequest setEnable(Boolean enable) {
        this.enable = enable;
        return this;
    }
    public Boolean getEnable() {
        return this.enable;
    }

    public ListNotifyStrategiesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListNotifyStrategiesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListNotifyStrategiesRequest setNotifyStrategyId(String notifyStrategyId) {
        this.notifyStrategyId = notifyStrategyId;
        return this;
    }
    public String getNotifyStrategyId() {
        return this.notifyStrategyId;
    }

    public ListNotifyStrategiesRequest setNotifyStrategyIds(String notifyStrategyIds) {
        this.notifyStrategyIds = notifyStrategyIds;
        return this;
    }
    public String getNotifyStrategyIds() {
        return this.notifyStrategyIds;
    }

    public ListNotifyStrategiesRequest setNotifyStrategyName(String notifyStrategyName) {
        this.notifyStrategyName = notifyStrategyName;
        return this;
    }
    public String getNotifyStrategyName() {
        return this.notifyStrategyName;
    }

    public ListNotifyStrategiesRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public ListNotifyStrategiesRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}

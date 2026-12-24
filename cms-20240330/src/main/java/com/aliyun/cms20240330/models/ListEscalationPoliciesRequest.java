// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEscalationPoliciesRequest extends TeaModel {
    /**
     * <p>The sort order. Valid values: asc (ascending order) and desc (descending order). If this parameter is omitted, the results are sorted in descending order.</p>
     * 
     * <strong>example:</strong>
     * <p>desc</p>
     */
    @NameInMap("direction")
    public String direction;

    /**
     * <p>Filters policies by enabling status. Valid values:</p>
     * <ul>
     * <li>true: Enabled.</li>
     * <li>false: Disabled.
     * If this parameter is omitted, policies are not filtered by enabling status.</li>
     * </ul>
     */
    @NameInMap("enable")
    public Boolean enable;

    /**
     * <p>The maximum number of entries to return per request. Default value: 20. If you specify a non-positive number, the value is treated as 20. If you specify a number greater than 100, the value is treated as 100.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>Filters alert escalation policies by name using fuzzy match.</p>
     * 
     * <strong>example:</strong>
     * <p>Production alert</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The pagination token. You can omit this parameter in the first request. To retrieve the next page, pass the nextToken value returned in the previous response.</p>
     * 
     * <strong>example:</strong>
     * <p>ZXhhbXBsZS1jdXJzb3ItMQ==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The field by which to sort the results. Valid values: createTime (creation time), updateTime (update time), and enable (enabling status). If this parameter is omitted, the results are sorted by creation time.</p>
     * 
     * <strong>example:</strong>
     * <p>updateTime</p>
     */
    @NameInMap("orderBy")
    public String orderBy;

    /**
     * <p>The ID of the alert escalation policy. Filters alert escalation policies by ID using exact match.</p>
     * 
     * <strong>example:</strong>
     * <p>8592ef6129ce4fd7acb03584b51c726e</p>
     */
    @NameInMap("uuid")
    public String uuid;

    /**
     * <p>The name of the workspace to query.</p>
     * 
     * <strong>example:</strong>
     * <p>my-workspace</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static ListEscalationPoliciesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListEscalationPoliciesRequest self = new ListEscalationPoliciesRequest();
        return TeaModel.build(map, self);
    }

    public ListEscalationPoliciesRequest setDirection(String direction) {
        this.direction = direction;
        return this;
    }
    public String getDirection() {
        return this.direction;
    }

    public ListEscalationPoliciesRequest setEnable(Boolean enable) {
        this.enable = enable;
        return this;
    }
    public Boolean getEnable() {
        return this.enable;
    }

    public ListEscalationPoliciesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEscalationPoliciesRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ListEscalationPoliciesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListEscalationPoliciesRequest setOrderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }
    public String getOrderBy() {
        return this.orderBy;
    }

    public ListEscalationPoliciesRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

    public ListEscalationPoliciesRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}

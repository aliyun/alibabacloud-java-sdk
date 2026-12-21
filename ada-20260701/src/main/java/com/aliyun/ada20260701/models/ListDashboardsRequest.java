// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ListDashboardsRequest extends TeaModel {
    /**
     * <p>Filters dashboards by substring match on the display title. If no title is set, the URL name is used. The keyword can be up to 128 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>Revenue</p>
     */
    @NameInMap("Keyword")
    public String keyword;

    /**
     * <p>The maximum number of dashboards to return per page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>Filters dashboards by exact URL name. The name can be up to 128 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>revenue-dashboard</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The NextToken returned from the previous page. This opaque pagination token is used to retrieve the next page of data. Do not specify this parameter for the first query.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJrIjoiZGFzaGJvYXJkcyJ9.0123456789abcdef012345</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The field by which to sort the results. Valid values:</p>
     * <ul>
     * <li>UPDATED_AT: Sort by last modified time. This is the default value.</li>
     * <li>CREATED_AT: Sort by creation time.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>UPDATED_AT</p>
     */
    @NameInMap("SortBy")
    public String sortBy;

    /**
     * <p>The sort order. Valid values:</p>
     * <ul>
     * <li>DESC: Descending order. This is the default value.</li>
     * <li>ASC: Ascending order.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>DESC</p>
     */
    @NameInMap("SortOrder")
    public String sortOrder;

    public static ListDashboardsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDashboardsRequest self = new ListDashboardsRequest();
        return TeaModel.build(map, self);
    }

    public ListDashboardsRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public ListDashboardsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListDashboardsRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ListDashboardsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListDashboardsRequest setSortBy(String sortBy) {
        this.sortBy = sortBy;
        return this;
    }
    public String getSortBy() {
        return this.sortBy;
    }

    public ListDashboardsRequest setSortOrder(String sortOrder) {
        this.sortOrder = sortOrder;
        return this;
    }
    public String getSortOrder() {
        return this.sortOrder;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ListDashboardVersionsRequest extends TeaModel {
    /**
     * <p>The unique identifier of the target dashboard.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dash_0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("DashboardId")
    public String dashboardId;

    /**
     * <p>The maximum number of versions to return per page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The <code>NextToken</code> (opaque pagination token) returned from the previous page, used to retrieve earlier versions. Do not pass this parameter when querying the first page.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJrIjoidmVyc2lvbnMifQ.0123456789abcdef012345</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    public static ListDashboardVersionsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDashboardVersionsRequest self = new ListDashboardVersionsRequest();
        return TeaModel.build(map, self);
    }

    public ListDashboardVersionsRequest setDashboardId(String dashboardId) {
        this.dashboardId = dashboardId;
        return this;
    }
    public String getDashboardId() {
        return this.dashboardId;
    }

    public ListDashboardVersionsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListDashboardVersionsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}

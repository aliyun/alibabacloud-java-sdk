// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class GetDashboardExecutionResultRequest extends TeaModel {
    /**
     * <p>The unique identifier of the associated dashboard.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dash_0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("DashboardId")
    public String dashboardId;

    /**
     * <p>The query execution ID. This can be obtained from the <code>PinnedExecutionId</code> returned by <code>GetDashboard</code> when <code>IncludeContent=true</code>, or the <code>ExecutionId</code> returned by <code>ExecuteDashboardQueries</code>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dqe_exampleOpaqueExecutionToken01</p>
     */
    @NameInMap("ExecutionId")
    public String executionId;

    /**
     * <p>The maximum number of result rows to return per page. Valid values: 1 to 500. Default value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The <code>NextToken</code> (opaque pagination token) returned from the previous page. Do not specify this parameter for the first page query.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJrIjoicmVzdWx0In0.0123456789abcdef012345</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    public static GetDashboardExecutionResultRequest build(java.util.Map<String, ?> map) throws Exception {
        GetDashboardExecutionResultRequest self = new GetDashboardExecutionResultRequest();
        return TeaModel.build(map, self);
    }

    public GetDashboardExecutionResultRequest setDashboardId(String dashboardId) {
        this.dashboardId = dashboardId;
        return this;
    }
    public String getDashboardId() {
        return this.dashboardId;
    }

    public GetDashboardExecutionResultRequest setExecutionId(String executionId) {
        this.executionId = executionId;
        return this;
    }
    public String getExecutionId() {
        return this.executionId;
    }

    public GetDashboardExecutionResultRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public GetDashboardExecutionResultRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}

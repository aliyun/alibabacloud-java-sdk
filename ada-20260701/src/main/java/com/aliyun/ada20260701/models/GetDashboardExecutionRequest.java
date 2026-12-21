// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class GetDashboardExecutionRequest extends TeaModel {
    /**
     * <p>The unique identifier of the dashboard.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dash_0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("DashboardId")
    public String dashboardId;

    /**
     * <p>The ID of the query execution returned by <code>ExecuteDashboardQueries</code>.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dqe_exampleOpaqueExecutionToken01</p>
     */
    @NameInMap("ExecutionId")
    public String executionId;

    public static GetDashboardExecutionRequest build(java.util.Map<String, ?> map) throws Exception {
        GetDashboardExecutionRequest self = new GetDashboardExecutionRequest();
        return TeaModel.build(map, self);
    }

    public GetDashboardExecutionRequest setDashboardId(String dashboardId) {
        this.dashboardId = dashboardId;
        return this;
    }
    public String getDashboardId() {
        return this.dashboardId;
    }

    public GetDashboardExecutionRequest setExecutionId(String executionId) {
        this.executionId = executionId;
        return this;
    }
    public String getExecutionId() {
        return this.executionId;
    }

}

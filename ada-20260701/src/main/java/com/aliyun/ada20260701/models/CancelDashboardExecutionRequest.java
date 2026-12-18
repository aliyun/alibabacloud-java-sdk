// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class CancelDashboardExecutionRequest extends TeaModel {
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
     * <p>The ID of the query execution to be canceled.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dqe_exampleOpaqueExecutionToken01</p>
     */
    @NameInMap("ExecutionId")
    public String executionId;

    public static CancelDashboardExecutionRequest build(java.util.Map<String, ?> map) throws Exception {
        CancelDashboardExecutionRequest self = new CancelDashboardExecutionRequest();
        return TeaModel.build(map, self);
    }

    public CancelDashboardExecutionRequest setDashboardId(String dashboardId) {
        this.dashboardId = dashboardId;
        return this;
    }
    public String getDashboardId() {
        return this.dashboardId;
    }

    public CancelDashboardExecutionRequest setExecutionId(String executionId) {
        this.executionId = executionId;
        return this;
    }
    public String getExecutionId() {
        return this.executionId;
    }

}

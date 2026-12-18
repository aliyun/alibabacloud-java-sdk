// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class DeleteDashboardRequest extends TeaModel {
    /**
     * <p>The unique identifier of the dashboard to delete.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dash_0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("DashboardId")
    public String dashboardId;

    /**
     * <p>Specifies the current <code>Revision</code> of the dashboard for optimistic locking validation. If the value does not match, a <code>409 Conflict.ResourceVersion</code> error is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dash_0123456789abcdef0123456789abcdef.3</p>
     */
    @NameInMap("ExpectedRevision")
    public String expectedRevision;

    public static DeleteDashboardRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteDashboardRequest self = new DeleteDashboardRequest();
        return TeaModel.build(map, self);
    }

    public DeleteDashboardRequest setDashboardId(String dashboardId) {
        this.dashboardId = dashboardId;
        return this;
    }
    public String getDashboardId() {
        return this.dashboardId;
    }

    public DeleteDashboardRequest setExpectedRevision(String expectedRevision) {
        this.expectedRevision = expectedRevision;
        return this;
    }
    public String getExpectedRevision() {
        return this.expectedRevision;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class RestoreDashboardVersionRequest extends TeaModel {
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
     * <p>The historical version number to restore. The value is a positive integer string.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("DashboardVersion")
    public String dashboardVersion;

    /**
     * <p>The current <code>Revision</code> of the dashboard, which is passed as-is for optimistic locking validation. If the value does not match, a <code>409 Conflict.ResourceVersion</code> error is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dash_0123456789abcdef0123456789abcdef.3</p>
     */
    @NameInMap("ExpectedRevision")
    public String expectedRevision;

    public static RestoreDashboardVersionRequest build(java.util.Map<String, ?> map) throws Exception {
        RestoreDashboardVersionRequest self = new RestoreDashboardVersionRequest();
        return TeaModel.build(map, self);
    }

    public RestoreDashboardVersionRequest setDashboardId(String dashboardId) {
        this.dashboardId = dashboardId;
        return this;
    }
    public String getDashboardId() {
        return this.dashboardId;
    }

    public RestoreDashboardVersionRequest setDashboardVersion(String dashboardVersion) {
        this.dashboardVersion = dashboardVersion;
        return this;
    }
    public String getDashboardVersion() {
        return this.dashboardVersion;
    }

    public RestoreDashboardVersionRequest setExpectedRevision(String expectedRevision) {
        this.expectedRevision = expectedRevision;
        return this;
    }
    public String getExpectedRevision() {
        return this.expectedRevision;
    }

}

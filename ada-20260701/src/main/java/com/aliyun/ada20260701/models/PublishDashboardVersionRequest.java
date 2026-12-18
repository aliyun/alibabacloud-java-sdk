// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class PublishDashboardVersionRequest extends TeaModel {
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
     * <p>The version number of the dashboard to publish externally. This value is a string representing a positive integer.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("DashboardVersion")
    public String dashboardVersion;

    /**
     * <p>Pass the current Revision of the dashboard as-is for optimistic lock validation. Returns 409 Conflict.ResourceVersion if the value does not match.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dash_0123456789abcdef0123456789abcdef.2</p>
     */
    @NameInMap("ExpectedRevision")
    public String expectedRevision;

    public static PublishDashboardVersionRequest build(java.util.Map<String, ?> map) throws Exception {
        PublishDashboardVersionRequest self = new PublishDashboardVersionRequest();
        return TeaModel.build(map, self);
    }

    public PublishDashboardVersionRequest setDashboardId(String dashboardId) {
        this.dashboardId = dashboardId;
        return this;
    }
    public String getDashboardId() {
        return this.dashboardId;
    }

    public PublishDashboardVersionRequest setDashboardVersion(String dashboardVersion) {
        this.dashboardVersion = dashboardVersion;
        return this;
    }
    public String getDashboardVersion() {
        return this.dashboardVersion;
    }

    public PublishDashboardVersionRequest setExpectedRevision(String expectedRevision) {
        this.expectedRevision = expectedRevision;
        return this;
    }
    public String getExpectedRevision() {
        return this.expectedRevision;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class GetDashboardRequest extends TeaModel {
    /**
     * <p>The unique identifier of the dashboard to be queried.</p>
     * 
     * <strong>example:</strong>
     * <p>dash_0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("DashboardId")
    public String dashboardId;

    /**
     * <p>The version number of the dashboard.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("DashboardVersion")
    public String dashboardVersion;

    /**
     * <p>Specifies whether to return the version content.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("IncludeContent")
    public Boolean includeContent;

    /**
     * <p>The URL name of the dashboard.</p>
     * 
     * <strong>example:</strong>
     * <p>revenue-dashboard</p>
     */
    @NameInMap("Name")
    public String name;

    public static GetDashboardRequest build(java.util.Map<String, ?> map) throws Exception {
        GetDashboardRequest self = new GetDashboardRequest();
        return TeaModel.build(map, self);
    }

    public GetDashboardRequest setDashboardId(String dashboardId) {
        this.dashboardId = dashboardId;
        return this;
    }
    public String getDashboardId() {
        return this.dashboardId;
    }

    public GetDashboardRequest setDashboardVersion(String dashboardVersion) {
        this.dashboardVersion = dashboardVersion;
        return this;
    }
    public String getDashboardVersion() {
        return this.dashboardVersion;
    }

    public GetDashboardRequest setIncludeContent(Boolean includeContent) {
        this.includeContent = includeContent;
        return this;
    }
    public Boolean getIncludeContent() {
        return this.includeContent;
    }

    public GetDashboardRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

}

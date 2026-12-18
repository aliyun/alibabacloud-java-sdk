// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ExecuteDashboardQueriesShrinkRequest extends TeaModel {
    /**
     * <p>Default value: <code>false</code>. If this parameter is set to <code>true</code> (only allowed for <code>EDIT</code> or <code>OWNER</code>), the results are automatically pinned to the target version and the current <code>FilterValues</code> are confirmed after all queries in the batch succeed. If the target is a published version, the data for readers is updated immediately.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("AutoPin")
    public Boolean autoPin;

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
     * <p>The saved dashboard version number to which the queries to be executed belong. The value is a positive integer string.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("DashboardVersion")
    public String dashboardVersion;

    /**
     * <p>The filter value mapping used for this execution. The value is a JSON object string where the key is <code>filterId</code>. The size cannot exceed 2 MiB. If this parameter is not specified, the saved filter values of the target version are used.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;region&quot;:&quot;cn-hangzhou&quot;}</p>
     */
    @NameInMap("FilterValues")
    public String filterValues;

    /**
     * <p>The array of logical query IDs to be executed. You can specify 1 to 50 items, and duplicates are not allowed. If this parameter is omitted, all queries in the target version are executed.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;q_revenue_daily&quot;]</p>
     */
    @NameInMap("QueryIds")
    public String queryIdsShrink;

    /**
     * <p>Specifies whether to reuse pinned successful results that have identical inputs. Default value: <code>false</code>. If this parameter is set to <code>true</code> and a reuse hit occurs, the corresponding item returns <code>Status: &quot;REUSED&quot;</code>. Only pinned results are reused, and unpinned executions are not reused. The <code>READ</code> role does not reuse author results.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("ReuseSucceededResults")
    public Boolean reuseSucceededResults;

    public static ExecuteDashboardQueriesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ExecuteDashboardQueriesShrinkRequest self = new ExecuteDashboardQueriesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ExecuteDashboardQueriesShrinkRequest setAutoPin(Boolean autoPin) {
        this.autoPin = autoPin;
        return this;
    }
    public Boolean getAutoPin() {
        return this.autoPin;
    }

    public ExecuteDashboardQueriesShrinkRequest setDashboardId(String dashboardId) {
        this.dashboardId = dashboardId;
        return this;
    }
    public String getDashboardId() {
        return this.dashboardId;
    }

    public ExecuteDashboardQueriesShrinkRequest setDashboardVersion(String dashboardVersion) {
        this.dashboardVersion = dashboardVersion;
        return this;
    }
    public String getDashboardVersion() {
        return this.dashboardVersion;
    }

    public ExecuteDashboardQueriesShrinkRequest setFilterValues(String filterValues) {
        this.filterValues = filterValues;
        return this;
    }
    public String getFilterValues() {
        return this.filterValues;
    }

    public ExecuteDashboardQueriesShrinkRequest setQueryIdsShrink(String queryIdsShrink) {
        this.queryIdsShrink = queryIdsShrink;
        return this;
    }
    public String getQueryIdsShrink() {
        return this.queryIdsShrink;
    }

    public ExecuteDashboardQueriesShrinkRequest setReuseSucceededResults(Boolean reuseSucceededResults) {
        this.reuseSucceededResults = reuseSucceededResults;
        return this;
    }
    public Boolean getReuseSucceededResults() {
        return this.reuseSucceededResults;
    }

}

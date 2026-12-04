// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.rdsai20250507.models;

import com.aliyun.tea.*;

public class GetAgentUsageOverviewRequest extends TeaModel {
    /**
     * <p>The stacking dimension. Valid values: source, model, and usage_type. Default value: source.</p>
     * 
     * <strong>example:</strong>
     * <p>source</p>
     */
    @NameInMap("GroupBy")
    public String groupBy;

    /**
     * <p>The calendar month in YYYY-MM format. If omitted, the current month is queried.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12</p>
     */
    @NameInMap("Month")
    public String month;

    public static GetAgentUsageOverviewRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAgentUsageOverviewRequest self = new GetAgentUsageOverviewRequest();
        return TeaModel.build(map, self);
    }

    public GetAgentUsageOverviewRequest setGroupBy(String groupBy) {
        this.groupBy = groupBy;
        return this;
    }
    public String getGroupBy() {
        return this.groupBy;
    }

    public GetAgentUsageOverviewRequest setMonth(String month) {
        this.month = month;
        return this;
    }
    public String getMonth() {
        return this.month;
    }

}

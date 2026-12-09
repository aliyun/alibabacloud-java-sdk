// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RLJobObservabilityConfig extends TeaModel {
    /**
     * <p>Specifies whether to enable the Ray Dashboard entry point. The default value is true for the Ray backend and false for the Monarch backend. Monarch does not accept true.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("RayDashboardEnabled")
    public Boolean rayDashboardEnabled;

    /**
     * <p>Specifies whether training observability data collection is enabled. Default value: true.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("XfuseEnabled")
    public Boolean xfuseEnabled;

    public static RLJobObservabilityConfig build(java.util.Map<String, ?> map) throws Exception {
        RLJobObservabilityConfig self = new RLJobObservabilityConfig();
        return TeaModel.build(map, self);
    }

    public RLJobObservabilityConfig setRayDashboardEnabled(Boolean rayDashboardEnabled) {
        this.rayDashboardEnabled = rayDashboardEnabled;
        return this;
    }
    public Boolean getRayDashboardEnabled() {
        return this.rayDashboardEnabled;
    }

    public RLJobObservabilityConfig setXfuseEnabled(Boolean xfuseEnabled) {
        this.xfuseEnabled = xfuseEnabled;
        return this;
    }
    public Boolean getXfuseEnabled() {
        return this.xfuseEnabled;
    }

}

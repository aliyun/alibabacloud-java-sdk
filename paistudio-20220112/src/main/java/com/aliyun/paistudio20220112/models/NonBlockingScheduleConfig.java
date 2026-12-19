// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.paistudio20220112.models;

import com.aliyun.tea.*;

public class NonBlockingScheduleConfig extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Enabled")
    public Boolean enabled;

    /**
     * <strong>example:</strong>
     * <p>quota12344</p>
     */
    @NameInMap("EnabledBy")
    public String enabledBy;

    public static NonBlockingScheduleConfig build(java.util.Map<String, ?> map) throws Exception {
        NonBlockingScheduleConfig self = new NonBlockingScheduleConfig();
        return TeaModel.build(map, self);
    }

    public NonBlockingScheduleConfig setEnabled(Boolean enabled) {
        this.enabled = enabled;
        return this;
    }
    public Boolean getEnabled() {
        return this.enabled;
    }

    public NonBlockingScheduleConfig setEnabledBy(String enabledBy) {
        this.enabledBy = enabledBy;
        return this;
    }
    public String getEnabledBy() {
        return this.enabledBy;
    }

}

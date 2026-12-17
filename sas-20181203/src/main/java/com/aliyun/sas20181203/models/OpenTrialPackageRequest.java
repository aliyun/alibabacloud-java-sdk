// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class OpenTrialPackageRequest extends TeaModel {
    /**
     * <p>Specifies whether to automatically deactivate the trial plan upon expiration. Valid values: 1: Enabled. 0: Disabled. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("AutoCloseSwitch")
    public Integer autoCloseSwitch;

    public static OpenTrialPackageRequest build(java.util.Map<String, ?> map) throws Exception {
        OpenTrialPackageRequest self = new OpenTrialPackageRequest();
        return TeaModel.build(map, self);
    }

    public OpenTrialPackageRequest setAutoCloseSwitch(Integer autoCloseSwitch) {
        this.autoCloseSwitch = autoCloseSwitch;
        return this;
    }
    public Integer getAutoCloseSwitch() {
        return this.autoCloseSwitch;
    }

}

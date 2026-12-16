// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class OpenTrialPackageRequest extends TeaModel {
    /**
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

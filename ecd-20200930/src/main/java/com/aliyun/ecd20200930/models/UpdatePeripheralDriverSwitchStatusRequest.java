// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class UpdatePeripheralDriverSwitchStatusRequest extends TeaModel {
    /**
     * <p>The driver ownership type for which to set the peripheral driver switch status.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>WUYING</p>
     */
    @NameInMap("DriverOwnerType")
    public String driverOwnerType;

    /**
     * <p>The peripheral driver switch status to set. Valid values:</p>
     * <ul>
     * <li>ENABLED: Enabled.</li>
     * <li>DISABLED: Disabled.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ENABLED</p>
     */
    @NameInMap("Status")
    public String status;

    public static UpdatePeripheralDriverSwitchStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdatePeripheralDriverSwitchStatusRequest self = new UpdatePeripheralDriverSwitchStatusRequest();
        return TeaModel.build(map, self);
    }

    public UpdatePeripheralDriverSwitchStatusRequest setDriverOwnerType(String driverOwnerType) {
        this.driverOwnerType = driverOwnerType;
        return this;
    }
    public String getDriverOwnerType() {
        return this.driverOwnerType;
    }

    public UpdatePeripheralDriverSwitchStatusRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}

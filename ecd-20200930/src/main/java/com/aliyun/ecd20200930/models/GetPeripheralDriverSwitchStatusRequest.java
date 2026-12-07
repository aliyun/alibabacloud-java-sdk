// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class GetPeripheralDriverSwitchStatusRequest extends TeaModel {
    /**
     * <p>The ownership type of the peripheral driver to query.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>WUYING</p>
     */
    @NameInMap("DriverOwnerType")
    public String driverOwnerType;

    public static GetPeripheralDriverSwitchStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        GetPeripheralDriverSwitchStatusRequest self = new GetPeripheralDriverSwitchStatusRequest();
        return TeaModel.build(map, self);
    }

    public GetPeripheralDriverSwitchStatusRequest setDriverOwnerType(String driverOwnerType) {
        this.driverOwnerType = driverOwnerType;
        return this;
    }
    public String getDriverOwnerType() {
        return this.driverOwnerType;
    }

}

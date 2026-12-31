// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.push20261118.models;

import com.aliyun.tea.*;

public class CheckDevicesRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>335755388</p>
     */
    @NameInMap("AppKey")
    public Long appKey;

    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>e2b19f0842094578a123456789abcdef,a1b2c3d4e5f678901234567890abcdef</p>
     */
    @NameInMap("DeviceIds")
    public String deviceIds;

    public static CheckDevicesRequest build(java.util.Map<String, ?> map) throws Exception {
        CheckDevicesRequest self = new CheckDevicesRequest();
        return TeaModel.build(map, self);
    }

    public CheckDevicesRequest setAppKey(Long appKey) {
        this.appKey = appKey;
        return this;
    }
    public Long getAppKey() {
        return this.appKey;
    }

    public CheckDevicesRequest setDeviceIds(String deviceIds) {
        this.deviceIds = deviceIds;
        return this;
    }
    public String getDeviceIds() {
        return this.deviceIds;
    }

}

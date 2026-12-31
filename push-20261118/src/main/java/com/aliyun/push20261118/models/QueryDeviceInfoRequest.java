// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.push20261118.models;

import com.aliyun.tea.*;

public class QueryDeviceInfoRequest extends TeaModel {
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
     * <p>e2b19f0842094578a123456789abcdef</p>
     */
    @NameInMap("DeviceId")
    public String deviceId;

    public static QueryDeviceInfoRequest build(java.util.Map<String, ?> map) throws Exception {
        QueryDeviceInfoRequest self = new QueryDeviceInfoRequest();
        return TeaModel.build(map, self);
    }

    public QueryDeviceInfoRequest setAppKey(Long appKey) {
        this.appKey = appKey;
        return this;
    }
    public Long getAppKey() {
        return this.appKey;
    }

    public QueryDeviceInfoRequest setDeviceId(String deviceId) {
        this.deviceId = deviceId;
        return this;
    }
    public String getDeviceId() {
        return this.deviceId;
    }

}

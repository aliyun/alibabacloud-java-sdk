// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ice20201109.models;

import com.aliyun.tea.*;

public class CreateIpcOrderRequest extends TeaModel {
    /**
     * <p>The capability. Valid values:</p>
     * <ul>
     * <li>understand: image understanding, supporting 300 image understanding tasks per day</li>
     * <li>understand-reid: image understanding with ReID, supporting 300 image understanding tasks per day</li>
     * <li>search: search, supporting 75 searches per day</li>
     * <li>understand-search: image understanding and search, supporting 300 image understanding tasks and 75 searches per day</li>
     * <li>understand-reid-search: image understanding with ReID and search, supporting 300 image understanding tasks and 75 searches per day</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>understand</p>
     */
    @NameInMap("Capability")
    public String capability;

    /**
     * <p>The device ID.</p>
     * 
     * <strong>example:</strong>
     * <p>d123</p>
     */
    @NameInMap("DeviceId")
    public String deviceId;

    /**
     * <p>The subscription period. Valid values:</p>
     * <ul>
     * <li>month: monthly subscription, calculated as 30 days</li>
     * <li>quarter: quarterly subscription, calculated as 90 days</li>
     * <li>year: annual subscription, calculated as 365 days</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>month</p>
     */
    @NameInMap("Period")
    public String period;

    public static CreateIpcOrderRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateIpcOrderRequest self = new CreateIpcOrderRequest();
        return TeaModel.build(map, self);
    }

    public CreateIpcOrderRequest setCapability(String capability) {
        this.capability = capability;
        return this;
    }
    public String getCapability() {
        return this.capability;
    }

    public CreateIpcOrderRequest setDeviceId(String deviceId) {
        this.deviceId = deviceId;
        return this;
    }
    public String getDeviceId() {
        return this.deviceId;
    }

    public CreateIpcOrderRequest setPeriod(String period) {
        this.period = period;
        return this;
    }
    public String getPeriod() {
        return this.period;
    }

}

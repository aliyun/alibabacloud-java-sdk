// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.polardb20170801.models;

import com.aliyun.tea.*;

public class RemovePolarClawDevicePairRequest extends TeaModel {
    /**
     * <p>The application ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>pa-**************</p>
     */
    @NameInMap("ApplicationId")
    public String applicationId;

    /**
     * <p>The ID of the paired device to remove. The physical device must first initiate pairing through the PolarClaw mobile app and be approved by calling ApprovePolarClawDevicePair to appear in the Paired list returned by ListPolarClawDevicePairs. You can obtain the DeviceId from this list. Pairing initiation cannot be completed by using API calls alone.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>device-mac-789</p>
     */
    @NameInMap("DeviceId")
    public String deviceId;

    public static RemovePolarClawDevicePairRequest build(java.util.Map<String, ?> map) throws Exception {
        RemovePolarClawDevicePairRequest self = new RemovePolarClawDevicePairRequest();
        return TeaModel.build(map, self);
    }

    public RemovePolarClawDevicePairRequest setApplicationId(String applicationId) {
        this.applicationId = applicationId;
        return this;
    }
    public String getApplicationId() {
        return this.applicationId;
    }

    public RemovePolarClawDevicePairRequest setDeviceId(String deviceId) {
        this.deviceId = deviceId;
        return this;
    }
    public String getDeviceId() {
        return this.deviceId;
    }

}

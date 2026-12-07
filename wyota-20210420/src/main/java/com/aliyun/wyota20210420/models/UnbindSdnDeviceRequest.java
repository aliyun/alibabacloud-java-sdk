// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class UnbindSdnDeviceRequest extends TeaModel {
    /**
     * <p>The device identifier.</p>
     * 
     * <strong>example:</strong>
     * <p>04873D3898B51A7DF2455C1E1DC9****</p>
     */
    @NameInMap("Uuid")
    public String uuid;

    public static UnbindSdnDeviceRequest build(java.util.Map<String, ?> map) throws Exception {
        UnbindSdnDeviceRequest self = new UnbindSdnDeviceRequest();
        return TeaModel.build(map, self);
    }

    public UnbindSdnDeviceRequest setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}

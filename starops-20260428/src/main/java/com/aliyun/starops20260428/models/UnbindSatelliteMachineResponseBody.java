// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class UnbindSatelliteMachineResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UnbindSatelliteMachineResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UnbindSatelliteMachineResponseBody self = new UnbindSatelliteMachineResponseBody();
        return TeaModel.build(map, self);
    }

    public UnbindSatelliteMachineResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class RecheckSatelliteExtensionResponseBody extends TeaModel {
    /**
     * <p>The extension configuration version after the recheck request is written. You can poll GetSatelliteExtension to check the recheck result. When appliedConfigRevision is greater than or equal to this value and the state.status of the extension is no longer STARTING, the state indicates the result of this recheck. If syncStatus is OFFLINE or NO_MACHINE, the recheck is not executed, and you can stop polling.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("configRevision")
    public Long configRevision;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static RecheckSatelliteExtensionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RecheckSatelliteExtensionResponseBody self = new RecheckSatelliteExtensionResponseBody();
        return TeaModel.build(map, self);
    }

    public RecheckSatelliteExtensionResponseBody setConfigRevision(Long configRevision) {
        this.configRevision = configRevision;
        return this;
    }
    public Long getConfigRevision() {
        return this.configRevision;
    }

    public RecheckSatelliteExtensionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

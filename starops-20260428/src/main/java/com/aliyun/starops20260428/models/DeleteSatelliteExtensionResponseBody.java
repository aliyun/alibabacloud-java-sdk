// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.starops20260428.models;

import com.aliyun.tea.*;

public class DeleteSatelliteExtensionResponseBody extends TeaModel {
    /**
     * <p>The version of the extension configuration after the deletion.</p>
     * 
     * <strong>example:</strong>
     * <p>9</p>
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

    public static DeleteSatelliteExtensionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteSatelliteExtensionResponseBody self = new DeleteSatelliteExtensionResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteSatelliteExtensionResponseBody setConfigRevision(Long configRevision) {
        this.configRevision = configRevision;
        return this;
    }
    public Long getConfigRevision() {
        return this.configRevision;
    }

    public DeleteSatelliteExtensionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

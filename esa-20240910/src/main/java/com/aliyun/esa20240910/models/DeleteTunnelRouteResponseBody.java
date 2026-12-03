// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class DeleteTunnelRouteResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-1234-5678-9012-E1F2G3H4I5J6</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The status of the tunnel route.</p>
     * 
     * <strong>example:</strong>
     * <p>deleted</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The ID of the tunnel route.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567891</p>
     */
    @NameInMap("TunnelRouteId")
    public Long tunnelRouteId;

    public static DeleteTunnelRouteResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteTunnelRouteResponseBody self = new DeleteTunnelRouteResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteTunnelRouteResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DeleteTunnelRouteResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public DeleteTunnelRouteResponseBody setTunnelRouteId(Long tunnelRouteId) {
        this.tunnelRouteId = tunnelRouteId;
        return this;
    }
    public Long getTunnelRouteId() {
        return this.tunnelRouteId;
    }

}

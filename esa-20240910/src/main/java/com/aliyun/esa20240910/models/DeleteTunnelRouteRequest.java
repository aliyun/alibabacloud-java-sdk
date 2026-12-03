// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class DeleteTunnelRouteRequest extends TeaModel {
    /**
     * <p>The ID of the tunnel route. Both the route and its parent tunnel must be in the active state, and the route must not be referenced.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567891</p>
     */
    @NameInMap("TunnelRouteId")
    public Long tunnelRouteId;

    public static DeleteTunnelRouteRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteTunnelRouteRequest self = new DeleteTunnelRouteRequest();
        return TeaModel.build(map, self);
    }

    public DeleteTunnelRouteRequest setTunnelRouteId(Long tunnelRouteId) {
        this.tunnelRouteId = tunnelRouteId;
        return this;
    }
    public Long getTunnelRouteId() {
        return this.tunnelRouteId;
    }

}

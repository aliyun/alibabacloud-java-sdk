// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class GetTunnelRouteRequest extends TeaModel {
    /**
     * <p>The tunnel route ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567891</p>
     */
    @NameInMap("TunnelRouteId")
    public Long tunnelRouteId;

    public static GetTunnelRouteRequest build(java.util.Map<String, ?> map) throws Exception {
        GetTunnelRouteRequest self = new GetTunnelRouteRequest();
        return TeaModel.build(map, self);
    }

    public GetTunnelRouteRequest setTunnelRouteId(Long tunnelRouteId) {
        this.tunnelRouteId = tunnelRouteId;
        return this;
    }
    public Long getTunnelRouteId() {
        return this.tunnelRouteId;
    }

}

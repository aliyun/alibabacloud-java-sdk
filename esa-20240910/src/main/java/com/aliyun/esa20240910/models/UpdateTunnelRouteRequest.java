// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class UpdateTunnelRouteRequest extends TeaModel {
    /**
     * <p>The description of the tunnel route. The description can be up to 512 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Production cluster</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The ID of the tunnel route. Both the route and its parent tunnel must be in the active state.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567891</p>
     */
    @NameInMap("TunnelRouteId")
    public Long tunnelRouteId;

    public static UpdateTunnelRouteRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateTunnelRouteRequest self = new UpdateTunnelRouteRequest();
        return TeaModel.build(map, self);
    }

    public UpdateTunnelRouteRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateTunnelRouteRequest setTunnelRouteId(Long tunnelRouteId) {
        this.tunnelRouteId = tunnelRouteId;
        return this;
    }
    public Long getTunnelRouteId() {
        return this.tunnelRouteId;
    }

}

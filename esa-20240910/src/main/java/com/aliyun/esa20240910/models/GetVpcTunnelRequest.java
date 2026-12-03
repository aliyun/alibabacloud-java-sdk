// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class GetVpcTunnelRequest extends TeaModel {
    /**
     * <p>The VPC tunnel ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890</p>
     */
    @NameInMap("VpcTunnelId")
    public Long vpcTunnelId;

    public static GetVpcTunnelRequest build(java.util.Map<String, ?> map) throws Exception {
        GetVpcTunnelRequest self = new GetVpcTunnelRequest();
        return TeaModel.build(map, self);
    }

    public GetVpcTunnelRequest setVpcTunnelId(Long vpcTunnelId) {
        this.vpcTunnelId = vpcTunnelId;
        return this;
    }
    public Long getVpcTunnelId() {
        return this.vpcTunnelId;
    }

}

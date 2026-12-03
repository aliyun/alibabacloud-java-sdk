// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class DeleteVpcTunnelRequest extends TeaModel {
    /**
     * <p>The ID of the VPC tunnel. The tunnel must be in the active state, and its routes must not be referenced by DNS records or source address pools.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890</p>
     */
    @NameInMap("VpcTunnelId")
    public Long vpcTunnelId;

    public static DeleteVpcTunnelRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteVpcTunnelRequest self = new DeleteVpcTunnelRequest();
        return TeaModel.build(map, self);
    }

    public DeleteVpcTunnelRequest setVpcTunnelId(Long vpcTunnelId) {
        this.vpcTunnelId = vpcTunnelId;
        return this;
    }
    public Long getVpcTunnelId() {
        return this.vpcTunnelId;
    }

}

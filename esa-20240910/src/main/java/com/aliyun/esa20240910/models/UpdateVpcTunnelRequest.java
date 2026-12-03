// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class UpdateVpcTunnelRequest extends TeaModel {
    /**
     * <p>The description of the VPC tunnel. The description can be up to 512 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Office VPC back-to-origin tunnel</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The ID of the VPC tunnel.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890</p>
     */
    @NameInMap("VpcTunnelId")
    public Long vpcTunnelId;

    public static UpdateVpcTunnelRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateVpcTunnelRequest self = new UpdateVpcTunnelRequest();
        return TeaModel.build(map, self);
    }

    public UpdateVpcTunnelRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateVpcTunnelRequest setVpcTunnelId(Long vpcTunnelId) {
        this.vpcTunnelId = vpcTunnelId;
        return this;
    }
    public Long getVpcTunnelId() {
        return this.vpcTunnelId;
    }

}

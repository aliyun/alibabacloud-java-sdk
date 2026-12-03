// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class CreateVpcTunnelShrinkRequest extends TeaModel {
    /**
     * <p>The description. The description can be up to 512 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>Office VPC back-to-origin tunnel</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The name of the VPC tunnel. The name must be 1 to 128 characters in length, start with a letter, and contain only letters, digits, underscores, and hyphens.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>my-vpc-tunnel</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The list of tunnel routes. You can specify 1 to 20 routes.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Routes")
    public String routesShrink;

    public static CreateVpcTunnelShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateVpcTunnelShrinkRequest self = new CreateVpcTunnelShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateVpcTunnelShrinkRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateVpcTunnelShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateVpcTunnelShrinkRequest setRoutesShrink(String routesShrink) {
        this.routesShrink = routesShrink;
        return this;
    }
    public String getRoutesShrink() {
        return this.routesShrink;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class CreateVpcTunnelRequest extends TeaModel {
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
    public java.util.List<CreateVpcTunnelRequestRoutes> routes;

    public static CreateVpcTunnelRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateVpcTunnelRequest self = new CreateVpcTunnelRequest();
        return TeaModel.build(map, self);
    }

    public CreateVpcTunnelRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateVpcTunnelRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateVpcTunnelRequest setRoutes(java.util.List<CreateVpcTunnelRequestRoutes> routes) {
        this.routes = routes;
        return this;
    }
    public java.util.List<CreateVpcTunnelRequestRoutes> getRoutes() {
        return this.routes;
    }

    public static class CreateVpcTunnelRequestRoutes extends TeaModel {
        /**
         * <p>The description. The description can be up to 512 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Production cluster</p>
         */
        @NameInMap("Description")
        public String description;

        /**
         * <p>The identifier of the cloud resource. For ECS, ALB, NLB, CLB, and ENI, specify the instance ID, which can be up to 128 characters in length. For OSS, specify the bucket name, which can be up to 128 characters in length. For IpTarget, specify the destination IP address in the VPC, which can be up to 64 characters in length. For VpcDomain, specify the resolvable domain name in the VPC. For RDS, specify the internal network endpoint of ApsaraDB RDS, which can be up to 256 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>i-bp1xxxxxxxx</p>
         */
        @NameInMap("Endpoint")
        public String endpoint;

        /**
         * <p>The region where the cloud resource resides.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("Region")
        public String region;

        /**
         * <p>The type of the cloud resource.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ECS</p>
         */
        @NameInMap("Type")
        public String type;

        /**
         * <p>The list of vSwitch IDs. For IpTarget, VpcDomain, and RDS, you must specify 1 to 8 vSwitch IDs, each 1 to 64 characters in length. For other types, you can only omit this parameter or pass an empty array.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;vsw-bp1xxxxxxxx&quot;]</p>
         */
        @NameInMap("VSwitchIds")
        public java.util.List<String> vSwitchIds;

        /**
         * <p>The VPC ID. This parameter is required only when Type is set to IpTarget, VpcDomain, or RDS.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-bp1xxxxxxxx</p>
         */
        @NameInMap("VpcId")
        public String vpcId;

        public static CreateVpcTunnelRequestRoutes build(java.util.Map<String, ?> map) throws Exception {
            CreateVpcTunnelRequestRoutes self = new CreateVpcTunnelRequestRoutes();
            return TeaModel.build(map, self);
        }

        public CreateVpcTunnelRequestRoutes setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateVpcTunnelRequestRoutes setEndpoint(String endpoint) {
            this.endpoint = endpoint;
            return this;
        }
        public String getEndpoint() {
            return this.endpoint;
        }

        public CreateVpcTunnelRequestRoutes setRegion(String region) {
            this.region = region;
            return this;
        }
        public String getRegion() {
            return this.region;
        }

        public CreateVpcTunnelRequestRoutes setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

        public CreateVpcTunnelRequestRoutes setVSwitchIds(java.util.List<String> vSwitchIds) {
            this.vSwitchIds = vSwitchIds;
            return this;
        }
        public java.util.List<String> getVSwitchIds() {
            return this.vSwitchIds;
        }

        public CreateVpcTunnelRequestRoutes setVpcId(String vpcId) {
            this.vpcId = vpcId;
            return this;
        }
        public String getVpcId() {
            return this.vpcId;
        }

    }

}

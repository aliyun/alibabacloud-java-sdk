// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class CreateTunnelRouteRequest extends TeaModel {
    /**
     * <p>The description. It can be up to 512 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>Production cluster</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The cloud resource identifier. For ECS, ALB, NLB, CLB, and ENI, this is the instance ID, up to 128 characters in length. For OSS, this is the bucket name, up to 128 characters in length. For IpTarget, this is the destination IP address in the VPC, up to 64 characters in length. For VpcDomain, this is the domain name that can be parsed in the VPC. For RDS, this is the internal endpoint of ApsaraDB RDS, up to 256 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>i-bp1xxxxxxxx</p>
     */
    @NameInMap("Endpoint")
    public String endpoint;

    /**
     * <p>The region where the cloud resource is located.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("Region")
    public String region;

    /**
     * <p>The cloud resource type.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>ECS</p>
     */
    @NameInMap("Type")
    public String type;

    /**
     * <p>The vSwitch IDs. For IpTarget, VpcDomain, and RDS, you must specify 1 to 8 vSwitch IDs, each 1 to 64 characters in length. For other types, you can only omit this parameter or pass an empty array.</p>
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

    /**
     * <p>The VPC tunnel ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890</p>
     */
    @NameInMap("VpcTunnelId")
    public Long vpcTunnelId;

    public static CreateTunnelRouteRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateTunnelRouteRequest self = new CreateTunnelRouteRequest();
        return TeaModel.build(map, self);
    }

    public CreateTunnelRouteRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateTunnelRouteRequest setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }
    public String getEndpoint() {
        return this.endpoint;
    }

    public CreateTunnelRouteRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public CreateTunnelRouteRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

    public CreateTunnelRouteRequest setVSwitchIds(java.util.List<String> vSwitchIds) {
        this.vSwitchIds = vSwitchIds;
        return this;
    }
    public java.util.List<String> getVSwitchIds() {
        return this.vSwitchIds;
    }

    public CreateTunnelRouteRequest setVpcId(String vpcId) {
        this.vpcId = vpcId;
        return this;
    }
    public String getVpcId() {
        return this.vpcId;
    }

    public CreateTunnelRouteRequest setVpcTunnelId(Long vpcTunnelId) {
        this.vpcTunnelId = vpcTunnelId;
        return this;
    }
    public Long getVpcTunnelId() {
        return this.vpcTunnelId;
    }

}

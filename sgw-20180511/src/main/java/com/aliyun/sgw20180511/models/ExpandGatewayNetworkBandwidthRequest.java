// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class ExpandGatewayNetworkBandwidthRequest extends TeaModel {
    /**
     * <p>The ID of the gateway.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-000eg44nmxbsfwbv****</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>The new network bandwidth. Unit: Mbit/s. Valid values: a value that is greater than the current bandwidth up to 200.</p>
     * <blockquote>
     * <ul>
     * <li>This parameter is required.</li>
     * <li>The peak bandwidth is for reference only and does not indicate a service level agreement (SLA). It specifies the upper limit of the bandwidth.</li>
     * </ul>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("NewNetworkBandwidth")
    public Integer newNetworkBandwidth;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static ExpandGatewayNetworkBandwidthRequest build(java.util.Map<String, ?> map) throws Exception {
        ExpandGatewayNetworkBandwidthRequest self = new ExpandGatewayNetworkBandwidthRequest();
        return TeaModel.build(map, self);
    }

    public ExpandGatewayNetworkBandwidthRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public ExpandGatewayNetworkBandwidthRequest setNewNetworkBandwidth(Integer newNetworkBandwidth) {
        this.newNetworkBandwidth = newNetworkBandwidth;
        return this;
    }
    public Integer getNewNetworkBandwidth() {
        return this.newNetworkBandwidth;
    }

    public ExpandGatewayNetworkBandwidthRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}

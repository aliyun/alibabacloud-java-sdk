// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DeployGatewayRequest extends TeaModel {
    /**
     * <p>The gateway class. Valid values:</p>
     * <ul>
     * <li>Basic</li>
     * <li>Standard</li>
     * <li>Enhanced</li>
     * <li>Advanced</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Basic</p>
     */
    @NameInMap("GatewayClass")
    public String gatewayClass;

    /**
     * <p>The ID of the gateway.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-0001xv7je3580031y***</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static DeployGatewayRequest build(java.util.Map<String, ?> map) throws Exception {
        DeployGatewayRequest self = new DeployGatewayRequest();
        return TeaModel.build(map, self);
    }

    public DeployGatewayRequest setGatewayClass(String gatewayClass) {
        this.gatewayClass = gatewayClass;
        return this;
    }
    public String getGatewayClass() {
        return this.gatewayClass;
    }

    public DeployGatewayRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public DeployGatewayRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}

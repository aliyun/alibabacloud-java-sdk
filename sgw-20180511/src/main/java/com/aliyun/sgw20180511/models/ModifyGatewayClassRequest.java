// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class ModifyGatewayClassRequest extends TeaModel {
    /**
     * <p>The target specification for the gateway upgrade. You can call the DescribeGatewayModificationClasses operation to query the specifications to which the gateway can be upgraded. Valid values:</p>
     * <ul>
     * <li><p>Basic: Basic.</p>
     * </li>
     * <li><p>Standard: Standard.</p>
     * </li>
     * <li><p>Enhanced: Enhanced.</p>
     * </li>
     * <li><p>Advanced: Advanced.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Enhanced</p>
     */
    @NameInMap("GatewayClass")
    public String gatewayClass;

    /**
     * <p>The gateway ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-0001xv7580031yzun***</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static ModifyGatewayClassRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyGatewayClassRequest self = new ModifyGatewayClassRequest();
        return TeaModel.build(map, self);
    }

    public ModifyGatewayClassRequest setGatewayClass(String gatewayClass) {
        this.gatewayClass = gatewayClass;
        return this;
    }
    public String getGatewayClass() {
        return this.gatewayClass;
    }

    public ModifyGatewayClassRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public ModifyGatewayClassRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}

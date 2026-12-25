// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class ModifyGatewayRequest extends TeaModel {
    /**
     * <p>The new description of the gateway. The description can be 0 to 255 characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>For testing</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The ID of the gateway.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-0001xv7je3580031y***</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>The new name of the gateway. The name must be 1 to 60 characters in length. It can contain uppercase letters, lowercase letters, Chinese characters, digits, periods (.), underscores (_), or hyphens (-). The name must start with an uppercase letter, a lowercase letter, or a Chinese character.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>alex***</p>
     */
    @NameInMap("Name")
    public String name;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static ModifyGatewayRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyGatewayRequest self = new ModifyGatewayRequest();
        return TeaModel.build(map, self);
    }

    public ModifyGatewayRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public ModifyGatewayRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public ModifyGatewayRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public ModifyGatewayRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class AddSharesToExpressSyncRequest extends TeaModel {
    /**
     * <p>The ID of the express synchronization group.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sync-0001xv7je357xn8tr***</p>
     */
    @NameInMap("ExpressSyncId")
    public String expressSyncId;

    /**
     * <p>The names of the gateway shares. You can add multiple shares. The value is in JSON format. Example: {&quot;GatewayId1&quot;:&quot;Share1,Share2&quot;,&quot;GatewayId2&quot;:&quot;Share1,Share2&quot;}.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;gw-000gwgp0j3jp8cb3t***&quot;:&quot;share1,share2&quot;,&quot;gw-0001b2otnkdzte62j***&quot;:&quot;weekly&quot;}</p>
     */
    @NameInMap("GatewayShares")
    public String gatewayShares;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static AddSharesToExpressSyncRequest build(java.util.Map<String, ?> map) throws Exception {
        AddSharesToExpressSyncRequest self = new AddSharesToExpressSyncRequest();
        return TeaModel.build(map, self);
    }

    public AddSharesToExpressSyncRequest setExpressSyncId(String expressSyncId) {
        this.expressSyncId = expressSyncId;
        return this;
    }
    public String getExpressSyncId() {
        return this.expressSyncId;
    }

    public AddSharesToExpressSyncRequest setGatewayShares(String gatewayShares) {
        this.gatewayShares = gatewayShares;
        return this;
    }
    public String getGatewayShares() {
        return this.gatewayShares;
    }

    public AddSharesToExpressSyncRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}

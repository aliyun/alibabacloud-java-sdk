// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class RemoveSharesFromExpressSyncRequest extends TeaModel {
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
     * <p>The names of the gateway shares. You can delete multiple shares. The JSON format is:</p>
     * <ul>
     * <li>{&quot;Gateway ID 1&quot;:&quot;Share 1,Share 2&quot;,&quot;Gateway ID 2&quot;:&quot;Share 1,Share 2&quot;}</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;gw-000gwgp0j3jp8cb3t***&quot;:&quot;share1,share2&quot;,&quot;gw-0001b2otnkdzte62j***&quot;:&quot;weekly&quot;}</p>
     */
    @NameInMap("GatewayShares")
    public String gatewayShares;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static RemoveSharesFromExpressSyncRequest build(java.util.Map<String, ?> map) throws Exception {
        RemoveSharesFromExpressSyncRequest self = new RemoveSharesFromExpressSyncRequest();
        return TeaModel.build(map, self);
    }

    public RemoveSharesFromExpressSyncRequest setExpressSyncId(String expressSyncId) {
        this.expressSyncId = expressSyncId;
        return this;
    }
    public String getExpressSyncId() {
        return this.expressSyncId;
    }

    public RemoveSharesFromExpressSyncRequest setGatewayShares(String gatewayShares) {
        this.gatewayShares = gatewayShares;
        return this;
    }
    public String getGatewayShares() {
        return this.gatewayShares;
    }

    public RemoveSharesFromExpressSyncRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}

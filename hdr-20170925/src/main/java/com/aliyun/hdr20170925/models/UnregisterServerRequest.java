// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class UnregisterServerRequest extends TeaModel {
    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>The ID of the protected server.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>sr-000jf20efavec47ucq5g</p>
     */
    @NameInMap("ServerId")
    public String serverId;

    public static UnregisterServerRequest build(java.util.Map<String, ?> map) throws Exception {
        UnregisterServerRequest self = new UnregisterServerRequest();
        return TeaModel.build(map, self);
    }

    public UnregisterServerRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public UnregisterServerRequest setServerId(String serverId) {
        this.serverId = serverId;
        return this;
    }
    public String getServerId() {
        return this.serverId;
    }

}

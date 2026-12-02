// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.hdr20170925.models;

import com.aliyun.tea.*;

public class ReversedDisableReplicationRequest extends TeaModel {
    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>ID of the protected server.</p>
     * 
     * <strong>example:</strong>
     * <p>sr-000cm9ax8sh2i6pc16u9</p>
     */
    @NameInMap("ServerId")
    public String serverId;

    public static ReversedDisableReplicationRequest build(java.util.Map<String, ?> map) throws Exception {
        ReversedDisableReplicationRequest self = new ReversedDisableReplicationRequest();
        return TeaModel.build(map, self);
    }

    public ReversedDisableReplicationRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public ReversedDisableReplicationRequest setServerId(String serverId) {
        this.serverId = serverId;
        return this;
    }
    public String getServerId() {
        return this.serverId;
    }

}

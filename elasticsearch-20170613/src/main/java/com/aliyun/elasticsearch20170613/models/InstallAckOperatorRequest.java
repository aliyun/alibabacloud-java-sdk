// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.elasticsearch20170613.models;

import com.aliyun.tea.*;

public class InstallAckOperatorRequest extends TeaModel {
    /**
     * <p>The client token that is used to ensure the idempotence of the request. You can use the client to generate the token, but you must ensure that it is unique across different requests. The token can be up to 64 ASCII characters in length.</p>
     * 
     * <strong>example:</strong>
     * <p>5A2CFF0E-5718-45B5-9D4D-70B3FF****</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>This operation installs the ACK Operator by using the cluster ID in the path and does not require a request body.</p>
     * 
     * <strong>example:</strong>
     * <p>Empty</p>
     */
    @NameInMap("body")
    public String body;

    public static InstallAckOperatorRequest build(java.util.Map<String, ?> map) throws Exception {
        InstallAckOperatorRequest self = new InstallAckOperatorRequest();
        return TeaModel.build(map, self);
    }

    public InstallAckOperatorRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public InstallAckOperatorRequest setBody(String body) {
        this.body = body;
        return this;
    }
    public String getBody() {
        return this.body;
    }

}

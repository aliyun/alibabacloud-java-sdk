// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeAccountConfigRequest extends TeaModel {
    /**
     * <p><strong>[Deprecated]</strong>.</p>
     * 
     * <strong>example:</strong>
     * <p>gw-000hy2wefifsxau8****</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static DescribeAccountConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeAccountConfigRequest self = new DescribeAccountConfigRequest();
        return TeaModel.build(map, self);
    }

    public DescribeAccountConfigRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public DescribeAccountConfigRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}

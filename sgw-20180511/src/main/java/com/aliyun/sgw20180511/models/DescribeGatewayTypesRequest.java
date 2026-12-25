// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DescribeGatewayTypesRequest extends TeaModel {
    /**
     * <p>The location of the gateway. Valid values:</p>
     * <ul>
     * <li>Cloud: a cloud gateway.</li>
     * <li>On_Premise: an on-premises gateway.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Cloud</p>
     */
    @NameInMap("GatewayLocation")
    public String gatewayLocation;

    @NameInMap("SecurityToken")
    public String securityToken;

    public static DescribeGatewayTypesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeGatewayTypesRequest self = new DescribeGatewayTypesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeGatewayTypesRequest setGatewayLocation(String gatewayLocation) {
        this.gatewayLocation = gatewayLocation;
        return this;
    }
    public String getGatewayLocation() {
        return this.gatewayLocation;
    }

    public DescribeGatewayTypesRequest setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

}

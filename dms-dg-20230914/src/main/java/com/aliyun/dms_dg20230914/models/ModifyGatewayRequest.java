// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_dg20230914.models;

import com.aliyun.tea.*;

public class ModifyGatewayRequest extends TeaModel {
    /**
     * <p>The gateway description.</p>
     * 
     * <strong>example:</strong>
     * <p>DG_Test</p>
     */
    @NameInMap("GatewayDesc")
    public String gatewayDesc;

    /**
     * <p>The gateway ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dg-nmz841r7b681****</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>The gateway name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("GatewayName")
    public String gatewayName;

    public static ModifyGatewayRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyGatewayRequest self = new ModifyGatewayRequest();
        return TeaModel.build(map, self);
    }

    public ModifyGatewayRequest setGatewayDesc(String gatewayDesc) {
        this.gatewayDesc = gatewayDesc;
        return this;
    }
    public String getGatewayDesc() {
        return this.gatewayDesc;
    }

    public ModifyGatewayRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public ModifyGatewayRequest setGatewayName(String gatewayName) {
        this.gatewayName = gatewayName;
        return this;
    }
    public String getGatewayName() {
        return this.gatewayName;
    }

}

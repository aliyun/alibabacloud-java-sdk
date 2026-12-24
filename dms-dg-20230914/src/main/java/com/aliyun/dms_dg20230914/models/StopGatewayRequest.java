// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_dg20230914.models;

import com.aliyun.tea.*;

public class StopGatewayRequest extends TeaModel {
    /**
     * <p>The ID of the gateway.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dg-nmz841r7b681****</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    /**
     * <p>The ID of the gateway node instance.</p>
     * 
     * <strong>example:</strong>
     * <p>dg-node-hvsGB7qVCaaW****-v-0</p>
     */
    @NameInMap("GatewayInstanceId")
    public String gatewayInstanceId;

    public static StopGatewayRequest build(java.util.Map<String, ?> map) throws Exception {
        StopGatewayRequest self = new StopGatewayRequest();
        return TeaModel.build(map, self);
    }

    public StopGatewayRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

    public StopGatewayRequest setGatewayInstanceId(String gatewayInstanceId) {
        this.gatewayInstanceId = gatewayInstanceId;
        return this;
    }
    public String getGatewayInstanceId() {
        return this.gatewayInstanceId;
    }

}

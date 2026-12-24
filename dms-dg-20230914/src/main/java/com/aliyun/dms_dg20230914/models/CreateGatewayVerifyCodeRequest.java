// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_dg20230914.models;

import com.aliyun.tea.*;

public class CreateGatewayVerifyCodeRequest extends TeaModel {
    /**
     * <p>The gateway ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dg-8e0j08630s08****</p>
     */
    @NameInMap("GatewayId")
    public String gatewayId;

    public static CreateGatewayVerifyCodeRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateGatewayVerifyCodeRequest self = new CreateGatewayVerifyCodeRequest();
        return TeaModel.build(map, self);
    }

    public CreateGatewayVerifyCodeRequest setGatewayId(String gatewayId) {
        this.gatewayId = gatewayId;
        return this;
    }
    public String getGatewayId() {
        return this.gatewayId;
    }

}

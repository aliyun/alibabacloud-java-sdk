// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class ChangeGatewayChargeTypeRequest extends TeaModel {
    /**
     * <p>The target billing method. Only PREPAY is supported. The subscription period is fixed at one month and auto-renewal is disabled.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>PREPAY</p>
     */
    @NameInMap("chargeType")
    public String chargeType;

    public static ChangeGatewayChargeTypeRequest build(java.util.Map<String, ?> map) throws Exception {
        ChangeGatewayChargeTypeRequest self = new ChangeGatewayChargeTypeRequest();
        return TeaModel.build(map, self);
    }

    public ChangeGatewayChargeTypeRequest setChargeType(String chargeType) {
        this.chargeType = chargeType;
        return this;
    }
    public String getChargeType() {
        return this.chargeType;
    }

}

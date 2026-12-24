// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_dg20230914.models;

import com.aliyun.tea.*;

public class CreateGatewayRequest extends TeaModel {
    /**
     * <p>The description of the gateway, such as its purpose.</p>
     * 
     * <strong>example:</strong>
     * <p>DG_Test</p>
     */
    @NameInMap("GatewayDesc")
    public String gatewayDesc;

    /**
     * <p>The name of the gateway.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>DG</p>
     */
    @NameInMap("GatewayName")
    public String gatewayName;

    /**
     * <p>The region where the new gateway is located.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static CreateGatewayRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateGatewayRequest self = new CreateGatewayRequest();
        return TeaModel.build(map, self);
    }

    public CreateGatewayRequest setGatewayDesc(String gatewayDesc) {
        this.gatewayDesc = gatewayDesc;
        return this;
    }
    public String getGatewayDesc() {
        return this.gatewayDesc;
    }

    public CreateGatewayRequest setGatewayName(String gatewayName) {
        this.gatewayName = gatewayName;
        return this;
    }
    public String getGatewayName() {
        return this.gatewayName;
    }

    public CreateGatewayRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}

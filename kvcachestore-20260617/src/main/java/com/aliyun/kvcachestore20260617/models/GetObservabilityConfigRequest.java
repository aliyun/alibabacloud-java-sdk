// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.kvcachestore20260617.models;

import com.aliyun.tea.*;

public class GetObservabilityConfigRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>HAGSHGAS-JHLAH-KH*^K</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static GetObservabilityConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        GetObservabilityConfigRequest self = new GetObservabilityConfigRequest();
        return TeaModel.build(map, self);
    }

    public GetObservabilityConfigRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public GetObservabilityConfigRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}

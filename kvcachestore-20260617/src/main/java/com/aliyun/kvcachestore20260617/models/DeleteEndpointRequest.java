// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.kvcachestore20260617.models;

import com.aliyun.tea.*;

public class DeleteEndpointRequest extends TeaModel {
    /**
     * <p>The pool ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>kvcs-pool-xxx</p>
     */
    @NameInMap("PoolId")
    public String poolId;

    /**
     * <p>The user-side PrivateLink endpoint ID. If this parameter is omitted, the latest record in the pool is located, including deleted records. An idempotent success response is returned for already deleted records. This covers scenarios where creation failed and no ID was generated.</p>
     * 
     * <strong>example:</strong>
     * <p>ep-xxx</p>
     */
    @NameInMap("PrivatelinkEndpointId")
    public String privatelinkEndpointId;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static DeleteEndpointRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteEndpointRequest self = new DeleteEndpointRequest();
        return TeaModel.build(map, self);
    }

    public DeleteEndpointRequest setPoolId(String poolId) {
        this.poolId = poolId;
        return this;
    }
    public String getPoolId() {
        return this.poolId;
    }

    public DeleteEndpointRequest setPrivatelinkEndpointId(String privatelinkEndpointId) {
        this.privatelinkEndpointId = privatelinkEndpointId;
        return this;
    }
    public String getPrivatelinkEndpointId() {
        return this.privatelinkEndpointId;
    }

    public DeleteEndpointRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}

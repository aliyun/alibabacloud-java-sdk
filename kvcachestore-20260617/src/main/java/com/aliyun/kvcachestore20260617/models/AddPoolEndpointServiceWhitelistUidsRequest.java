// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.kvcachestore20260617.models;

import com.aliyun.tea.*;

public class AddPoolEndpointServiceWhitelistUidsRequest extends TeaModel {
    /**
     * <p>The list of user account UIDs to add to the endpoint service whitelist. You can specify up to 19 UIDs, and the total number of UIDs in the whitelist cannot exceed 19 after you deduplicate and merge them. This operation uses append semantics (not overwrite): UIDs that are already in the whitelist are idempotently skipped. For cross-account access, add the UID of the target computing account. After the configuration takes effect, the user account can create an endpoint for this pool. The acceptance is returned via synchronization, and the actual effect converges through asynchronous orchestration.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("EndpointServiceWhitelistUids")
    public java.util.List<String> endpointServiceWhitelistUids;

    /**
     * <p>The ID of the pool to which you want to add the whitelist.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>kvcs-pool-xxx</p>
     */
    @NameInMap("PoolId")
    public String poolId;

    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static AddPoolEndpointServiceWhitelistUidsRequest build(java.util.Map<String, ?> map) throws Exception {
        AddPoolEndpointServiceWhitelistUidsRequest self = new AddPoolEndpointServiceWhitelistUidsRequest();
        return TeaModel.build(map, self);
    }

    public AddPoolEndpointServiceWhitelistUidsRequest setEndpointServiceWhitelistUids(java.util.List<String> endpointServiceWhitelistUids) {
        this.endpointServiceWhitelistUids = endpointServiceWhitelistUids;
        return this;
    }
    public java.util.List<String> getEndpointServiceWhitelistUids() {
        return this.endpointServiceWhitelistUids;
    }

    public AddPoolEndpointServiceWhitelistUidsRequest setPoolId(String poolId) {
        this.poolId = poolId;
        return this;
    }
    public String getPoolId() {
        return this.poolId;
    }

    public AddPoolEndpointServiceWhitelistUidsRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}

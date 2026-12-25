// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.kvcachestore20260617.models;

import com.aliyun.tea.*;

public class UpdatePoolRequest extends TeaModel {
    /**
     * <p>The new description of the pool. If you do not specify this parameter, the description is not modified. The description must be 2 to 256 characters in length and cannot start with http:// or https://.</p>
     * 
     * <strong>example:</strong>
     * <p>newDescXXX</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The new name of the pool. If you do not specify this parameter, the name is not modified. The name must be 2 to 128 characters in length and can contain Unicode letters (such as English and Chinese characters) and digits. It can also contain colons (:), underscores (_), periods (.), and hyphens (-). It cannot start with http:// or https://.</p>
     * 
     * <strong>example:</strong>
     * <p>newNameXXX</p>
     */
    @NameInMap("Name")
    public String name;

    /**
     * <p>The ID of the pool to be modified.</p>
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

    public static UpdatePoolRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdatePoolRequest self = new UpdatePoolRequest();
        return TeaModel.build(map, self);
    }

    public UpdatePoolRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdatePoolRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public UpdatePoolRequest setPoolId(String poolId) {
        this.poolId = poolId;
        return this;
    }
    public String getPoolId() {
        return this.poolId;
    }

    public UpdatePoolRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}

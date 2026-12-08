// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class GetSupabaseProjectSpecRequest extends TeaModel {
    /**
     * <p>The region ID. Specifies the region for the query or operation.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static GetSupabaseProjectSpecRequest build(java.util.Map<String, ?> map) throws Exception {
        GetSupabaseProjectSpecRequest self = new GetSupabaseProjectSpecRequest();
        return TeaModel.build(map, self);
    }

    public GetSupabaseProjectSpecRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}

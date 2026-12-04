// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListVswZonesByRegionRequest extends TeaModel {
    /**
     * <p>The ID of the region to query. If omitted, the region of the current request is used.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("regionId")
    public String regionId;

    public static ListVswZonesByRegionRequest build(java.util.Map<String, ?> map) throws Exception {
        ListVswZonesByRegionRequest self = new ListVswZonesByRegionRequest();
        return TeaModel.build(map, self);
    }

    public ListVswZonesByRegionRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}

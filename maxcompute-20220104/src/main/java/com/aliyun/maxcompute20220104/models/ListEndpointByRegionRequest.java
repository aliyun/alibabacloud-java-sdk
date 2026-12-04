// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListEndpointByRegionRequest extends TeaModel {
    /**
     * <p>The ID of the MaxCompute region to query. If omitted, the region in the request context is used.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("region")
    public String region;

    public static ListEndpointByRegionRequest build(java.util.Map<String, ?> map) throws Exception {
        ListEndpointByRegionRequest self = new ListEndpointByRegionRequest();
        return TeaModel.build(map, self);
    }

    public ListEndpointByRegionRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

}

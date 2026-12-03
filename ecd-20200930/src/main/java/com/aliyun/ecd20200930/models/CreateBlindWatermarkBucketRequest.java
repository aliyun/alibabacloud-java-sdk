// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class CreateBlindWatermarkBucketRequest extends TeaModel {
    /**
     * <p>The region ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static CreateBlindWatermarkBucketRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateBlindWatermarkBucketRequest self = new CreateBlindWatermarkBucketRequest();
        return TeaModel.build(map, self);
    }

    public CreateBlindWatermarkBucketRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}

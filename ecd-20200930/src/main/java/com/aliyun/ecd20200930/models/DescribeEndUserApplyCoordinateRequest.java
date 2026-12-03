// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class DescribeEndUserApplyCoordinateRequest extends TeaModel {
    /**
     * <p>The region ID. You can call the <a href="https://next.api.aliyun.com/document/ecd/2020-09-30/DescribeRegions">DescribeRegions</a> operation to query the list of regions supported by WUYING Workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static DescribeEndUserApplyCoordinateRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeEndUserApplyCoordinateRequest self = new DescribeEndUserApplyCoordinateRequest();
        return TeaModel.build(map, self);
    }

    public DescribeEndUserApplyCoordinateRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}

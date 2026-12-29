// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20220616.models;

import com.aliyun.tea.*;

public class ListRdUsersRequest extends TeaModel {
    /**
     * <p>The region of the data management center for Threat Analysis. Select the region of the data management center based on the region where your assets reside. Valid values:</p>
     * <ul>
     * <li>cn-hangzhou: Assets reside in the Chinese mainland and Hong Kong (China).</li>
     * <li>ap-southeast-1: Assets reside in regions outside China.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    public static ListRdUsersRequest build(java.util.Map<String, ?> map) throws Exception {
        ListRdUsersRequest self = new ListRdUsersRequest();
        return TeaModel.build(map, self);
    }

    public ListRdUsersRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}

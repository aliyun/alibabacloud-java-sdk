// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class ApproveOsMigrationRequest extends TeaModel {
    /**
     * <p>This parameter is required.</p>
     */
    @NameInMap("DesktopId")
    public String desktopId;

    @NameInMap("RegionId")
    public String regionId;

    public static ApproveOsMigrationRequest build(java.util.Map<String, ?> map) throws Exception {
        ApproveOsMigrationRequest self = new ApproveOsMigrationRequest();
        return TeaModel.build(map, self);
    }

    public ApproveOsMigrationRequest setDesktopId(String desktopId) {
        this.desktopId = desktopId;
        return this;
    }
    public String getDesktopId() {
        return this.desktopId;
    }

    public ApproveOsMigrationRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}

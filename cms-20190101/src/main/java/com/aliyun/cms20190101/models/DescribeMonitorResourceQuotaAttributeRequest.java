// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeMonitorResourceQuotaAttributeRequest extends TeaModel {
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>Specifies whether the response includes the used quotas. Valid values:</p>
     * <ul>
     * <li>true (default): The used quotas are included.</li>
     * <li>false: The used quotas are not included.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ShowUsed")
    public Boolean showUsed;

    public static DescribeMonitorResourceQuotaAttributeRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeMonitorResourceQuotaAttributeRequest self = new DescribeMonitorResourceQuotaAttributeRequest();
        return TeaModel.build(map, self);
    }

    public DescribeMonitorResourceQuotaAttributeRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public DescribeMonitorResourceQuotaAttributeRequest setShowUsed(Boolean showUsed) {
        this.showUsed = showUsed;
        return this;
    }
    public Boolean getShowUsed() {
        return this.showUsed;
    }

}

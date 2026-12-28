// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DescribeAlertStrategyRelationAttributeRequest extends TeaModel {
    /**
     * <p>The name of the alert rule for which to query the association.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs-demo-cpu-001</p>
     */
    @NameInMap("AlertName")
    public String alertName;

    @NameInMap("RegionId")
    public String regionId;

    public static DescribeAlertStrategyRelationAttributeRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeAlertStrategyRelationAttributeRequest self = new DescribeAlertStrategyRelationAttributeRequest();
        return TeaModel.build(map, self);
    }

    public DescribeAlertStrategyRelationAttributeRequest setAlertName(String alertName) {
        this.alertName = alertName;
        return this;
    }
    public String getAlertName() {
        return this.alertName;
    }

    public DescribeAlertStrategyRelationAttributeRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}

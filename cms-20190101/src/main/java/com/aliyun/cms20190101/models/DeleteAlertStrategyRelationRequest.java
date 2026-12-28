// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class DeleteAlertStrategyRelationRequest extends TeaModel {
    /**
     * <p>The name of the alert to be dissociated from the notification policy.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs-demo-cpu-001</p>
     */
    @NameInMap("AlertName")
    public String alertName;

    @NameInMap("RegionId")
    public String regionId;

    public static DeleteAlertStrategyRelationRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteAlertStrategyRelationRequest self = new DeleteAlertStrategyRelationRequest();
        return TeaModel.build(map, self);
    }

    public DeleteAlertStrategyRelationRequest setAlertName(String alertName) {
        this.alertName = alertName;
        return this;
    }
    public String getAlertName() {
        return this.alertName;
    }

    public DeleteAlertStrategyRelationRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

}

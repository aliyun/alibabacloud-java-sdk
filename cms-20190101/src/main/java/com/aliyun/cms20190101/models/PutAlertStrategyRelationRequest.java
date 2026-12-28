// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class PutAlertStrategyRelationRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>c2d519a4-82ef-4fa3-9b76-6d89e2af3147</p>
     */
    @NameInMap("AlertName")
    public String alertName;

    @NameInMap("RegionId")
    public String regionId;

    /**
     * <strong>example:</strong>
     * <p>a85cf0de7b5042cf91e368c97b026be4</p>
     */
    @NameInMap("StrategyUuid")
    public String strategyUuid;

    public static PutAlertStrategyRelationRequest build(java.util.Map<String, ?> map) throws Exception {
        PutAlertStrategyRelationRequest self = new PutAlertStrategyRelationRequest();
        return TeaModel.build(map, self);
    }

    public PutAlertStrategyRelationRequest setAlertName(String alertName) {
        this.alertName = alertName;
        return this;
    }
    public String getAlertName() {
        return this.alertName;
    }

    public PutAlertStrategyRelationRequest setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public PutAlertStrategyRelationRequest setStrategyUuid(String strategyUuid) {
        this.strategyUuid = strategyUuid;
        return this;
    }
    public String getStrategyUuid() {
        return this.strategyUuid;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class AlertStrategyRelation extends TeaModel {
    /**
     * <p>The name of the alert rule.</p>
     * 
     * <strong>example:</strong>
     * <p>ecs-demo-cpu-001</p>
     */
    @NameInMap("AlertName")
    public String alertName;

    /**
     * <p>The UUID of the notification policy.</p>
     * 
     * <strong>example:</strong>
     * <p>a85cf0de7b5042cf91e368c97b026be4</p>
     */
    @NameInMap("StrategyUuid")
    public String strategyUuid;

    public static AlertStrategyRelation build(java.util.Map<String, ?> map) throws Exception {
        AlertStrategyRelation self = new AlertStrategyRelation();
        return TeaModel.build(map, self);
    }

    public AlertStrategyRelation setAlertName(String alertName) {
        this.alertName = alertName;
        return this;
    }
    public String getAlertName() {
        return this.alertName;
    }

    public AlertStrategyRelation setStrategyUuid(String strategyUuid) {
        this.strategyUuid = strategyUuid;
        return this;
    }
    public String getStrategyUuid() {
        return this.strategyUuid;
    }

}

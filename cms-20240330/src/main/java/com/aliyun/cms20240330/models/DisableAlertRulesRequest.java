// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DisableAlertRulesRequest extends TeaModel {
    /**
     * <p>The list of alert rule IDs.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("alertRuleIds")
    public java.util.List<String> alertRuleIds;

    /**
     * <p>The partition key of the target alert rules. If you specify a partition key, the operation searches for the rules to disable by alert rule ID and partition key. If you omit or leave this parameter empty, the operation searches for the rules by alert rule ID.</p>
     * 
     * <strong>example:</strong>
     * <p>it-pk-20261201T093000</p>
     */
    @NameInMap("partitionKey")
    public String partitionKey;

    public static DisableAlertRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        DisableAlertRulesRequest self = new DisableAlertRulesRequest();
        return TeaModel.build(map, self);
    }

    public DisableAlertRulesRequest setAlertRuleIds(java.util.List<String> alertRuleIds) {
        this.alertRuleIds = alertRuleIds;
        return this;
    }
    public java.util.List<String> getAlertRuleIds() {
        return this.alertRuleIds;
    }

    public DisableAlertRulesRequest setPartitionKey(String partitionKey) {
        this.partitionKey = partitionKey;
        return this;
    }
    public String getPartitionKey() {
        return this.partitionKey;
    }

}

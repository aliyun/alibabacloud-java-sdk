// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnableAlertRulesRequest extends TeaModel {
    /**
     * <p>The list of unique IDs of the alert rules.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("alertRuleIds")
    public java.util.List<String> alertRuleIds;

    /**
     * <p>The partition key to which the alert rules belong. If you specify a non-blank value, the system searches for each rule ID in alertRuleIds and matches the partition key in the rule record. If you omit this parameter or specify a blank value, the system searches only by rule ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("partitionKey")
    public String partitionKey;

    public static EnableAlertRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        EnableAlertRulesRequest self = new EnableAlertRulesRequest();
        return TeaModel.build(map, self);
    }

    public EnableAlertRulesRequest setAlertRuleIds(java.util.List<String> alertRuleIds) {
        this.alertRuleIds = alertRuleIds;
        return this;
    }
    public java.util.List<String> getAlertRuleIds() {
        return this.alertRuleIds;
    }

    public EnableAlertRulesRequest setPartitionKey(String partitionKey) {
        this.partitionKey = partitionKey;
        return this;
    }
    public String getPartitionKey() {
        return this.partitionKey;
    }

}

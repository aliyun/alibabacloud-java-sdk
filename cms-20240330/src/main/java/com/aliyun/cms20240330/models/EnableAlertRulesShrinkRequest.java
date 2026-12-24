// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnableAlertRulesShrinkRequest extends TeaModel {
    /**
     * <p>The list of unique IDs of the alert rules.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("alertRuleIds")
    public String alertRuleIdsShrink;

    /**
     * <p>The partition key to which the alert rules belong. If you specify a non-blank value, the system searches for each rule ID in alertRuleIds and matches the partition key in the rule record. If you omit this parameter or specify a blank value, the system searches only by rule ID.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("partitionKey")
    public String partitionKey;

    public static EnableAlertRulesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        EnableAlertRulesShrinkRequest self = new EnableAlertRulesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public EnableAlertRulesShrinkRequest setAlertRuleIdsShrink(String alertRuleIdsShrink) {
        this.alertRuleIdsShrink = alertRuleIdsShrink;
        return this;
    }
    public String getAlertRuleIdsShrink() {
        return this.alertRuleIdsShrink;
    }

    public EnableAlertRulesShrinkRequest setPartitionKey(String partitionKey) {
        this.partitionKey = partitionKey;
        return this;
    }
    public String getPartitionKey() {
        return this.partitionKey;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteAlertRulesShrinkRequest extends TeaModel {
    /**
     * <p>The list of alert rule IDs.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("alertRuleIds")
    public String alertRuleIdsShrink;

    /**
     * <p>The partition key of the alert rules to delete. If you specify a partition key, the operation searches for and deletes the rules within the partition based on the alertRuleIds parameter. If you omit this parameter, the operation searches for the rules to delete based on the alertRuleIds parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>it-pk-20260115T093000</p>
     */
    @NameInMap("partitionKey")
    public String partitionKey;

    public static DeleteAlertRulesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteAlertRulesShrinkRequest self = new DeleteAlertRulesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public DeleteAlertRulesShrinkRequest setAlertRuleIdsShrink(String alertRuleIdsShrink) {
        this.alertRuleIdsShrink = alertRuleIdsShrink;
        return this;
    }
    public String getAlertRuleIdsShrink() {
        return this.alertRuleIdsShrink;
    }

    public DeleteAlertRulesShrinkRequest setPartitionKey(String partitionKey) {
        this.partitionKey = partitionKey;
        return this;
    }
    public String getPartitionKey() {
        return this.partitionKey;
    }

}

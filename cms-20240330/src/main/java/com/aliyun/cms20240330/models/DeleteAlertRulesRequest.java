// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteAlertRulesRequest extends TeaModel {
    /**
     * <p>The list of alert rule IDs.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("alertRuleIds")
    public java.util.List<String> alertRuleIds;

    /**
     * <p>The partition key of the alert rules to be deleted. If a partition key is specified, the operation searches for and deletes the rules based on alertRuleIds within the partition. If this parameter is omitted, the operation searches for the rules to be deleted based on alertRuleIds.</p>
     * 
     * <strong>example:</strong>
     * <p>it-pk-20260115T093000</p>
     */
    @NameInMap("partitionKey")
    public String partitionKey;

    public static DeleteAlertRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteAlertRulesRequest self = new DeleteAlertRulesRequest();
        return TeaModel.build(map, self);
    }

    public DeleteAlertRulesRequest setAlertRuleIds(java.util.List<String> alertRuleIds) {
        this.alertRuleIds = alertRuleIds;
        return this;
    }
    public java.util.List<String> getAlertRuleIds() {
        return this.alertRuleIds;
    }

    public DeleteAlertRulesRequest setPartitionKey(String partitionKey) {
        this.partitionKey = partitionKey;
        return this;
    }
    public String getPartitionKey() {
        return this.partitionKey;
    }

}

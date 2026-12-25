// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteSasContainerWebDefenseRuleRequest extends TeaModel {
    /**
     * <p>The ID of the member account in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>Call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The rule ID.</p>
     * <blockquote>
     * <p>You can call the ListContainerWebDefenseRule operation to obtain this parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>400597</p>
     */
    @NameInMap("RuleId")
    public Long ruleId;

    public static DeleteSasContainerWebDefenseRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteSasContainerWebDefenseRuleRequest self = new DeleteSasContainerWebDefenseRuleRequest();
        return TeaModel.build(map, self);
    }

    public DeleteSasContainerWebDefenseRuleRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DeleteSasContainerWebDefenseRuleRequest setRuleId(Long ruleId) {
        this.ruleId = ruleId;
        return this;
    }
    public Long getRuleId() {
        return this.ruleId;
    }

}

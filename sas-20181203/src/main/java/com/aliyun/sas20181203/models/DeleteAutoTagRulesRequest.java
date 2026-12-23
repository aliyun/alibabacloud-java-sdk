// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteAutoTagRulesRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The IDs of the rules. Separate multiple IDs with commas (,).</p>
     * <blockquote>
     * <p>Call the <a href="~~ListAutoTagRules~~">ListAutoTagRules</a> operation to obtain this parameter.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2331,56,5644</p>
     */
    @NameInMap("RuleIdList")
    public String ruleIdList;

    public static DeleteAutoTagRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteAutoTagRulesRequest self = new DeleteAutoTagRulesRequest();
        return TeaModel.build(map, self);
    }

    public DeleteAutoTagRulesRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public DeleteAutoTagRulesRequest setRuleIdList(String ruleIdList) {
        this.ruleIdList = ruleIdList;
        return this;
    }
    public String getRuleIdList() {
        return this.ruleIdList;
    }

}

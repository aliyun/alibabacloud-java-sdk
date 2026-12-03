// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class SetHttpDDoSAttackRuleActionRequest extends TeaModel {
    /**
     * <p>The action of the rule. Valid values:</p>
     * <ul>
     * <li><p><strong>deny</strong>: Blocks the request.</p>
     * </li>
     * <li><p><strong>js</strong>: Performs a JavaScript challenge.</p>
     * </li>
     * <li><p><strong>observe</strong>: Monitors the request.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>js</p>
     */
    @NameInMap("RuleAction")
    public String ruleAction;

    /**
     * <p>The IDs of the rules to be managed. Separate multiple IDs with commas (,).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeHttpDDoSAttackRules~~">DescribeHttpDDoSAttackRules</a> operation to query the IDs.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>100000</p>
     */
    @NameInMap("RuleIds")
    public String ruleIds;

    /**
     * <p>The ID of the site. You can call the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation to query the ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456****</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    public static SetHttpDDoSAttackRuleActionRequest build(java.util.Map<String, ?> map) throws Exception {
        SetHttpDDoSAttackRuleActionRequest self = new SetHttpDDoSAttackRuleActionRequest();
        return TeaModel.build(map, self);
    }

    public SetHttpDDoSAttackRuleActionRequest setRuleAction(String ruleAction) {
        this.ruleAction = ruleAction;
        return this;
    }
    public String getRuleAction() {
        return this.ruleAction;
    }

    public SetHttpDDoSAttackRuleActionRequest setRuleIds(String ruleIds) {
        this.ruleIds = ruleIds;
        return this;
    }
    public String getRuleIds() {
        return this.ruleIds;
    }

    public SetHttpDDoSAttackRuleActionRequest setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

}

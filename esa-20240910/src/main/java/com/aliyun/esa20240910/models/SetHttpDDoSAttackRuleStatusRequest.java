// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class SetHttpDDoSAttackRuleStatusRequest extends TeaModel {
    /**
     * <p>The IDs of the rules to be managed. Separate multiple IDs with commas (,).</p>
     * <blockquote>
     * <p>You can call the <a href="~~DescribeHttpDDoSAttackRules~~">DescribeHttpDDoSAttackRules</a> operation to obtain the rule IDs.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>87570</p>
     */
    @NameInMap("RuleIds")
    public String ruleIds;

    /**
     * <p>The ID of the site. You can obtain the ID by calling the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation.</p>
     * <blockquote>
     * <p>The site must use the Enterprise Edition plan and pass the DDoS version check. Otherwise, the API returns the 403 SiteIdDDoSVersionCheckFailed error (DDoS version check failed for the site) or the 400 ErrSiteIdNoteEnterprise error (the site does not use the Enterprise Edition plan and cannot use this feature. Upgrade the site to the Enterprise Edition plan).</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456****</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    /**
     * <p>The status of the rule. Valid values:</p>
     * <ul>
     * <li><strong>on</strong>: Enabled.</li>
     * <li><strong>off</strong>: Disabled.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>on</p>
     */
    @NameInMap("Status")
    public String status;

    public static SetHttpDDoSAttackRuleStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        SetHttpDDoSAttackRuleStatusRequest self = new SetHttpDDoSAttackRuleStatusRequest();
        return TeaModel.build(map, self);
    }

    public SetHttpDDoSAttackRuleStatusRequest setRuleIds(String ruleIds) {
        this.ruleIds = ruleIds;
        return this;
    }
    public String getRuleIds() {
        return this.ruleIds;
    }

    public SetHttpDDoSAttackRuleStatusRequest setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

    public SetHttpDDoSAttackRuleStatusRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class BatchCreateWafRulesShrinkRequest extends TeaModel {
    /**
     * <p>The list of rule configurations, which specifies the detailed configuration of each rule.</p>
     * <p><strong>Required subfields for each phase</strong> (only applicable to the two phases supported by this batch operation):</p>
     * <ul>
     * <li>http_anti_scan: You must provide Type and at least one of ManagedList or RateLimit.</li>
     * <li>http_bot: You must provide configurations related to advanced bots. The subfields are subject to the WafRuleConfig data structure definition.</li>
     * </ul>
     * <blockquote>
     * <p>Note: Other phases such as http_custom and http_whitelist cannot use this batch operation. Use the single-item operation CreateWafRule instead. The subfield constraints are subject to the single-item operation documentation.</p>
     * </blockquote>
     * <blockquote>
     * <p>Notice: If Configs is missing or subfields are missing, the service returns InvalidParameter(400) or Rule.Config.Malformed.</p>
     * </blockquote>
     */
    @NameInMap("Configs")
    public String configsShrink;

    /**
     * <p>The execution phase of the WAF rule. This <strong>batch operation only supports</strong> the following two phases. For other phases, use the single-item operations CreateWafRule or UpdateWafRule:</p>
     * <ul>
     * <li>http_anti_scan: Scan protection rules.</li>
     * <li>http_bot: Advanced bots.</li>
     * </ul>
     * <blockquote>
     * <p>Note: The http_anti_scan and http_bot phases <strong>only support batch creation</strong>. The single-item operation CreateWafRule does not accept these two values. Conversely, other phases (such as http_custom and http_whitelist) can only be created by using the single-item operation and cannot use this batch operation.</p>
     * </blockquote>
     * <p><strong>Required constraint</strong>: Although this parameter is marked as optional (required: false) in the specification, it <strong>must be provided</strong> when you call this batch operation. If it is not provided, the service returns InvalidParameter(400).</p>
     * <p><strong>Edition prerequisite</strong>: http_anti_scan requires the site to have the <strong>High edition or higher</strong>. Calls from the Basic edition return Phase.HttpAntiScan.NotSupport. Verify the site edition before you call the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>http_anti_scan</p>
     */
    @NameInMap("Phase")
    public String phase;

    /**
     * <p>The ID of the WAF ruleset. You can obtain the ruleset ID by calling the <a href="https://help.aliyun.com/document_detail/2878359.html">ListWafRulesets</a> operation.</p>
     * 
     * <strong>example:</strong>
     * <p>10000001</p>
     */
    @NameInMap("RulesetId")
    public Long rulesetId;

    /**
     * <p>The shared configuration for multiple rules, which specifies the common attributes of the rules.</p>
     * <p><strong>Conditionally required</strong>: Although this parameter is marked as optional (required: false) in the specification, it is <strong>actually required</strong> when Phase is set to http_anti_scan. If it is not provided, the service returns InvalidParameter(400).</p>
     * <p><strong>Subfield requirements</strong>: In the http_anti_scan phase, Shared must include shared fields such as Name (rule name) and Action (rule action). For other phases, the required subfields of Shared depend on the specific phase.</p>
     */
    @NameInMap("Shared")
    public String sharedShrink;

    /**
     * <p>The site ID. You can obtain the site ID by calling the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    /**
     * <p>The version number of the site configuration. For sites with configuration version management enabled, you can use this parameter to specify the site version where the configuration takes effect. Default value: 0.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("SiteVersion")
    public Integer siteVersion;

    public static BatchCreateWafRulesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchCreateWafRulesShrinkRequest self = new BatchCreateWafRulesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public BatchCreateWafRulesShrinkRequest setConfigsShrink(String configsShrink) {
        this.configsShrink = configsShrink;
        return this;
    }
    public String getConfigsShrink() {
        return this.configsShrink;
    }

    public BatchCreateWafRulesShrinkRequest setPhase(String phase) {
        this.phase = phase;
        return this;
    }
    public String getPhase() {
        return this.phase;
    }

    public BatchCreateWafRulesShrinkRequest setRulesetId(Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }
    public Long getRulesetId() {
        return this.rulesetId;
    }

    public BatchCreateWafRulesShrinkRequest setSharedShrink(String sharedShrink) {
        this.sharedShrink = sharedShrink;
        return this;
    }
    public String getSharedShrink() {
        return this.sharedShrink;
    }

    public BatchCreateWafRulesShrinkRequest setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

    public BatchCreateWafRulesShrinkRequest setSiteVersion(Integer siteVersion) {
        this.siteVersion = siteVersion;
        return this;
    }
    public Integer getSiteVersion() {
        return this.siteVersion;
    }

}

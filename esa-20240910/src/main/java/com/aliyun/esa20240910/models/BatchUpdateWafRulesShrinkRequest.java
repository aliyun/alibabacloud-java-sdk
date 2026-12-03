// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class BatchUpdateWafRulesShrinkRequest extends TeaModel {
    /**
     * <p>The list of rule configurations, which specifies the detailed configuration of each rule.</p>
     * <p><strong>Required sub-fields for each phase</strong> (applicable only to the two phases supported by this batch operation):</p>
     * <ul>
     * <li><code>http_anti_scan</code>: You must provide <code>Type</code>, and at least one of <code>ManagedList</code> or <code>RateLimit</code>.</li>
     * <li><code>http_bot</code>: You must provide configurations related to advanced bot management. The sub-fields are subject to the definition of the <code>WafRuleConfig</code> data structure.</li>
     * </ul>
     * <blockquote>
     * <p>Note: Other phases such as <code>http_custom</code> and <code>http_whitelist</code> cannot be updated by using this batch operation. Use the single-rule operation <code>UpdateWafRule</code> instead. The sub-field constraints are subject to the documentation of the single-rule operation.</p>
     * </blockquote>
     * <blockquote>
     * <p>Note: If <code>Configs</code> is empty or sub-fields are missing, the server returns an <code>InvalidParameter(400)</code> or <code>Rule.Config.Malformed</code> error.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>10000001</p>
     */
    @NameInMap("Configs")
    public String configsShrink;

    /**
     * <p>The execution phase of WAF rules. This <strong>batch operation supports only</strong> the following two phases. For other phases, use the single-rule operation <code>UpdateWafRule</code>:</p>
     * <ul>
     * <li><code>http_anti_scan</code>: scan protection rules</li>
     * <li><code>http_bot</code>: advanced bot management rules</li>
     * </ul>
     * <blockquote>
     * <p>Note: The <code>http_anti_scan</code> and <code>http_bot</code> phases <strong>support only batch updates</strong>. The single-rule operation <code>UpdateWafRule</code> does not accept these two values. Conversely, other phases (such as <code>http_custom</code> and <code>http_whitelist</code>) can only be updated by using the single-rule operation and cannot be updated by using this batch operation.</p>
     * </blockquote>
     * <p><strong>Required constraint</strong>: Although this parameter is marked as optional (required: false) in the specification, it <strong>must be specified</strong> when you call this batch operation. The server cannot determine the target rule set without the Phase parameter. If this parameter is not provided, an <code>InvalidParameter(400)</code> error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>http_anti_scan</p>
     */
    @NameInMap("Phase")
    public String phase;

    /**
     * <p>The ID of the WAF rule set. You can obtain the ID by calling the <a href="https://help.aliyun.com/document_detail/2878359.html">ListWafRulesets</a> operation.</p>
     * 
     * <strong>example:</strong>
     * <p>10000001</p>
     */
    @NameInMap("RulesetId")
    public Long rulesetId;

    /**
     * <p>The shared configuration for multiple rules, which specifies the common properties of multiple rules.</p>
     * <p><strong>Conditional requirement</strong>: Although this parameter is marked as optional (required: false) in the specification, it is <strong>actually required</strong> when <code>Phase</code> is set to <code>http_anti_scan</code>. If this parameter is not provided, the server returns an <code>InvalidParameter(400)</code> error.</p>
     * <p><strong>Sub-field requirements</strong>: In the <code>http_anti_scan</code> phase, the Shared parameter must include shared fields such as <code>Name</code> (rule name), <code>Expression</code> (match expression), and <code>Action</code> (rule action). For other phases, the required sub-fields of Shared depend on the specific phase.</p>
     */
    @NameInMap("Shared")
    public String sharedShrink;

    /**
     * <p>The ID of the site. You can obtain the ID by calling the <a href="https://help.aliyun.com/document_detail/2850189.html">ListSites</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("SiteId")
    public Long siteId;

    /**
     * <p>The version number of the site configuration. For sites with configuration version management enabled, you can use this parameter to specify the site version for which the configuration takes effect. Default value: 0.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("SiteVersion")
    public Integer siteVersion;

    public static BatchUpdateWafRulesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchUpdateWafRulesShrinkRequest self = new BatchUpdateWafRulesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public BatchUpdateWafRulesShrinkRequest setConfigsShrink(String configsShrink) {
        this.configsShrink = configsShrink;
        return this;
    }
    public String getConfigsShrink() {
        return this.configsShrink;
    }

    public BatchUpdateWafRulesShrinkRequest setPhase(String phase) {
        this.phase = phase;
        return this;
    }
    public String getPhase() {
        return this.phase;
    }

    public BatchUpdateWafRulesShrinkRequest setRulesetId(Long rulesetId) {
        this.rulesetId = rulesetId;
        return this;
    }
    public Long getRulesetId() {
        return this.rulesetId;
    }

    public BatchUpdateWafRulesShrinkRequest setSharedShrink(String sharedShrink) {
        this.sharedShrink = sharedShrink;
        return this;
    }
    public String getSharedShrink() {
        return this.sharedShrink;
    }

    public BatchUpdateWafRulesShrinkRequest setSiteId(Long siteId) {
        this.siteId = siteId;
        return this;
    }
    public Long getSiteId() {
        return this.siteId;
    }

    public BatchUpdateWafRulesShrinkRequest setSiteVersion(Integer siteVersion) {
        this.siteVersion = siteVersion;
        return this;
    }
    public Integer getSiteVersion() {
        return this.siteVersion;
    }

}

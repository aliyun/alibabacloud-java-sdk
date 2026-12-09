// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class UpdateFirewallPolicyShrinkRequest extends TeaModel {
    /**
     * <p>The description of the firewall policy.</p>
     * 
     * <strong>example:</strong>
     * <p>firewall1</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The firewall policy ID.</p>
     * 
     * <strong>example:</strong>
     * <p>fw-xxx</p>
     */
    @NameInMap("FirewallPolicyId")
    public String firewallPolicyId;

    /**
     * <p>The array of firewall policy rules.</p>
     */
    @NameInMap("FirewallRules")
    public String firewallRulesShrink;

    /**
     * <p>The firewall policy name.</p>
     * 
     * <strong>example:</strong>
     * <p>firewall1</p>
     */
    @NameInMap("Name")
    public String name;

    public static UpdateFirewallPolicyShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateFirewallPolicyShrinkRequest self = new UpdateFirewallPolicyShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateFirewallPolicyShrinkRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public UpdateFirewallPolicyShrinkRequest setFirewallPolicyId(String firewallPolicyId) {
        this.firewallPolicyId = firewallPolicyId;
        return this;
    }
    public String getFirewallPolicyId() {
        return this.firewallPolicyId;
    }

    public UpdateFirewallPolicyShrinkRequest setFirewallRulesShrink(String firewallRulesShrink) {
        this.firewallRulesShrink = firewallRulesShrink;
        return this;
    }
    public String getFirewallRulesShrink() {
        return this.firewallRulesShrink;
    }

    public UpdateFirewallPolicyShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

}

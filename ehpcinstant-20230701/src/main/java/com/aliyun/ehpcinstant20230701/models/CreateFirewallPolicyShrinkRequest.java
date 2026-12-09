// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class CreateFirewallPolicyShrinkRequest extends TeaModel {
    /**
     * <p>The description of the firewall policy.</p>
     * 
     * <strong>example:</strong>
     * <p>firewall1</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The array of firewall rules.</p>
     */
    @NameInMap("FirewallRules")
    public String firewallRulesShrink;

    /**
     * <p>The firewall Policy Name.</p>
     * 
     * <strong>example:</strong>
     * <p>firewall1</p>
     */
    @NameInMap("Name")
    public String name;

    public static CreateFirewallPolicyShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateFirewallPolicyShrinkRequest self = new CreateFirewallPolicyShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateFirewallPolicyShrinkRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateFirewallPolicyShrinkRequest setFirewallRulesShrink(String firewallRulesShrink) {
        this.firewallRulesShrink = firewallRulesShrink;
        return this;
    }
    public String getFirewallRulesShrink() {
        return this.firewallRulesShrink;
    }

    public CreateFirewallPolicyShrinkRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

}

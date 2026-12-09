// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class DescribeFirewallPolicyRequest extends TeaModel {
    /**
     * <p>The ID of the firewall policy.</p>
     * 
     * <strong>example:</strong>
     * <p>fw-xxx</p>
     */
    @NameInMap("FirewallPolicyId")
    public String firewallPolicyId;

    public static DescribeFirewallPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeFirewallPolicyRequest self = new DescribeFirewallPolicyRequest();
        return TeaModel.build(map, self);
    }

    public DescribeFirewallPolicyRequest setFirewallPolicyId(String firewallPolicyId) {
        this.firewallPolicyId = firewallPolicyId;
        return this;
    }
    public String getFirewallPolicyId() {
        return this.firewallPolicyId;
    }

}

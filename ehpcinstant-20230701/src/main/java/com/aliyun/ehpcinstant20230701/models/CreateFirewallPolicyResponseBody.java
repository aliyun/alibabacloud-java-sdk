// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class CreateFirewallPolicyResponseBody extends TeaModel {
    /**
     * <p>The ID of the firewall policy.</p>
     * 
     * <strong>example:</strong>
     * <p>fw-xxx</p>
     */
    @NameInMap("FirewallPolicyId")
    public String firewallPolicyId;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>04F0F334-1335-436C-A1D7-6C044FE7****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateFirewallPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateFirewallPolicyResponseBody self = new CreateFirewallPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateFirewallPolicyResponseBody setFirewallPolicyId(String firewallPolicyId) {
        this.firewallPolicyId = firewallPolicyId;
        return this;
    }
    public String getFirewallPolicyId() {
        return this.firewallPolicyId;
    }

    public CreateFirewallPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class UpdateSessionNetworkConfig extends TeaModel {
    /**
     * <p>Allowed outbound destinations. Entries may be IP addresses, CIDR blocks, exact domains, or domains with a left-most wildcard label such as *.example.com. Allow rules take precedence over deny rules.</p>
     */
    @NameInMap("allowOut")
    public java.util.List<String> allowOut;

    /**
     * <p>Denied outbound destinations. Entries accept the same IP, CIDR, and domain formats as allowOut. A matching allow rule takes precedence over a deny rule.</p>
     */
    @NameInMap("denyOut")
    public java.util.List<String> denyOut;

    /**
     * <p>Updates OAuth provider options and user identity for an existing managed identity. Supports m2mOptions, userFederationOptions, userToken and userId through oauth. Workload identity name and role settings cannot be updated.</p>
     */
    @NameInMap("managedIdentity")
    public UpdateSessionManagedIdentityConfig managedIdentity;

    /**
     * <p>The request transform rules configured by exact target host. If omitted, existing rules are retained. An empty object clears the rules, and a non-empty object replaces them entirely. Null is not supported. transform.headers and transform.headerValueReplacements are supported.</p>
     */
    @NameInMap("rules")
    public java.util.Map<String, java.util.List<SessionNetworkRule>> rules;

    public static UpdateSessionNetworkConfig build(java.util.Map<String, ?> map) throws Exception {
        UpdateSessionNetworkConfig self = new UpdateSessionNetworkConfig();
        return TeaModel.build(map, self);
    }

    public UpdateSessionNetworkConfig setAllowOut(java.util.List<String> allowOut) {
        this.allowOut = allowOut;
        return this;
    }
    public java.util.List<String> getAllowOut() {
        return this.allowOut;
    }

    public UpdateSessionNetworkConfig setDenyOut(java.util.List<String> denyOut) {
        this.denyOut = denyOut;
        return this;
    }
    public java.util.List<String> getDenyOut() {
        return this.denyOut;
    }

    public UpdateSessionNetworkConfig setManagedIdentity(UpdateSessionManagedIdentityConfig managedIdentity) {
        this.managedIdentity = managedIdentity;
        return this;
    }
    public UpdateSessionManagedIdentityConfig getManagedIdentity() {
        return this.managedIdentity;
    }

    public UpdateSessionNetworkConfig setRules(java.util.Map<String, java.util.List<SessionNetworkRule>> rules) {
        this.rules = rules;
        return this;
    }
    public java.util.Map<String, java.util.List<SessionNetworkRule>> getRules() {
        return this.rules;
    }

}

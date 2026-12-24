// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class CreateSessionNetworkConfig extends TeaModel {
    /**
     * <p>Allowed outbound destinations. Entries may be IP addresses, CIDR blocks, exact domains, or domains with a left-most wildcard label such as *.example.com. Allow rules take precedence over deny rules.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;api.example.com&quot;,&quot;10.0.0.0/8&quot;]</p>
     */
    @NameInMap("allowOut")
    public java.util.List<String> allowOut;

    /**
     * <p>Specifies whether unauthenticated public traffic is allowed on the session ingress path. This parameter can only be set during creation. If omitted, the server default is used.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("allowPublicTraffic")
    public Boolean allowPublicTraffic;

    /**
     * <p>Denied outbound destinations. Entries accept the same IP, CIDR, and domain formats as allowOut. A matching allow rule takes precedence over a deny rule.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;blocked.example.com&quot;,&quot;192.168.0.0/16&quot;]</p>
     */
    @NameInMap("denyOut")
    public java.util.List<String> denyOut;

    /**
     * <p>Managed identity configuration supplied at session creation, including the workload identity, signing settings, and optional OAuth configuration. This declaration is not echoed in Session responses.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;workloadIdentityName&quot;:&quot;example-workload&quot;,&quot;role&quot;:{&quot;failStrategy&quot;:&quot;Block&quot;,&quot;domains&quot;:[&quot;*.aliyuncs.com&quot;]}}</p>
     */
    @NameInMap("managedIdentity")
    public CreateSessionManagedIdentityConfig managedIdentity;

    /**
     * <p>The literal Host header value used when forwarding incoming requests to the sandbox. This parameter can only be set during creation. If omitted or left empty, the Host header remains unchanged. Variable placeholders are not supported.</p>
     * 
     * <strong>example:</strong>
     * <p>app.example.com</p>
     */
    @NameInMap("maskRequestHost")
    public String maskRequestHost;

    /**
     * <p>Current effective, non-sensitive OAuth options returned by Session read APIs. This field is read-only.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;m2mOptions&quot;:{&quot;example-m2m-provider&quot;:{&quot;scopes&quot;:[&quot;read&quot;]}},&quot;userFederationOptions&quot;:{}}</p>
     */
    @NameInMap("resourceCredentialOptions")
    public SessionResourceCredentialOptions resourceCredentialOptions;

    /**
     * <p>The request transformation rules configured for exact target hosts. It supports transform.headers and transform.headerValueReplacements.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;api.example.com&quot;:[{&quot;transform&quot;:{&quot;headers&quot;:{&quot;X-Example&quot;:&quot;example-value&quot;}}}]}</p>
     */
    @NameInMap("rules")
    public java.util.Map<String, java.util.List<SessionNetworkRule>> rules;

    public static CreateSessionNetworkConfig build(java.util.Map<String, ?> map) throws Exception {
        CreateSessionNetworkConfig self = new CreateSessionNetworkConfig();
        return TeaModel.build(map, self);
    }

    public CreateSessionNetworkConfig setAllowOut(java.util.List<String> allowOut) {
        this.allowOut = allowOut;
        return this;
    }
    public java.util.List<String> getAllowOut() {
        return this.allowOut;
    }

    public CreateSessionNetworkConfig setAllowPublicTraffic(Boolean allowPublicTraffic) {
        this.allowPublicTraffic = allowPublicTraffic;
        return this;
    }
    public Boolean getAllowPublicTraffic() {
        return this.allowPublicTraffic;
    }

    public CreateSessionNetworkConfig setDenyOut(java.util.List<String> denyOut) {
        this.denyOut = denyOut;
        return this;
    }
    public java.util.List<String> getDenyOut() {
        return this.denyOut;
    }

    public CreateSessionNetworkConfig setManagedIdentity(CreateSessionManagedIdentityConfig managedIdentity) {
        this.managedIdentity = managedIdentity;
        return this;
    }
    public CreateSessionManagedIdentityConfig getManagedIdentity() {
        return this.managedIdentity;
    }

    public CreateSessionNetworkConfig setMaskRequestHost(String maskRequestHost) {
        this.maskRequestHost = maskRequestHost;
        return this;
    }
    public String getMaskRequestHost() {
        return this.maskRequestHost;
    }

    public CreateSessionNetworkConfig setResourceCredentialOptions(SessionResourceCredentialOptions resourceCredentialOptions) {
        this.resourceCredentialOptions = resourceCredentialOptions;
        return this;
    }
    public SessionResourceCredentialOptions getResourceCredentialOptions() {
        return this.resourceCredentialOptions;
    }

    public CreateSessionNetworkConfig setRules(java.util.Map<String, java.util.List<SessionNetworkRule>> rules) {
        this.rules = rules;
        return this;
    }
    public java.util.Map<String, java.util.List<SessionNetworkRule>> getRules() {
        return this.rules;
    }

}

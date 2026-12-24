// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class CreateSessionManagedIdentityRoleConfig extends TeaModel {
    /**
     * <p>The domains eligible for request signing. If omitted or set to null, the platform defaults are used. An empty array disables managed identity signing. Exact domains and wildcard suffixes such as *.aliyuncs.com are supported.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;*.aliyuncs.com&quot;]</p>
     */
    @NameInMap("domains")
    public java.util.List<String> domains;

    /**
     * <p>The behavior when managed identity credentials cannot be obtained. Valid values: Block and Allow.</p>
     * 
     * <strong>example:</strong>
     * <p>Block</p>
     */
    @NameInMap("failStrategy")
    public String failStrategy;

    /**
     * <p>A JSON object string that further restricts the temporary credentials.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;Version&quot;:&quot;1&quot;,&quot;Statement&quot;:[{&quot;Effect&quot;:&quot;Allow&quot;,&quot;Action&quot;:[&quot;oss:GetObject&quot;],&quot;Resource&quot;:[&quot;acs:oss:<em>:</em>:example-bucket/*&quot;]}]}</p>
     */
    @NameInMap("sessionPolicy")
    public String sessionPolicy;

    public static CreateSessionManagedIdentityRoleConfig build(java.util.Map<String, ?> map) throws Exception {
        CreateSessionManagedIdentityRoleConfig self = new CreateSessionManagedIdentityRoleConfig();
        return TeaModel.build(map, self);
    }

    public CreateSessionManagedIdentityRoleConfig setDomains(java.util.List<String> domains) {
        this.domains = domains;
        return this;
    }
    public java.util.List<String> getDomains() {
        return this.domains;
    }

    public CreateSessionManagedIdentityRoleConfig setFailStrategy(String failStrategy) {
        this.failStrategy = failStrategy;
        return this;
    }
    public String getFailStrategy() {
        return this.failStrategy;
    }

    public CreateSessionManagedIdentityRoleConfig setSessionPolicy(String sessionPolicy) {
        this.sessionPolicy = sessionPolicy;
        return this;
    }
    public String getSessionPolicy() {
        return this.sessionPolicy;
    }

}

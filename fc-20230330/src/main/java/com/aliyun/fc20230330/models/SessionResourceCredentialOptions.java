// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class SessionResourceCredentialOptions extends TeaModel {
    /**
     * <p>Current effective, non-sensitive M2M OAuth options. An empty object means no additional options.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;example-m2m-provider&quot;:{&quot;scopes&quot;:[&quot;read&quot;],&quot;customParameters&quot;:{&quot;audience&quot;:&quot;<a href="https://api.example.com%22%7D%7D%7D">https://api.example.com&quot;}}}</a></p>
     */
    @NameInMap("m2mOptions")
    public java.util.Map<String, ManagedIdentityOAuthOptions> m2mOptions;

    /**
     * <p>Current effective, non-sensitive user-delegated OAuth options. An empty object means no additional options. User identity and tokens are never returned.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;example-user-provider&quot;:{&quot;scopes&quot;:[&quot;openid&quot;,&quot;profile&quot;],&quot;customParameters&quot;:{&quot;audience&quot;:&quot;<a href="https://api.example.com%22%7D%7D%7D">https://api.example.com&quot;}}}</a></p>
     */
    @NameInMap("userFederationOptions")
    public java.util.Map<String, ManagedIdentityUserOAuthOptions> userFederationOptions;

    public static SessionResourceCredentialOptions build(java.util.Map<String, ?> map) throws Exception {
        SessionResourceCredentialOptions self = new SessionResourceCredentialOptions();
        return TeaModel.build(map, self);
    }

    public SessionResourceCredentialOptions setM2mOptions(java.util.Map<String, ManagedIdentityOAuthOptions> m2mOptions) {
        this.m2mOptions = m2mOptions;
        return this;
    }
    public java.util.Map<String, ManagedIdentityOAuthOptions> getM2mOptions() {
        return this.m2mOptions;
    }

    public SessionResourceCredentialOptions setUserFederationOptions(java.util.Map<String, ManagedIdentityUserOAuthOptions> userFederationOptions) {
        this.userFederationOptions = userFederationOptions;
        return this;
    }
    public java.util.Map<String, ManagedIdentityUserOAuthOptions> getUserFederationOptions() {
        return this.userFederationOptions;
    }

}

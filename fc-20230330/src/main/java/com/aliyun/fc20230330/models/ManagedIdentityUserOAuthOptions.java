// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class ManagedIdentityUserOAuthOptions extends TeaModel {
    /**
     * <p>Additional non-sensitive parameters passed to the OAuth provider, keyed by parameter name. Supported names and value types are defined by the provider.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;audience&quot;:&quot;<a href="https://api.example.com%22%7D">https://api.example.com&quot;}</a></p>
     */
    @NameInMap("customParameters")
    public java.util.Map<String, ?> customParameters;

    /**
     * <p>OAuth scopes requested from this provider. Scope names and supported combinations are defined by the provider.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;openid&quot;,&quot;profile&quot;]</p>
     */
    @NameInMap("scopes")
    public java.util.List<String> scopes;

    public static ManagedIdentityUserOAuthOptions build(java.util.Map<String, ?> map) throws Exception {
        ManagedIdentityUserOAuthOptions self = new ManagedIdentityUserOAuthOptions();
        return TeaModel.build(map, self);
    }

    public ManagedIdentityUserOAuthOptions setCustomParameters(java.util.Map<String, ?> customParameters) {
        this.customParameters = customParameters;
        return this;
    }
    public java.util.Map<String, ?> getCustomParameters() {
        return this.customParameters;
    }

    public ManagedIdentityUserOAuthOptions setScopes(java.util.List<String> scopes) {
        this.scopes = scopes;
        return this;
    }
    public java.util.List<String> getScopes() {
        return this.scopes;
    }

}

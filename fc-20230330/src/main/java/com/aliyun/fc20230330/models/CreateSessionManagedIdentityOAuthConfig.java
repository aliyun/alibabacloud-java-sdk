// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class CreateSessionManagedIdentityOAuthConfig extends TeaModel {
    /**
     * <p>The optional request-only authorization context for user-delegated OAuth with session binding enabled. Omit or pass null when not supplied. An empty object is invalid. It is not persisted or returned by read APIs. If user authorization is required, creation fails without creating a session and returns all required authorization URLs. Complete authorization before retrying.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;callbackUrl&quot;:&quot;<a href="https://customer.example.com/oauth/callback%22,%22state%22:%22example-state-7c318db61db44ea1%22%7D">https://customer.example.com/oauth/callback&quot;,&quot;state&quot;:&quot;example-state-7c318db61db44ea1&quot;}</a></p>
     */
    @NameInMap("authorizationContext")
    public ManagedIdentityOAuthAuthorizationContext authorizationContext;

    /**
     * <p>Per-provider M2M (2LO) OAuth options keyed by resource credential provider name. Each entry configures the scopes and customParameters passed to the provider.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;example-m2m-provider&quot;:{&quot;scopes&quot;:[&quot;read&quot;],&quot;customParameters&quot;:{&quot;audience&quot;:&quot;<a href="https://api.example.com%22%7D%7D%7D">https://api.example.com&quot;}}}</a></p>
     */
    @NameInMap("m2mOptions")
    public java.util.Map<String, ManagedIdentityOAuthOptions> m2mOptions;

    /**
     * <p>Per-provider user-delegated (USER_FEDERATION / 3LO) OAuth options keyed by resource credential provider name. Each entry configures the scopes and customParameters passed to the provider.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;example-user-provider&quot;:{&quot;scopes&quot;:[&quot;openid&quot;,&quot;profile&quot;],&quot;customParameters&quot;:{&quot;audience&quot;:&quot;<a href="https://api.example.com%22%7D%7D%7D">https://api.example.com&quot;}}}</a></p>
     */
    @NameInMap("userFederationOptions")
    public java.util.Map<String, ManagedIdentityUserOAuthOptions> userFederationOptions;

    /**
     * <p>The authenticated customer backend&quot;s stable, case-sensitive user ID. Mutually exclusive with userToken. Never returned by Session read APIs.</p>
     * 
     * <strong>example:</strong>
     * <p>user-12345</p>
     */
    @NameInMap("userId")
    public String userId;

    /**
     * <p>The user JWT without a Bearer prefix. It is mutually exclusive with userId. It is never returned by session read APIs. The example shows the JWT format only. Use a valid JWT from the configured identity provider.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJhbGciOiJSUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJ1c2VyLTEyMzQ1In0.ZXhhbXBsZS1zaWduYXR1cmU</p>
     */
    @NameInMap("userToken")
    public String userToken;

    public static CreateSessionManagedIdentityOAuthConfig build(java.util.Map<String, ?> map) throws Exception {
        CreateSessionManagedIdentityOAuthConfig self = new CreateSessionManagedIdentityOAuthConfig();
        return TeaModel.build(map, self);
    }

    public CreateSessionManagedIdentityOAuthConfig setAuthorizationContext(ManagedIdentityOAuthAuthorizationContext authorizationContext) {
        this.authorizationContext = authorizationContext;
        return this;
    }
    public ManagedIdentityOAuthAuthorizationContext getAuthorizationContext() {
        return this.authorizationContext;
    }

    public CreateSessionManagedIdentityOAuthConfig setM2mOptions(java.util.Map<String, ManagedIdentityOAuthOptions> m2mOptions) {
        this.m2mOptions = m2mOptions;
        return this;
    }
    public java.util.Map<String, ManagedIdentityOAuthOptions> getM2mOptions() {
        return this.m2mOptions;
    }

    public CreateSessionManagedIdentityOAuthConfig setUserFederationOptions(java.util.Map<String, ManagedIdentityUserOAuthOptions> userFederationOptions) {
        this.userFederationOptions = userFederationOptions;
        return this;
    }
    public java.util.Map<String, ManagedIdentityUserOAuthOptions> getUserFederationOptions() {
        return this.userFederationOptions;
    }

    public CreateSessionManagedIdentityOAuthConfig setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

    public CreateSessionManagedIdentityOAuthConfig setUserToken(String userToken) {
        this.userToken = userToken;
        return this;
    }
    public String getUserToken() {
        return this.userToken;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aligenieoauth2_1_0.models;

import com.aliyun.tea.*;

public class OAuth2RevocationEndpointRequest extends TeaModel {
    /**
     * <p>The token to revoke, which can be an access token or a refresh token.<br>If an access_token is provided, only the access token is revoked, and the refresh token can still be used to obtain a new access token.<br>If a refresh_token is provided, both the access token and the corresponding refresh token are revoked.</p>
     * 
     * <strong>example:</strong>
     * <p>UJMiksSwuMJvwXrJLULMykSw6qZ6VqaxOkN4qd5cW1Q4HhsLxvUR5xVOIv1WB3br5LoP20lPa8xiYLSMbt8JqHACXdSdw7fNkhRTIHnadxWW5jfDg7BELUB0FcFfPiv0</p>
     */
    @NameInMap("Token")
    public String token;

    /**
     * <p>A hint about the type of token being revoked, which can be access_token or refresh_token, to help the authorization server identify the token type.</p>
     * 
     * <strong>example:</strong>
     * <p>refresh_token</p>
     */
    @NameInMap("TokenTypeHint")
    public String tokenTypeHint;

    public static OAuth2RevocationEndpointRequest build(java.util.Map<String, ?> map) throws Exception {
        OAuth2RevocationEndpointRequest self = new OAuth2RevocationEndpointRequest();
        return TeaModel.build(map, self);
    }

    public OAuth2RevocationEndpointRequest setToken(String token) {
        this.token = token;
        return this;
    }
    public String getToken() {
        return this.token;
    }

    public OAuth2RevocationEndpointRequest setTokenTypeHint(String tokenTypeHint) {
        this.tokenTypeHint = tokenTypeHint;
        return this;
    }
    public String getTokenTypeHint() {
        return this.tokenTypeHint;
    }

}

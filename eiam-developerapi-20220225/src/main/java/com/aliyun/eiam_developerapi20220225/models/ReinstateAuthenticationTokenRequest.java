// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eiam_developerapi20220225.models;

import com.aliyun.tea.*;

public class ReinstateAuthenticationTokenRequest extends TeaModel {
    /**
     * <p>The plaintext of the authentication token.</p>
     * <blockquote>
     * <p>You can pass either the plaintext of the authentication token or its derived short token.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJhbGciOixxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
     */
    @NameInMap("token")
    public String token;

    /**
     * <p>The authentication token type hint.</p>
     * <blockquote>
     * <p>Notice: Currently, no value is required.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>access_token</p>
     */
    @NameInMap("token_type_hint")
    public String tokenTypeHint;

    public static ReinstateAuthenticationTokenRequest build(java.util.Map<String, ?> map) throws Exception {
        ReinstateAuthenticationTokenRequest self = new ReinstateAuthenticationTokenRequest();
        return TeaModel.build(map, self);
    }

    public ReinstateAuthenticationTokenRequest setToken(String token) {
        this.token = token;
        return this;
    }
    public String getToken() {
        return this.token;
    }

    public ReinstateAuthenticationTokenRequest setTokenTypeHint(String tokenTypeHint) {
        this.tokenTypeHint = tokenTypeHint;
        return this;
    }
    public String getTokenTypeHint() {
        return this.tokenTypeHint;
    }

}

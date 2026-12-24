// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.fc20230330.models;

import com.aliyun.tea.*;

public class UpdateSessionManagedIdentityConfig extends TeaModel {
    /**
     * <p>The OAuth provider option tables and user identity to update. Omitted tables retain their current values. Empty objects clear them. Non-empty objects replace the corresponding table.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;m2mOptions&quot;:{},&quot;userId&quot;:&quot;user-12345&quot;}</p>
     */
    @NameInMap("oauth")
    public UpdateSessionManagedIdentityOAuthConfig oauth;

    public static UpdateSessionManagedIdentityConfig build(java.util.Map<String, ?> map) throws Exception {
        UpdateSessionManagedIdentityConfig self = new UpdateSessionManagedIdentityConfig();
        return TeaModel.build(map, self);
    }

    public UpdateSessionManagedIdentityConfig setOauth(UpdateSessionManagedIdentityOAuthConfig oauth) {
        this.oauth = oauth;
        return this;
    }
    public UpdateSessionManagedIdentityOAuthConfig getOauth() {
        return this.oauth;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateServiceEndpointShrinkRequest extends TeaModel {
    /**
     * <p>The name, routing target, and invocation authentication configuration of the service endpoint to be created, as well as the optional initial elasticity configuration and public network inbound switch.</p>
     */
    @NameInMap("body")
    public String bodyShrink;

    /**
     * <p>Required when elasticity initialization is included, and verified by the server. The same retry reuses the token and the original request. If the logical content changes, a new token must be used. Passing different content with the same token returns InvalidParameter. The token must be 1 to 128 characters in length and can contain letters, digits, periods (.), underscores (_), colons (:), and hyphens (-). The scope is the tenant and workspace. The receipt is retained for 7 days from the time of successful acceptance. Replays do not extend the retention period. After expiration, it is verified again as a new submission.</p>
     * 
     * <strong>example:</strong>
     * <p>550e8400-e29b-41d4-a716-446655440000</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static CreateServiceEndpointShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateServiceEndpointShrinkRequest self = new CreateServiceEndpointShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateServiceEndpointShrinkRequest setBodyShrink(String bodyShrink) {
        this.bodyShrink = bodyShrink;
        return this;
    }
    public String getBodyShrink() {
        return this.bodyShrink;
    }

    public CreateServiceEndpointShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

}

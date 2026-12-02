// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateChunkShrinkRequest extends TeaModel {
    /**
     * <p>The chunkToken must be provided, and at least one of content or enabled must be specified.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public String bodyShrink;

    /**
     * <p>Required when modifying the content. Used for idempotent retries of asynchronous editing. This parameter is not used as a query parameter for GetAsset. If the same token is used with different parameters, IdempotencyConflict is returned. This parameter can be omitted when only the enabled status is modified, and no asynchronous receipt is created.</p>
     * 
     * <strong>example:</strong>
     * <p>chunk-update-001</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static UpdateChunkShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateChunkShrinkRequest self = new UpdateChunkShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateChunkShrinkRequest setBodyShrink(String bodyShrink) {
        this.bodyShrink = bodyShrink;
        return this;
    }
    public String getBodyShrink() {
        return this.bodyShrink;
    }

    public UpdateChunkShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

}

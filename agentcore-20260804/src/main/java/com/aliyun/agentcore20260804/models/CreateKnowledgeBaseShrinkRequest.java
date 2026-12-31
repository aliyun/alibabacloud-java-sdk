// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateKnowledgeBaseShrinkRequest extends TeaModel {
    /**
     * <p>The request parameters for creating a knowledge base.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public String bodyShrink;

    /**
     * <p>The optional idempotency token for the creation request. If provided, it must be a non-blank string with a maximum length of 128 characters. Within the same workspace, the same token and identical request return the original result, while a different request returns an IdempotencyConflict error. If not provided, each call is processed as a new request, and idempotency across request retries is not guaranteed. Creation with the same name is still subject to the name uniqueness constraint.</p>
     * 
     * <strong>example:</strong>
     * <p>kb-create-001</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static CreateKnowledgeBaseShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateKnowledgeBaseShrinkRequest self = new CreateKnowledgeBaseShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateKnowledgeBaseShrinkRequest setBodyShrink(String bodyShrink) {
        this.bodyShrink = bodyShrink;
        return this;
    }
    public String getBodyShrink() {
        return this.bodyShrink;
    }

    public CreateKnowledgeBaseShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateKnowledgeBaseShrinkRequest extends TeaModel {
    /**
     * <p>Provide at least one field to be updated. Unprovided fields remain unchanged. For the description field, passing an empty string clears the description, while omitting it leaves the description unmodified.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public String bodyShrink;

    /**
     * <p>Optional. For the same knowledge base, a retry with the same clientToken and identical update content returns the accepted result without further modification. If the content differs, an IdempotencyConflict error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>kb-update-001</p>
     */
    @NameInMap("clientToken")
    public String clientToken;

    public static UpdateKnowledgeBaseShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateKnowledgeBaseShrinkRequest self = new UpdateKnowledgeBaseShrinkRequest();
        return TeaModel.build(map, self);
    }

    public UpdateKnowledgeBaseShrinkRequest setBodyShrink(String bodyShrink) {
        this.bodyShrink = bodyShrink;
        return this;
    }
    public String getBodyShrink() {
        return this.bodyShrink;
    }

    public UpdateKnowledgeBaseShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

}

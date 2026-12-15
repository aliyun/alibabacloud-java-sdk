// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateKnowledgeBaseShrinkRequest extends TeaModel {
    /**
     * <p>Provide at least one field to update. Unprovided fields remain unchanged. To clear the description, pass an empty string for the description field. If the description field is omitted, it is not modified.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public String bodyShrink;

    /**
     * <p>Optional. For the same knowledge base, a retry with the same clientToken and identical update content returns the accepted result without making further modifications. If the content differs, an IdempotencyConflict error is returned.</p>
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

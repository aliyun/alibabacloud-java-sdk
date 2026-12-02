// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class SearchKnowledgeBaseShrinkRequest extends TeaModel {
    /**
     * <p>The search text and the search configuration overrides for the current request. If the mode, count, fusion, and reranking parameters are omitted, the knowledge base configuration is used. If the knowledge base is not configured, the system default values specified in each field description are used. If metadataFilter is omitted, no metadata filtering is applied.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public String bodyShrink;

    public static SearchKnowledgeBaseShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        SearchKnowledgeBaseShrinkRequest self = new SearchKnowledgeBaseShrinkRequest();
        return TeaModel.build(map, self);
    }

    public SearchKnowledgeBaseShrinkRequest setBodyShrink(String bodyShrink) {
        this.bodyShrink = bodyShrink;
        return this;
    }
    public String getBodyShrink() {
        return this.bodyShrink;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class RetrieveKnowledgePointsShrinkRequest extends TeaModel {
    /**
     * <p>The graph objects to focus the search on. You can specify up to 2 unique objects. The objects must be within the current authorized search scope and do not expand permissions.</p>
     */
    @NameInMap("FocusObjects")
    public String focusObjectsShrink;

    /**
     * <p>The list of knowledge base IDs to search. Specify 1 to 50 unique IDs. If omitted, the service discovers knowledge bases that the caller is authorized to access. If specified, the service checks access to each knowledge base. The entire request fails if the caller lacks access to any of them.</p>
     */
    @NameInMap("KnowledgeBaseIds")
    public String knowledgeBaseIdsShrink;

    /**
     * <p>The types of knowledge points to include in the search. Specify 1 to 3 distinct types: <code>GRAPH</code> (knowledge graph), <code>WIKI</code> (wiki page), or <code>KNOWLEDGE_CONTENT</code> (knowledge content). If omitted, no type filter is applied. If you specify <code>FocusObjects</code>, the list must include <code>GRAPH</code>. The service returns results for a selected type only if it finds relevant matches of that type.</p>
     */
    @NameInMap("KnowledgePointTypes")
    public String knowledgePointTypesShrink;

    /**
     * <p>The maximum number of hits across all knowledge bases combined. Default value: 10. Valid values: 1 to 50. This is not a quota per knowledge base, nor is it a page size.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The natural language question. After trimming leading and trailing whitespace, the question must be non-empty and contain no more than 256 Unicode code points.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>How is sales revenue calculated, and which tables does it come from?</p>
     */
    @NameInMap("Query")
    public String query;

    public static RetrieveKnowledgePointsShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        RetrieveKnowledgePointsShrinkRequest self = new RetrieveKnowledgePointsShrinkRequest();
        return TeaModel.build(map, self);
    }

    public RetrieveKnowledgePointsShrinkRequest setFocusObjectsShrink(String focusObjectsShrink) {
        this.focusObjectsShrink = focusObjectsShrink;
        return this;
    }
    public String getFocusObjectsShrink() {
        return this.focusObjectsShrink;
    }

    public RetrieveKnowledgePointsShrinkRequest setKnowledgeBaseIdsShrink(String knowledgeBaseIdsShrink) {
        this.knowledgeBaseIdsShrink = knowledgeBaseIdsShrink;
        return this;
    }
    public String getKnowledgeBaseIdsShrink() {
        return this.knowledgeBaseIdsShrink;
    }

    public RetrieveKnowledgePointsShrinkRequest setKnowledgePointTypesShrink(String knowledgePointTypesShrink) {
        this.knowledgePointTypesShrink = knowledgePointTypesShrink;
        return this;
    }
    public String getKnowledgePointTypesShrink() {
        return this.knowledgePointTypesShrink;
    }

    public RetrieveKnowledgePointsShrinkRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public RetrieveKnowledgePointsShrinkRequest setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

}

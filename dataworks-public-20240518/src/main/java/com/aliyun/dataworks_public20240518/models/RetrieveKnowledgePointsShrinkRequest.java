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
     * <p>The list of knowledge base IDs to restrict the search. You can specify 1 to 50 unique IDs. If this parameter is omitted, knowledge bases are discovered within the authorization scope of the current caller. If knowledge bases are explicitly specified, access permissions are checked for each one. If the caller lacks permissions for any specified knowledge base, the entire request fails.</p>
     */
    @NameInMap("KnowledgeBaseIds")
    public String knowledgeBaseIdsShrink;

    /**
     * <p>The knowledge point types to restrict the search. You can specify 1 to 3 unique types: GRAPH (knowledge graph), WIKI (wiki page), and KNOWLEDGE_CONTENT (knowledge content). If this parameter is omitted, no type filtering is applied. If FocusObjects is specified, the type list must include GRAPH. If no relevant hits are found for a specified type, no results of that type are returned.</p>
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
     * <p>The natural language question. The value cannot be empty after leading and trailing whitespace is removed and can contain up to 256 Unicode code points.</p>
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

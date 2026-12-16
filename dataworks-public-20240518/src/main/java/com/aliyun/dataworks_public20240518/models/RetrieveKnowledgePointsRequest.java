// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class RetrieveKnowledgePointsRequest extends TeaModel {
    /**
     * <p>The graph objects to focus the search on. You can specify up to 2 unique objects. The objects must be within the current authorized search scope and do not expand permissions.</p>
     */
    @NameInMap("FocusObjects")
    public java.util.List<RetrieveKnowledgePointsRequestFocusObjects> focusObjects;

    /**
     * <p>The list of knowledge base IDs to search. Specify 1 to 50 unique IDs. If omitted, the service discovers knowledge bases that the caller is authorized to access. If specified, the service checks access to each knowledge base. The entire request fails if the caller lacks access to any of them.</p>
     */
    @NameInMap("KnowledgeBaseIds")
    public java.util.List<String> knowledgeBaseIds;

    /**
     * <p>The types of knowledge points to include in the search. Specify 1 to 3 distinct types: <code>GRAPH</code> (knowledge graph), <code>WIKI</code> (wiki page), or <code>KNOWLEDGE_CONTENT</code> (knowledge content). If omitted, no type filter is applied. If you specify <code>FocusObjects</code>, the list must include <code>GRAPH</code>. The service returns results for a selected type only if it finds relevant matches of that type.</p>
     */
    @NameInMap("KnowledgePointTypes")
    public java.util.List<String> knowledgePointTypes;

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

    public static RetrieveKnowledgePointsRequest build(java.util.Map<String, ?> map) throws Exception {
        RetrieveKnowledgePointsRequest self = new RetrieveKnowledgePointsRequest();
        return TeaModel.build(map, self);
    }

    public RetrieveKnowledgePointsRequest setFocusObjects(java.util.List<RetrieveKnowledgePointsRequestFocusObjects> focusObjects) {
        this.focusObjects = focusObjects;
        return this;
    }
    public java.util.List<RetrieveKnowledgePointsRequestFocusObjects> getFocusObjects() {
        return this.focusObjects;
    }

    public RetrieveKnowledgePointsRequest setKnowledgeBaseIds(java.util.List<String> knowledgeBaseIds) {
        this.knowledgeBaseIds = knowledgeBaseIds;
        return this;
    }
    public java.util.List<String> getKnowledgeBaseIds() {
        return this.knowledgeBaseIds;
    }

    public RetrieveKnowledgePointsRequest setKnowledgePointTypes(java.util.List<String> knowledgePointTypes) {
        this.knowledgePointTypes = knowledgePointTypes;
        return this;
    }
    public java.util.List<String> getKnowledgePointTypes() {
        return this.knowledgePointTypes;
    }

    public RetrieveKnowledgePointsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public RetrieveKnowledgePointsRequest setQuery(String query) {
        this.query = query;
        return this;
    }
    public String getQuery() {
        return this.query;
    }

    public static class RetrieveKnowledgePointsRequestFocusObjects extends TeaModel {
        /**
         * <p>The ID used to locate the knowledge point. Copy it exactly as shown in the search results and use it with the associated <code>KnowledgeBaseId</code> and <code>Type</code>. Do not parse or convert it.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>node-sales</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The ID of the knowledge base that contains the knowledge point. Use it with <code>Type</code> and <code>Id</code> to locate the knowledge point.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678-1234-4234-8234-123456789abc</p>
         */
        @NameInMap("KnowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>The category used to read the knowledge point. Use <code>GRAPH</code> for current focus objects and graph nodes.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>GRAPH</p>
         */
        @NameInMap("Type")
        public String type;

        public static RetrieveKnowledgePointsRequestFocusObjects build(java.util.Map<String, ?> map) throws Exception {
            RetrieveKnowledgePointsRequestFocusObjects self = new RetrieveKnowledgePointsRequestFocusObjects();
            return TeaModel.build(map, self);
        }

        public RetrieveKnowledgePointsRequestFocusObjects setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public RetrieveKnowledgePointsRequestFocusObjects setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public RetrieveKnowledgePointsRequestFocusObjects setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

}

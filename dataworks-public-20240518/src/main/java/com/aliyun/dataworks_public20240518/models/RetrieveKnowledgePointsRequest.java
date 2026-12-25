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
     * <p>The list of knowledge base IDs to restrict the search. You can specify 1 to 50 unique IDs. If this parameter is omitted, knowledge bases are discovered within the authorization scope of the current caller. If knowledge bases are explicitly specified, access permissions are checked for each one. If the caller lacks permissions for any specified knowledge base, the entire request fails.</p>
     */
    @NameInMap("KnowledgeBaseIds")
    public java.util.List<String> knowledgeBaseIds;

    /**
     * <p>The knowledge point types to restrict the search. You can specify 1 to 3 unique types: GRAPH (knowledge graph), WIKI (wiki page), and KNOWLEDGE_CONTENT (knowledge content). If this parameter is omitted, no type filtering is applied. If FocusObjects is specified, the type list must include GRAPH. If no relevant hits are found for a specified type, no results of that type are returned.</p>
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
     * <p>The natural language question. The value cannot be empty after leading and trailing whitespace is removed and can contain up to 256 Unicode code points.</p>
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
         * <p>The ID used to locate the knowledge point. Copy this value exactly as it appears in the search results and use it together with the corresponding KnowledgeBaseId and Type. Do not parse or convert this value.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>node-sales</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>The ID of the knowledge base to which the knowledge point belongs. This parameter is used together with Type and Id to locate the knowledge point.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678-1234-4234-8234-123456789abc</p>
         */
        @NameInMap("KnowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>The category used to retrieve the knowledge point. Use GRAPH for the current focus objects and graph nodes.</p>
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

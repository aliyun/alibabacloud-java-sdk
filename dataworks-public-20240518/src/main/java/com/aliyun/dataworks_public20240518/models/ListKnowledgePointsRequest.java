// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListKnowledgePointsRequest extends TeaModel {
    /**
     * <p>The stable ID of the target knowledge base. You can obtain this ID by calling ListKnowledgeBases.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12345678-1234-4234-8234-123456789abc</p>
     */
    @NameInMap("KnowledgeBaseId")
    public String knowledgeBaseId;

    /**
     * <p>The maximum number of knowledge points to return per page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination cursor. Do not specify this parameter for the first page. For subsequent pages, pass the NextToken value from the previous response as is, and keep the knowledge base, type, and page size unchanged. An empty cursor indicates the end of the list. If the current page is empty but the cursor is not empty, continue querying.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJvZmZzZXQiOjIwfQ</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The type of the knowledge point. GRAPH indicates a local graph entry, WIKI indicates a Wiki page, and KNOWLEDGE_CONTENT indicates knowledge content. If this parameter is omitted, all types are listed.</p>
     * 
     * <strong>example:</strong>
     * <p>GRAPH</p>
     */
    @NameInMap("Type")
    public String type;

    public static ListKnowledgePointsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListKnowledgePointsRequest self = new ListKnowledgePointsRequest();
        return TeaModel.build(map, self);
    }

    public ListKnowledgePointsRequest setKnowledgeBaseId(String knowledgeBaseId) {
        this.knowledgeBaseId = knowledgeBaseId;
        return this;
    }
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    public ListKnowledgePointsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListKnowledgePointsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListKnowledgePointsRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}

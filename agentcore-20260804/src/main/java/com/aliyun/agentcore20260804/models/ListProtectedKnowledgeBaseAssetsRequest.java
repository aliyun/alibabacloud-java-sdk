// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListProtectedKnowledgeBaseAssetsRequest extends TeaModel {
    /**
     * <p>The maximum number of entries to return on a single page. Maximum value: 100. Default value: 20. Only undeleted protected assets are included in the response.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Omit this parameter for the first query. To retrieve the next page, pass the nextToken value returned in the previous response.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-next-token</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListProtectedKnowledgeBaseAssetsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListProtectedKnowledgeBaseAssetsRequest self = new ListProtectedKnowledgeBaseAssetsRequest();
        return TeaModel.build(map, self);
    }

    public ListProtectedKnowledgeBaseAssetsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListProtectedKnowledgeBaseAssetsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}

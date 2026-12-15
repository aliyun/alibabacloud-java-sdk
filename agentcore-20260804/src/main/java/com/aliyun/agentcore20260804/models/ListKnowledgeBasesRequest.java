// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListKnowledgeBasesRequest extends TeaModel {
    /**
     * <p>If this parameter is not specified or is set to 0, the default value of 20 is used. Valid values: 0 to 100.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>Do not specify this parameter for the first query. For subsequent queries, specify the nextToken value returned in the previous response.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJvZmZzZXQiOjIwfQ==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListKnowledgeBasesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListKnowledgeBasesRequest self = new ListKnowledgeBasesRequest();
        return TeaModel.build(map, self);
    }

    public ListKnowledgeBasesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListKnowledgeBasesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListMcpReferencesRequest extends TeaModel {
    /**
     * <p>The maximum number of results per page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token returned from the previous page.</p>
     * 
     * <strong>example:</strong>
     * <p>next-token-123</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListMcpReferencesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListMcpReferencesRequest self = new ListMcpReferencesRequest();
        return TeaModel.build(map, self);
    }

    public ListMcpReferencesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListMcpReferencesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}

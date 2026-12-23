// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GetLoopieThreadDataRequest extends TeaModel {
    /**
     * <p>The maximum number of records to return per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Long maxResults;

    /**
     * <p>The pagination token. Omit this parameter in the first query. For subsequent queries, set this parameter to the nextToken value returned in the previous response for the same session.</p>
     * 
     * <strong>example:</strong>
     * <p>token-example-001</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static GetLoopieThreadDataRequest build(java.util.Map<String, ?> map) throws Exception {
        GetLoopieThreadDataRequest self = new GetLoopieThreadDataRequest();
        return TeaModel.build(map, self);
    }

    public GetLoopieThreadDataRequest setMaxResults(Long maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Long getMaxResults() {
        return this.maxResults;
    }

    public GetLoopieThreadDataRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}

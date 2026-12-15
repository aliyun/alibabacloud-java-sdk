// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class GetThreadDataRequest extends TeaModel {
    /**
     * <p>The maximum number of conversation turns to return per page. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Long maxResults;

    /**
     * <p>The pagination cursor. Pass the nextToken returned in the previous response to retrieve the next page. This parameter is not required for the first query.</p>
     * 
     * <strong>example:</strong>
     * <p>e81493d42a7d212810e0ac****</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static GetThreadDataRequest build(java.util.Map<String, ?> map) throws Exception {
        GetThreadDataRequest self = new GetThreadDataRequest();
        return TeaModel.build(map, self);
    }

    public GetThreadDataRequest setMaxResults(Long maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Long getMaxResults() {
        return this.maxResults;
    }

    public GetThreadDataRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}

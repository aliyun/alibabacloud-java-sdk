// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetThreadDataRequest extends TeaModel {
    /**
     * <p>The maximum number of session data items to return. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("maxResults")
    public Long maxResults;

    /**
     * <p>The pagination cursor.</p>
     * 
     * <strong>example:</strong>
     * <p>thread-next-page-2</p>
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

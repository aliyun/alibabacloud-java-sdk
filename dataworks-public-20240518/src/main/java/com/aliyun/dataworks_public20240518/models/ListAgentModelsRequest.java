// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListAgentModelsRequest extends TeaModel {
    /**
     * <p>The maximum number of results per page. If omitted or set to 0, the default value 50 is used. If the value exceeds 100, 100 is used. A negative value returns a parameter error.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Omit this parameter for the first request. For subsequent requests, use the NextToken returned from the previous page. If the token becomes invalid due to directory changes, query again from the first page.</p>
     * 
     * <strong>example:</strong>
     * <p>cXdlbjMuOC1tYXg</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    public static ListAgentModelsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAgentModelsRequest self = new ListAgentModelsRequest();
        return TeaModel.build(map, self);
    }

    public ListAgentModelsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAgentModelsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}

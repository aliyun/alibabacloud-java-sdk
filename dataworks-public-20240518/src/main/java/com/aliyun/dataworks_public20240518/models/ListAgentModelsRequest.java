// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListAgentModelsRequest extends TeaModel {
    /**
     * <p>The maximum number of results per page. If this parameter is omitted or set to 0, the default value 50 is used. If the value exceeds 100, the value 100 is used. A negative value returns a parameter error.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Omit this parameter in the first request. To retrieve the next page, use the <code>NextToken</code> from the previous response. If a change to the directory invalidates the token, start again from the first page.</p>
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

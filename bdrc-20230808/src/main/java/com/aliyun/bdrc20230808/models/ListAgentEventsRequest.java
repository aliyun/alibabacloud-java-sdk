// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class ListAgentEventsRequest extends TeaModel {
    /**
     * <p>The number of entries per page. Default value: 50. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Obtain the token from the response of the previous query. Do not specify this parameter for the first query.</p>
     * 
     * <strong>example:</strong>
     * <p>ZXZ0OmV2***MmdoOA</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The sort order. Valid values: asc (ascending order) and desc (descending order). Default value: asc.</p>
     * 
     * <strong>example:</strong>
     * <p>ASC</p>
     */
    @NameInMap("Order")
    public String order;

    public static ListAgentEventsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAgentEventsRequest self = new ListAgentEventsRequest();
        return TeaModel.build(map, self);
    }

    public ListAgentEventsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAgentEventsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAgentEventsRequest setOrder(String order) {
        this.order = order;
        return this;
    }
    public String getOrder() {
        return this.order;
    }

}

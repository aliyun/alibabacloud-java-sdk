// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cs20151215.models;

import com.aliyun.tea.*;

public class ListSessionsRequest extends TeaModel {
    /**
     * <p>The filter conditions. Pass a serialized JSON array as a string. Multiple conditions take effect simultaneously. For each item, use key to specify the field (such as source or cluster_id) and operator to specify the operator. For Equal and NotEqual, values is a single-element string array. For In and NotIn, provide at least one value. For Exists and DoesNotExist, do not pass values.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;key&quot;:&quot;source&quot;,&quot;operator&quot;:&quot;Equal&quot;,&quot;values&quot;:[&quot;user&quot;]}]</p>
     */
    @NameInMap("filters")
    public String filters;

    /**
     * <p>The maximum number of sessions to return per page. Default value: 20. Valid values: 1 to 100.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("max_results")
    public Integer maxResults;

    /**
     * <p>The pagination token. Omit this parameter for the first query. To query the next page, keep the filter conditions unchanged and pass the next_token returned from the previous request as is.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJpZCI6MTAwfQ==</p>
     */
    @NameInMap("next_token")
    public String nextToken;

    public static ListSessionsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListSessionsRequest self = new ListSessionsRequest();
        return TeaModel.build(map, self);
    }

    public ListSessionsRequest setFilters(String filters) {
        this.filters = filters;
        return this;
    }
    public String getFilters() {
        return this.filters;
    }

    public ListSessionsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListSessionsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}

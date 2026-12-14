// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class ListAuthorizedJobSchedulesRequest extends TeaModel {
    /**
     * <p>The maximum number of entries to return on a single page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination cursor, which can be up to 2,048 characters in length. Do not specify this parameter for the first query. For subsequent queries, keep the filter conditions unchanged and pass the non-null nextToken value returned in the response of the previous page.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJ2IjoyLCJpZCI6MTIzNDV9</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListAuthorizedJobSchedulesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAuthorizedJobSchedulesRequest self = new ListAuthorizedJobSchedulesRequest();
        return TeaModel.build(map, self);
    }

    public ListAuthorizedJobSchedulesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAuthorizedJobSchedulesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}

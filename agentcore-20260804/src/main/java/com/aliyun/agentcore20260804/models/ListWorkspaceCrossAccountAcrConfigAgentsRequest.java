// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListWorkspaceCrossAccountAcrConfigAgentsRequest extends TeaModel {
    /**
     * <p>The maximum number of records to return per page. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The cursor returned from the previous page. Omit this parameter for the first page and use the same query conditions for subsequent pages.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-cursor</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListWorkspaceCrossAccountAcrConfigAgentsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListWorkspaceCrossAccountAcrConfigAgentsRequest self = new ListWorkspaceCrossAccountAcrConfigAgentsRequest();
        return TeaModel.build(map, self);
    }

    public ListWorkspaceCrossAccountAcrConfigAgentsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListWorkspaceCrossAccountAcrConfigAgentsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}

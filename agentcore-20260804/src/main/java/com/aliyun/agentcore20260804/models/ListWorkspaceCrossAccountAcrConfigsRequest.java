// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListWorkspaceCrossAccountAcrConfigsRequest extends TeaModel {
    /**
     * <p>Performs a case-insensitive substring match by instance name, instance ID, or role ARN. Leading and trailing spaces are trimmed. An empty string queries all records.</p>
     * 
     * <strong>example:</strong>
     * <p>acr-pull</p>
     */
    @NameInMap("keyword")
    public String keyword;

    /**
     * <p>The maximum number of results returned per page. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token returned from the previous page. Omit this parameter for the first page. The same query conditions are used for the next page.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-cursor</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListWorkspaceCrossAccountAcrConfigsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListWorkspaceCrossAccountAcrConfigsRequest self = new ListWorkspaceCrossAccountAcrConfigsRequest();
        return TeaModel.build(map, self);
    }

    public ListWorkspaceCrossAccountAcrConfigsRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public ListWorkspaceCrossAccountAcrConfigsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListWorkspaceCrossAccountAcrConfigsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class ListDataAgentsRequest extends TeaModel {
    /**
     * <p>The search keyword for fuzzy filtering. Performs case-insensitive substring matching against the name, display name, or description. The maximum length is 256 characters, not bytes. If not specified, no filtering is applied.</p>
     * 
     * <strong>example:</strong>
     * <p>Order</p>
     */
    @NameInMap("keyword")
    public String keyword;

    /**
     * <p>The maximum number of results to return in a single call. Valid values: 1 to 100. If the value exceeds the valid range, the server truncates it to the boundary value.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("maxResults")
    public Long maxResults;

    /**
     * <p>The pagination cursor. Pass the nextToken returned in the previous response as is. Do not specify this parameter for the first page. This value is an opaque string and its format is an implementation detail. Do not parse or construct it.</p>
     * 
     * <strong>example:</strong>
     * <p>MjAyNi0wOC0xNFQxMDowMDowM1oAbXktYWdlbnQ</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListDataAgentsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDataAgentsRequest self = new ListDataAgentsRequest();
        return TeaModel.build(map, self);
    }

    public ListDataAgentsRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public ListDataAgentsRequest setMaxResults(Long maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Long getMaxResults() {
        return this.maxResults;
    }

    public ListDataAgentsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}

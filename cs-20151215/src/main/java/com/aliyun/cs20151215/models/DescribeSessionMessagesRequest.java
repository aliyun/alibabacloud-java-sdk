// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cs20151215.models;

import com.aliyun.tea.*;

public class DescribeSessionMessagesRequest extends TeaModel {
    /**
     * <p>The maximum number of messages to return per page. Valid values: 1 to 100. Specify this parameter for the first paging query.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("max_results")
    public Integer maxResults;

    /**
     * <p>The next_token returned from the previous page. Omit this parameter for the first query. If only the token is provided without specifying max_results, a maximum of 100 messages are returned per page.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJpZCI6MTAwfQ==</p>
     */
    @NameInMap("next_token")
    public String nextToken;

    public static DescribeSessionMessagesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeSessionMessagesRequest self = new DescribeSessionMessagesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeSessionMessagesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public DescribeSessionMessagesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}

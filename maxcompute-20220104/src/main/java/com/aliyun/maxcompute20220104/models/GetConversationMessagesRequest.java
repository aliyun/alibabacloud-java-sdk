// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetConversationMessagesRequest extends TeaModel {
    /**
     * <p>The maximum number of messages to return in this request. Valid values: 1 to 200. Default value: 50.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Leave this parameter empty for the first query. For subsequent queries, pass the nextToken value returned in the previous response. An empty nextToken value in the response indicates that no more data is available.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJvZmZzZXQiOjUwfQ==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>Specifies whether to refresh the latest status of analysis runs in the conversation before reading the history. Valid values:</p>
     * <ul>
     * <li>true: Refreshes the status.</li>
     * <li>false: Does not refresh the status.
     * Default value: false. The refresh results are returned in the runRefresh field.</li>
     * </ul>
     */
    @NameInMap("refreshRuns")
    public Boolean refreshRuns;

    public static GetConversationMessagesRequest build(java.util.Map<String, ?> map) throws Exception {
        GetConversationMessagesRequest self = new GetConversationMessagesRequest();
        return TeaModel.build(map, self);
    }

    public GetConversationMessagesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public GetConversationMessagesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public GetConversationMessagesRequest setRefreshRuns(Boolean refreshRuns) {
        this.refreshRuns = refreshRuns;
        return this;
    }
    public Boolean getRefreshRuns() {
        return this.refreshRuns;
    }

}

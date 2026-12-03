// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListConversationsRequest extends TeaModel {
    /**
     * <p>The agent type used to filter results. Valid values: MaxAgent (MaxCompute intelligent assistant, default value) and DataAgent (data analytics agent).</p>
     * 
     * <strong>example:</strong>
     * <p>DataAgent</p>
     */
    @NameInMap("agentType")
    public String agentType;

    /**
     * <p>The session ID used for exact match filtering. The maximum length is 128 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>123456789012****#cn-shanghai#1ee04bea-0488-46b6-b85b-827e3cd37e55</p>
     */
    @NameInMap("conversationId")
    public String conversationId;

    /**
     * <p>The keyword used to filter results by matching session titles. The maximum length is 100 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>Sales analysis</p>
     */
    @NameInMap("keyword")
    public String keyword;

    /**
     * <p>The maximum number of sessions to return in the current request. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Leave this parameter empty for the first query. For subsequent queries, pass the nextToken value returned in the previous response. An empty nextToken value in the response indicates that no more data is available.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJvZmZzZXQiOjIwfQ==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The session status used to filter results. Valid values: active (active sessions, default value) and archived (archived sessions).</p>
     * 
     * <strong>example:</strong>
     * <p>active</p>
     */
    @NameInMap("status")
    public String status;

    public static ListConversationsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListConversationsRequest self = new ListConversationsRequest();
        return TeaModel.build(map, self);
    }

    public ListConversationsRequest setAgentType(String agentType) {
        this.agentType = agentType;
        return this;
    }
    public String getAgentType() {
        return this.agentType;
    }

    public ListConversationsRequest setConversationId(String conversationId) {
        this.conversationId = conversationId;
        return this;
    }
    public String getConversationId() {
        return this.conversationId;
    }

    public ListConversationsRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public ListConversationsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListConversationsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListConversationsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}

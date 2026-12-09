// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListMemorySessionsRequest extends TeaModel {
    /**
     * <p>The agent ID defined by the caller. If specified, it cannot be empty and can be up to 128 UTF-8 bytes in length.</p>
     * 
     * <strong>example:</strong>
     * <p>agent-001</p>
     */
    @NameInMap("agentId")
    public String agentId;

    /**
     * <p>The maximum number of records to return per page. Default value: 100. Valid values: 1 to 100.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next page. Omit this parameter for the first query. To query the next page, use the value returned in the previous response and keep other filter conditions unchanged.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJvZmZzZXQiOjEwMH0=</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The business team ID defined by the caller. If specified, it cannot be empty and can be up to 128 UTF-8 bytes in length.</p>
     * 
     * <strong>example:</strong>
     * <p>team-001</p>
     */
    @NameInMap("teamId")
    public String teamId;

    /**
     * <p>The business user ID defined by the caller. If specified, it cannot be empty and can be up to 128 UTF-8 bytes in length.</p>
     * 
     * <strong>example:</strong>
     * <p>user-001</p>
     */
    @NameInMap("userId")
    public String userId;

    public static ListMemorySessionsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListMemorySessionsRequest self = new ListMemorySessionsRequest();
        return TeaModel.build(map, self);
    }

    public ListMemorySessionsRequest setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }
    public String getAgentId() {
        return this.agentId;
    }

    public ListMemorySessionsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListMemorySessionsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListMemorySessionsRequest setTeamId(String teamId) {
        this.teamId = teamId;
        return this;
    }
    public String getTeamId() {
        return this.teamId;
    }

    public ListMemorySessionsRequest setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

}

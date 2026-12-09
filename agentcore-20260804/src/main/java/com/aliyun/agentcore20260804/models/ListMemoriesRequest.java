// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListMemoriesRequest extends TeaModel {
    /**
     * <p>The agent ID defined by the caller. It cannot be empty when provided and can contain up to 128 UTF-8 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>agent-001</p>
     */
    @NameInMap("agentId")
    public String agentId;

    /**
     * <p>The maximum number of records to return per page. Default value: 50. Valid values: 1 to 100.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next page. Omit this parameter for the first query. To query the next page, use the value returned in the previous response and keep other filtering conditions unchanged.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJvZmZzZXQiOjEwfQ==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The session ID defined by the caller. It cannot be empty when provided and can contain up to 128 UTF-8 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>session-001</p>
     */
    @NameInMap("sessionId")
    public String sessionId;

    /**
     * <p>The memory source used for filtering. Valid values: session_extraction, content_extraction, and direct.</p>
     * 
     * <strong>example:</strong>
     * <p>session_extraction</p>
     */
    @NameInMap("source")
    public String source;

    /**
     * <p>The business team ID defined by the caller. It cannot be empty when provided and can contain up to 128 UTF-8 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>team-001</p>
     */
    @NameInMap("teamId")
    public String teamId;

    /**
     * <p>The memory types used for filtering, passed as a JSON array string. Valid values: semantic, skill, user_profile, and session_summary. If this parameter is omitted or set to [], no filtering by type is applied.</p>
     * 
     * <strong>example:</strong>
     * <p>[&quot;semantic&quot;]</p>
     */
    @NameInMap("types")
    public String types;

    /**
     * <p>The start time for filtering by update time, in RFC 3339 format with a time zone.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-09-23T10:00:00Z</p>
     */
    @NameInMap("updatedAtFrom")
    public String updatedAtFrom;

    /**
     * <p>The end time for filtering by update time, in RFC 3339 format with a time zone.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-09-24T10:00:00Z</p>
     */
    @NameInMap("updatedAtTo")
    public String updatedAtTo;

    /**
     * <p>The business user ID defined by the caller. It cannot be empty when provided and can contain up to 128 UTF-8 bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>user-001</p>
     */
    @NameInMap("userId")
    public String userId;

    /**
     * <p>Specifies whether the memory is valid. A value of false indicates that the memory is revoked and is excluded from valid memory retrieval.</p>
     */
    @NameInMap("valid")
    public Boolean valid;

    public static ListMemoriesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListMemoriesRequest self = new ListMemoriesRequest();
        return TeaModel.build(map, self);
    }

    public ListMemoriesRequest setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }
    public String getAgentId() {
        return this.agentId;
    }

    public ListMemoriesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListMemoriesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListMemoriesRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

    public ListMemoriesRequest setSource(String source) {
        this.source = source;
        return this;
    }
    public String getSource() {
        return this.source;
    }

    public ListMemoriesRequest setTeamId(String teamId) {
        this.teamId = teamId;
        return this;
    }
    public String getTeamId() {
        return this.teamId;
    }

    public ListMemoriesRequest setTypes(String types) {
        this.types = types;
        return this;
    }
    public String getTypes() {
        return this.types;
    }

    public ListMemoriesRequest setUpdatedAtFrom(String updatedAtFrom) {
        this.updatedAtFrom = updatedAtFrom;
        return this;
    }
    public String getUpdatedAtFrom() {
        return this.updatedAtFrom;
    }

    public ListMemoriesRequest setUpdatedAtTo(String updatedAtTo) {
        this.updatedAtTo = updatedAtTo;
        return this;
    }
    public String getUpdatedAtTo() {
        return this.updatedAtTo;
    }

    public ListMemoriesRequest setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

    public ListMemoriesRequest setValid(Boolean valid) {
        this.valid = valid;
        return this;
    }
    public Boolean getValid() {
        return this.valid;
    }

}

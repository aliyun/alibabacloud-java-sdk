// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListLoopieThreadsRequest extends TeaModel {
    /**
     * <p>Filters sessions by the name of the AgentSpace to which the sessions belong.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-space</p>
     */
    @NameInMap("agentspace")
    public String agentspace;

    /**
     * <p>A reserved parameter. Omit this parameter when querying global assistant sessions.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("includeMission")
    public Boolean includeMission;

    /**
     * <p>The maximum number of records to return per page.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Omit this parameter in the first query. For subsequent queries, pass the nextToken value from the previous response and keep the filter conditions unchanged.</p>
     * 
     * <strong>example:</strong>
     * <p>token-example-001</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>A reserved parameter. Omit this parameter when querying global assistant sessions.</p>
     * 
     * <strong>example:</strong>
     * <p>obj-abc123</p>
     */
    @NameInMap("objectId")
    public String objectId;

    /**
     * <p>A reserved parameter. Omit this parameter when querying global assistant sessions.</p>
     * 
     * <strong>example:</strong>
     * <p>resource</p>
     */
    @NameInMap("objectType")
    public String objectType;

    /**
     * <p>Filters sessions by status, such as active or archived. Sessions with completed conversations may have the archived status. Omit this parameter to query all historical sessions.</p>
     * 
     * <strong>example:</strong>
     * <p>active</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>Filters sessions by session ID.</p>
     * 
     * <strong>example:</strong>
     * <p>thread-abc123</p>
     */
    @NameInMap("threadId")
    public String threadId;

    public static ListLoopieThreadsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListLoopieThreadsRequest self = new ListLoopieThreadsRequest();
        return TeaModel.build(map, self);
    }

    public ListLoopieThreadsRequest setAgentspace(String agentspace) {
        this.agentspace = agentspace;
        return this;
    }
    public String getAgentspace() {
        return this.agentspace;
    }

    public ListLoopieThreadsRequest setIncludeMission(Boolean includeMission) {
        this.includeMission = includeMission;
        return this;
    }
    public Boolean getIncludeMission() {
        return this.includeMission;
    }

    public ListLoopieThreadsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListLoopieThreadsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListLoopieThreadsRequest setObjectId(String objectId) {
        this.objectId = objectId;
        return this;
    }
    public String getObjectId() {
        return this.objectId;
    }

    public ListLoopieThreadsRequest setObjectType(String objectType) {
        this.objectType = objectType;
        return this;
    }
    public String getObjectType() {
        return this.objectType;
    }

    public ListLoopieThreadsRequest setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ListLoopieThreadsRequest setThreadId(String threadId) {
        this.threadId = threadId;
        return this;
    }
    public String getThreadId() {
        return this.threadId;
    }

}

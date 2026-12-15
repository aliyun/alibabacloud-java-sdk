// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class ListCopilotSessionsRequest extends TeaModel {
    /**
     * <p>The agent ID. If you do not specify this parameter, the system queries all agent sessions of the current user.</p>
     * 
     * <strong>example:</strong>
     * <p>sysagent</p>
     */
    @NameInMap("agentId")
    public String agentId;

    /**
     * <p>The maximum number of entries per page. Default value: 50. Valid values: 1 to 1000.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token for the next page. Do not specify this parameter in the first request.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The scheduled task ID, which must be a positive integer. If you specify this parameter, sessionType must be omitted or set to cron.</p>
     * 
     * <strong>example:</strong>
     * <p>42</p>
     */
    @NameInMap("scheduledTaskId")
    public Long scheduledTaskId;

    /**
     * <p>The session source. If you do not specify this parameter, sessions are not filtered by source.</p>
     * 
     * <strong>example:</strong>
     * <p>openapi</p>
     */
    @NameInMap("sessionType")
    public String sessionType;

    public static ListCopilotSessionsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCopilotSessionsRequest self = new ListCopilotSessionsRequest();
        return TeaModel.build(map, self);
    }

    public ListCopilotSessionsRequest setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }
    public String getAgentId() {
        return this.agentId;
    }

    public ListCopilotSessionsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListCopilotSessionsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListCopilotSessionsRequest setScheduledTaskId(Long scheduledTaskId) {
        this.scheduledTaskId = scheduledTaskId;
        return this;
    }
    public Long getScheduledTaskId() {
        return this.scheduledTaskId;
    }

    public ListCopilotSessionsRequest setSessionType(String sessionType) {
        this.sessionType = sessionType;
        return this;
    }
    public String getSessionType() {
        return this.sessionType;
    }

}

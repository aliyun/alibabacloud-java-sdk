// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sysom20231230.models;

import com.aliyun.tea.*;

public class ListCopilotSessionMessagesRequest extends TeaModel {
    /**
     * <p>The agent ID retained for backward compatibility with historical calls. This parameter is optional. The entire session is queried based on the sessionId, and this parameter does not affect the query scope of historical events.</p>
     * 
     * <strong>example:</strong>
     * <p>sysagent</p>
     */
    @NameInMap("agentId")
    public String agentId;

    /**
     * <p>The page size retained for backward compatibility with historical calls. Default value: 50. Valid values: 1 to 200. For new integrations, use maxResults instead. If both parameters are specified, maxResults takes precedence.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("limit")
    public Long limit;

    /**
     * <p>The page size. Default value: 50. Valid values: 1 to 1000.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The token for the next page. Do not specify this parameter in the first request. For subsequent requests, use the nextToken value returned in the previous response. Clear this value when you change the filter conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The pagination offset retained for backward compatibility with historical calls. Default value: 0. For new integrations, use nextToken instead. Do not specify this parameter and nextToken at the same time.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("offset")
    public Long offset;

    /**
     * <p>The session ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>s001</p>
     */
    @NameInMap("sessionId")
    public String sessionId;

    public static ListCopilotSessionMessagesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCopilotSessionMessagesRequest self = new ListCopilotSessionMessagesRequest();
        return TeaModel.build(map, self);
    }

    public ListCopilotSessionMessagesRequest setAgentId(String agentId) {
        this.agentId = agentId;
        return this;
    }
    public String getAgentId() {
        return this.agentId;
    }

    public ListCopilotSessionMessagesRequest setLimit(Long limit) {
        this.limit = limit;
        return this;
    }
    public Long getLimit() {
        return this.limit;
    }

    public ListCopilotSessionMessagesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListCopilotSessionMessagesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListCopilotSessionMessagesRequest setOffset(Long offset) {
        this.offset = offset;
        return this;
    }
    public Long getOffset() {
        return this.offset;
    }

    public ListCopilotSessionMessagesRequest setSessionId(String sessionId) {
        this.sessionId = sessionId;
        return this;
    }
    public String getSessionId() {
        return this.sessionId;
    }

}

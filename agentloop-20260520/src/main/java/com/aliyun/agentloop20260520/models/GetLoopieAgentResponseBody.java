// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GetLoopieAgentResponseBody extends TeaModel {
    /**
     * <p>The time when the agent was created. This field is omitted if the creation time is not recorded.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01T08:00:00Z</p>
     */
    @NameInMap("createdAt")
    public String createdAt;

    /**
     * <p>The current description of the agent.</p>
     * 
     * <strong>example:</strong>
     * <p>AgentLoop global assistant</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The business name of the Loopie assistant. This name is used when creating a session.</p>
     * 
     * <strong>example:</strong>
     * <p>agentloop_bot</p>
     */
    @NameInMap("name")
    public String name;

    /**
     * <p>The unique identifier of the request, which is used for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>7B6B5D4C-3F28-4AE2-9BCF-98B4A7A3C211</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The time when the agent was last updated. This field is omitted if the update time is not recorded.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01T09:00:00Z</p>
     */
    @NameInMap("updatedAt")
    public String updatedAt;

    /**
     * <p>The ID of the Alibaba Cloud account to which the agent belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456</p>
     */
    @NameInMap("userId")
    public String userId;

    public static GetLoopieAgentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetLoopieAgentResponseBody self = new GetLoopieAgentResponseBody();
        return TeaModel.build(map, self);
    }

    public GetLoopieAgentResponseBody setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public String getCreatedAt() {
        return this.createdAt;
    }

    public GetLoopieAgentResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public GetLoopieAgentResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public GetLoopieAgentResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetLoopieAgentResponseBody setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public GetLoopieAgentResponseBody setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class CreateLoopieAgentResponseBody extends TeaModel {
    /**
     * <p>The time when the agent was created. This field may be omitted in the creation response. You can call GetLoopieAgent to query it.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-01T08:00:00Z</p>
     */
    @NameInMap("createdAt")
    public String createdAt;

    /**
     * <p>The description submitted in the current request. After a repeated creation, you can call GetLoopieAgent to query the saved description.</p>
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
     * <p>The time when the agent was last updated. This field may be omitted in the creation response. You can call GetLoopieAgent to query it.</p>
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

    public static CreateLoopieAgentResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateLoopieAgentResponseBody self = new CreateLoopieAgentResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateLoopieAgentResponseBody setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public String getCreatedAt() {
        return this.createdAt;
    }

    public CreateLoopieAgentResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateLoopieAgentResponseBody setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

    public CreateLoopieAgentResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateLoopieAgentResponseBody setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }
    public String getUpdatedAt() {
        return this.updatedAt;
    }

    public CreateLoopieAgentResponseBody setUserId(String userId) {
        this.userId = userId;
        return this;
    }
    public String getUserId() {
        return this.userId;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class CreateLoopieAgentRequest extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>AgentLoop 全局助手</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <strong>example:</strong>
     * <p>agentloop_bot</p>
     */
    @NameInMap("name")
    public String name;

    public static CreateLoopieAgentRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateLoopieAgentRequest self = new CreateLoopieAgentRequest();
        return TeaModel.build(map, self);
    }

    public CreateLoopieAgentRequest setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public CreateLoopieAgentRequest setName(String name) {
        this.name = name;
        return this;
    }
    public String getName() {
        return this.name;
    }

}

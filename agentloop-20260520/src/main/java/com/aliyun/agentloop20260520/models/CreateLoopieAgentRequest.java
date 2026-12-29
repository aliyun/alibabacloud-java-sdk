// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class CreateLoopieAgentRequest extends TeaModel {
    /**
     * <p>The description of the agent. The existing description is not updated when you repeatedly create the agent.</p>
     * 
     * <strong>example:</strong>
     * <p>AgentLoop global assistant</p>
     */
    @NameInMap("description")
    public String description;

    /**
     * <p>The business name of the Loopie assistant. This parameter is required. Set this parameter to agentloop_bot.</p>
     * 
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

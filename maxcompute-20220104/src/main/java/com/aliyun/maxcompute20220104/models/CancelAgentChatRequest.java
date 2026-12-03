// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CancelAgentChatRequest extends TeaModel {
    /**
     * <p>The agent type. Valid values: MaxAgent (default, MaxCompute intelligent assistant) and DataAgent (data analytics agent).</p>
     * 
     * <strong>example:</strong>
     * <p>DataAgent</p>
     */
    @NameInMap("agentType")
    public String agentType;

    /**
     * <p>The ID of the conversation to stop.</p>
     * 
     * <strong>example:</strong>
     * <p>123456789012****#cn-shanghai#1ee04bea-0488-46b6-b85b-827e3cd37e55</p>
     */
    @NameInMap("conversationId")
    public String conversationId;

    /**
     * <p>The ID of the turn to cancel, which can be up to 128 characters in length. If you specify this parameter, only the run corresponding to this turn is canceled. This prevents accidental cancellation of newly initiated turns in the same conversation. If you do not specify this parameter, the current active run is canceled.</p>
     * 
     * <strong>example:</strong>
     * <p>9f8e7d6c5b4a39281706f5e4d3c2b1a0</p>
     */
    @NameInMap("expectedTurnId")
    public String expectedTurnId;

    public static CancelAgentChatRequest build(java.util.Map<String, ?> map) throws Exception {
        CancelAgentChatRequest self = new CancelAgentChatRequest();
        return TeaModel.build(map, self);
    }

    public CancelAgentChatRequest setAgentType(String agentType) {
        this.agentType = agentType;
        return this;
    }
    public String getAgentType() {
        return this.agentType;
    }

    public CancelAgentChatRequest setConversationId(String conversationId) {
        this.conversationId = conversationId;
        return this;
    }
    public String getConversationId() {
        return this.conversationId;
    }

    public CancelAgentChatRequest setExpectedTurnId(String expectedTurnId) {
        this.expectedTurnId = expectedTurnId;
        return this;
    }
    public String getExpectedTurnId() {
        return this.expectedTurnId;
    }

}

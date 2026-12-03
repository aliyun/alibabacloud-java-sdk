// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class RespondAgentActionRequest extends TeaModel {
    /**
     * <p>The ID of the action to respond to. This value is obtained from the action_id field of the action event in the ChatSse event stream.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>exec:01J5ZKQ8M7N2P4R6T8V0W2X4Y6</p>
     */
    @NameInMap("actionId")
    public String actionId;

    /**
     * <p>The action type. Valid values: exec (command execution approval), plugin (plugin operation approval), and question (clarification question). If this parameter is not specified, the type is inferred from the prefix of the actionId.</p>
     * 
     * <strong>example:</strong>
     * <p>exec</p>
     */
    @NameInMap("actionKind")
    public String actionKind;

    /**
     * <p>The agent type. Valid values: MaxAgent (default, MaxCompute intelligent assistant) and DataAgent (data analytics agent).</p>
     * 
     * <strong>example:</strong>
     * <p>DataAgent</p>
     */
    @NameInMap("agentType")
    public String agentType;

    /**
     * <p>The conversation ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>123456789012****#cn-shanghai#1ee04bea-0488-46b6-b85b-827e3cd37e55</p>
     */
    @NameInMap("conversationId")
    public String conversationId;

    /**
     * <p>The approval decision. This parameter is required for approval actions. Valid values: allow-once (allows the action this time) and deny (rejects the action). The value allow-always is not accepted. This field is ignored for question actions. Use optionIds and freeText to answer questions instead.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>allow-once</p>
     */
    @NameInMap("decision")
    public String decision;

    /**
     * <p>The free-text answer for question actions. The maximum length is 2,048 characters. This parameter is accepted only when the question allows free-text answers.</p>
     * 
     * <strong>example:</strong>
     * <p>Analyze the data for the last 30 days</p>
     */
    @NameInMap("freeText")
    public String freeText;

    /**
     * <p>The list of option IDs for question actions. A maximum of six options are allowed. For single-choice questions, a maximum of one option is allowed. You can specify zero options, but you must provide a non-empty freeText value in this case.</p>
     */
    @NameInMap("optionIds")
    public java.util.List<String> optionIds;

    /**
     * <p>A reserved field. The server does not consume this field.</p>
     * 
     * <strong>example:</strong>
     * <p>Supplementary description</p>
     */
    @NameInMap("responseText")
    public String responseText;

    public static RespondAgentActionRequest build(java.util.Map<String, ?> map) throws Exception {
        RespondAgentActionRequest self = new RespondAgentActionRequest();
        return TeaModel.build(map, self);
    }

    public RespondAgentActionRequest setActionId(String actionId) {
        this.actionId = actionId;
        return this;
    }
    public String getActionId() {
        return this.actionId;
    }

    public RespondAgentActionRequest setActionKind(String actionKind) {
        this.actionKind = actionKind;
        return this;
    }
    public String getActionKind() {
        return this.actionKind;
    }

    public RespondAgentActionRequest setAgentType(String agentType) {
        this.agentType = agentType;
        return this;
    }
    public String getAgentType() {
        return this.agentType;
    }

    public RespondAgentActionRequest setConversationId(String conversationId) {
        this.conversationId = conversationId;
        return this;
    }
    public String getConversationId() {
        return this.conversationId;
    }

    public RespondAgentActionRequest setDecision(String decision) {
        this.decision = decision;
        return this;
    }
    public String getDecision() {
        return this.decision;
    }

    public RespondAgentActionRequest setFreeText(String freeText) {
        this.freeText = freeText;
        return this;
    }
    public String getFreeText() {
        return this.freeText;
    }

    public RespondAgentActionRequest setOptionIds(java.util.List<String> optionIds) {
        this.optionIds = optionIds;
        return this;
    }
    public java.util.List<String> getOptionIds() {
        return this.optionIds;
    }

    public RespondAgentActionRequest setResponseText(String responseText) {
        this.responseText = responseText;
        return this;
    }
    public String getResponseText() {
        return this.responseText;
    }

}

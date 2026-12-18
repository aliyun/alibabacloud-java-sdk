// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateMemoryRuleRequest extends TeaModel {
    /**
     * <p>The request body for this operation.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public CreateMemoryRuleRequestBody body;

    public static CreateMemoryRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateMemoryRuleRequest self = new CreateMemoryRuleRequest();
        return TeaModel.build(map, self);
    }

    public CreateMemoryRuleRequest setBody(CreateMemoryRuleRequestBody body) {
        this.body = body;
        return this;
    }
    public CreateMemoryRuleRequestBody getBody() {
        return this.body;
    }

    public static class CreateMemoryRuleRequestBodyStrategy extends TeaModel {
        /**
         * <p>The custom extraction requirements used to restrict the content to be retained. If a conflict occurs with the extraction instructions of the memory store, the settings of this rule prevail. The auto type does not support non-empty instructions.</p>
         * 
         * <strong>example:</strong>
         * <p>Retain only long-term preferences explicitly expressed by the user</p>
         */
        @NameInMap("instruction")
        public String instruction;

        /**
         * <p>The type of the memory extraction strategy. Valid values: auto (automatic extraction, which currently generates semantic memories), semantic (semantic memory), skill (skill memory), user_profile (user preference), and session_summary (session summary).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>auto</p>
         */
        @NameInMap("type")
        public String type;

        public static CreateMemoryRuleRequestBodyStrategy build(java.util.Map<String, ?> map) throws Exception {
            CreateMemoryRuleRequestBodyStrategy self = new CreateMemoryRuleRequestBodyStrategy();
            return TeaModel.build(map, self);
        }

        public CreateMemoryRuleRequestBodyStrategy setInstruction(String instruction) {
            this.instruction = instruction;
            return this;
        }
        public String getInstruction() {
            return this.instruction;
        }

        public CreateMemoryRuleRequestBodyStrategy setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class CreateMemoryRuleRequestBodyTrigger extends TeaModel {
        /**
         * <p>Timing starts when the server receives the earliest pending message in the same session, and extraction is triggered when the specified interval is reached. Subsequent messages do not reset the timer. Extraction is not triggered when there are no pending messages. Unit: seconds. Valid values: 10 to 3,000. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("intervalSeconds")
        public Integer intervalSeconds;

        /**
         * <p>Extraction is triggered when the cumulative number of pending messages in the same session reaches this threshold. Each message is counted once, regardless of the role and message type. Valid values: 1 to 50. Default value: 6.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("messageCount")
        public Integer messageCount;

        /**
         * <p>Extraction is triggered when the cumulative number of tokens in the text of pending messages in the same session reaches this threshold. Valid values: 100 to 500,000. Default value: 5,000.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("tokenCount")
        public Integer tokenCount;

        public static CreateMemoryRuleRequestBodyTrigger build(java.util.Map<String, ?> map) throws Exception {
            CreateMemoryRuleRequestBodyTrigger self = new CreateMemoryRuleRequestBodyTrigger();
            return TeaModel.build(map, self);
        }

        public CreateMemoryRuleRequestBodyTrigger setIntervalSeconds(Integer intervalSeconds) {
            this.intervalSeconds = intervalSeconds;
            return this;
        }
        public Integer getIntervalSeconds() {
            return this.intervalSeconds;
        }

        public CreateMemoryRuleRequestBodyTrigger setMessageCount(Integer messageCount) {
            this.messageCount = messageCount;
            return this;
        }
        public Integer getMessageCount() {
            return this.messageCount;
        }

        public CreateMemoryRuleRequestBodyTrigger setTokenCount(Integer tokenCount) {
            this.tokenCount = tokenCount;
            return this;
        }
        public Integer getTokenCount() {
            return this.tokenCount;
        }

    }

    public static class CreateMemoryRuleRequestBody extends TeaModel {
        /**
         * <p>The description of the memory rule. The description can be up to 1,024 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Extract long-term preferences explicitly expressed by the user</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>Specifies whether the rule is enabled. If this parameter is omitted during creation, the default value is true.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The name of the memory rule. The name must be 1 to 128 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Long-term preferences</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The memory extraction strategy, which includes the strategy type and custom extraction requirements.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("strategy")
        public CreateMemoryRuleRequestBodyStrategy strategy;

        /**
         * <p>If this parameter is omitted or an empty object {} is passed, the system default strategy is used. For a non-empty object, missing conditions are filled with default values (6 messages, 5,000 tokens, and 20 seconds). Extraction is triggered when any condition is met.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("trigger")
        public CreateMemoryRuleRequestBodyTrigger trigger;

        public static CreateMemoryRuleRequestBody build(java.util.Map<String, ?> map) throws Exception {
            CreateMemoryRuleRequestBody self = new CreateMemoryRuleRequestBody();
            return TeaModel.build(map, self);
        }

        public CreateMemoryRuleRequestBody setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public CreateMemoryRuleRequestBody setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public CreateMemoryRuleRequestBody setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateMemoryRuleRequestBody setStrategy(CreateMemoryRuleRequestBodyStrategy strategy) {
            this.strategy = strategy;
            return this;
        }
        public CreateMemoryRuleRequestBodyStrategy getStrategy() {
            return this.strategy;
        }

        public CreateMemoryRuleRequestBody setTrigger(CreateMemoryRuleRequestBodyTrigger trigger) {
            this.trigger = trigger;
            return this;
        }
        public CreateMemoryRuleRequestBodyTrigger getTrigger() {
            return this.trigger;
        }

    }

}

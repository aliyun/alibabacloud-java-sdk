// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateMemoryRuleRequest extends TeaModel {
    /**
     * <p>The request body for this operation.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public UpdateMemoryRuleRequestBody body;

    public static UpdateMemoryRuleRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateMemoryRuleRequest self = new UpdateMemoryRuleRequest();
        return TeaModel.build(map, self);
    }

    public UpdateMemoryRuleRequest setBody(UpdateMemoryRuleRequestBody body) {
        this.body = body;
        return this;
    }
    public UpdateMemoryRuleRequestBody getBody() {
        return this.body;
    }

    public static class UpdateMemoryRuleRequestBodyStrategy extends TeaModel {
        /**
         * <p>The extraction requirements to update. If omitted, the original value is retained. If an empty string is provided, the value is cleared. The auto type does not support non-empty instructions. When switching to auto, you must clear existing instructions.</p>
         * 
         * <strong>example:</strong>
         * <p>Retain only long-term preferences explicitly expressed by the user</p>
         */
        @NameInMap("instruction")
        public String instruction;

        /**
         * <p>The type of the memory extraction strategy. Valid values: auto (automatic extraction, which currently generates semantic memories), semantic (semantic memory), skill (skill memory), user_profile (user preference), and session_summary (session summary).</p>
         * 
         * <strong>example:</strong>
         * <p>auto</p>
         */
        @NameInMap("type")
        public String type;

        public static UpdateMemoryRuleRequestBodyStrategy build(java.util.Map<String, ?> map) throws Exception {
            UpdateMemoryRuleRequestBodyStrategy self = new UpdateMemoryRuleRequestBodyStrategy();
            return TeaModel.build(map, self);
        }

        public UpdateMemoryRuleRequestBodyStrategy setInstruction(String instruction) {
            this.instruction = instruction;
            return this;
        }
        public String getInstruction() {
            return this.instruction;
        }

        public UpdateMemoryRuleRequestBodyStrategy setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateMemoryRuleRequestBodyTrigger extends TeaModel {
        /**
         * <p>Timing starts from the first new message in the same session. Extraction is triggered after the specified time elapses. Valid values: 10 to 3000.</p>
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
         * <p>Extraction is triggered when the cumulative number of new messages in the same session reaches the specified threshold. Valid values: 1 to 50.</p>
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
         * <p>Extraction is triggered when the cumulative number of tokens in the text of new messages within the same session reaches the specified threshold. Valid values: 100 to 500000. If the message count is not configured simultaneously, extraction is also triggered when the cumulative number of messages reaches 100.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("tokenCount")
        public Integer tokenCount;

        public static UpdateMemoryRuleRequestBodyTrigger build(java.util.Map<String, ?> map) throws Exception {
            UpdateMemoryRuleRequestBodyTrigger self = new UpdateMemoryRuleRequestBodyTrigger();
            return TeaModel.build(map, self);
        }

        public UpdateMemoryRuleRequestBodyTrigger setIntervalSeconds(Integer intervalSeconds) {
            this.intervalSeconds = intervalSeconds;
            return this;
        }
        public Integer getIntervalSeconds() {
            return this.intervalSeconds;
        }

        public UpdateMemoryRuleRequestBodyTrigger setMessageCount(Integer messageCount) {
            this.messageCount = messageCount;
            return this;
        }
        public Integer getMessageCount() {
            return this.messageCount;
        }

        public UpdateMemoryRuleRequestBodyTrigger setTokenCount(Integer tokenCount) {
            this.tokenCount = tokenCount;
            return this;
        }
        public Integer getTokenCount() {
            return this.tokenCount;
        }

    }

    public static class UpdateMemoryRuleRequestBody extends TeaModel {
        /**
         * <p>The description of the memory rule. The description can be up to 1,024 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Extract long-term preferences explicitly expressed by the user</p>
         */
        @NameInMap("description")
        public String description;

        /**
         * <p>Specifies whether the rule is enabled.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The name of the memory rule. The name must be 1 to 128 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Long-term preferences</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The memory extraction strategy, including the strategy type and custom extraction requirements.</p>
         */
        @NameInMap("strategy")
        public UpdateMemoryRuleRequestBodyStrategy strategy;

        /**
         * <p>The newly configured conditions replace the existing conditions. Extraction is triggered when any condition is met. If omitted, the original settings are retained. If {} is passed, the system default policy is restored.</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("trigger")
        public UpdateMemoryRuleRequestBodyTrigger trigger;

        public static UpdateMemoryRuleRequestBody build(java.util.Map<String, ?> map) throws Exception {
            UpdateMemoryRuleRequestBody self = new UpdateMemoryRuleRequestBody();
            return TeaModel.build(map, self);
        }

        public UpdateMemoryRuleRequestBody setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateMemoryRuleRequestBody setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public UpdateMemoryRuleRequestBody setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateMemoryRuleRequestBody setStrategy(UpdateMemoryRuleRequestBodyStrategy strategy) {
            this.strategy = strategy;
            return this;
        }
        public UpdateMemoryRuleRequestBodyStrategy getStrategy() {
            return this.strategy;
        }

        public UpdateMemoryRuleRequestBody setTrigger(UpdateMemoryRuleRequestBodyTrigger trigger) {
            this.trigger = trigger;
            return this;
        }
        public UpdateMemoryRuleRequestBodyTrigger getTrigger() {
            return this.trigger;
        }

    }

}

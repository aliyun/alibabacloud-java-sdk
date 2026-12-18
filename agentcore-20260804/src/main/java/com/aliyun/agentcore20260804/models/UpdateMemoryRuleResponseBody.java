// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UpdateMemoryRuleResponseBody extends TeaModel {
    /**
     * <p>The code returned for the request.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The processing result of the request.</p>
     */
    @NameInMap("data")
    public UpdateMemoryRuleResponseBodyData data;

    /**
     * <p>The HTTP status code returned for the request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The description of the request processing result.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The unique identifier of the request. Provide this value when troubleshooting API call issues.</p>
     * 
     * <strong>example:</strong>
     * <p>01A00000-0000-0000-0000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request was successful.</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static UpdateMemoryRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateMemoryRuleResponseBody self = new UpdateMemoryRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateMemoryRuleResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UpdateMemoryRuleResponseBody setData(UpdateMemoryRuleResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UpdateMemoryRuleResponseBodyData getData() {
        return this.data;
    }

    public UpdateMemoryRuleResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public UpdateMemoryRuleResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UpdateMemoryRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateMemoryRuleResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UpdateMemoryRuleResponseBodyDataStrategy extends TeaModel {
        /**
         * <p>The custom extraction requirements used to limit the content to be retained. If a conflict occurs with the memory store extraction instruction, this rule takes precedence. Non-empty instructions are not supported for the auto type.</p>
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

        public static UpdateMemoryRuleResponseBodyDataStrategy build(java.util.Map<String, ?> map) throws Exception {
            UpdateMemoryRuleResponseBodyDataStrategy self = new UpdateMemoryRuleResponseBodyDataStrategy();
            return TeaModel.build(map, self);
        }

        public UpdateMemoryRuleResponseBodyDataStrategy setInstruction(String instruction) {
            this.instruction = instruction;
            return this;
        }
        public String getInstruction() {
            return this.instruction;
        }

        public UpdateMemoryRuleResponseBodyDataStrategy setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class UpdateMemoryRuleResponseBodyDataTrigger extends TeaModel {
        /**
         * <p>The time interval after which extraction is triggered. Timing starts when the server receives the earliest message to be extracted in the same session. Subsequent messages do not reset the timer. Extraction is not triggered if there are no messages to be extracted. Unit: seconds. Valid values: 10 to 3,000. Default value: 20.</p>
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
         * <p>The threshold for the cumulative number of messages to be extracted in the same session. Each message is counted once, regardless of the role and message type. Valid values: 1 to 50. Default value: 6.</p>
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
         * <p>The threshold for the cumulative number of tokens in the text of messages to be extracted in the same session. Valid values: 100 to 500,000. Default value: 5,000.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("tokenCount")
        public Integer tokenCount;

        public static UpdateMemoryRuleResponseBodyDataTrigger build(java.util.Map<String, ?> map) throws Exception {
            UpdateMemoryRuleResponseBodyDataTrigger self = new UpdateMemoryRuleResponseBodyDataTrigger();
            return TeaModel.build(map, self);
        }

        public UpdateMemoryRuleResponseBodyDataTrigger setIntervalSeconds(Integer intervalSeconds) {
            this.intervalSeconds = intervalSeconds;
            return this;
        }
        public Integer getIntervalSeconds() {
            return this.intervalSeconds;
        }

        public UpdateMemoryRuleResponseBodyDataTrigger setMessageCount(Integer messageCount) {
            this.messageCount = messageCount;
            return this;
        }
        public Integer getMessageCount() {
            return this.messageCount;
        }

        public UpdateMemoryRuleResponseBodyDataTrigger setTokenCount(Integer tokenCount) {
            this.tokenCount = tokenCount;
            return this;
        }
        public Integer getTokenCount() {
            return this.tokenCount;
        }

    }

    public static class UpdateMemoryRuleResponseBodyData extends TeaModel {
        /**
         * <p>The creation time in RFC 3339 format with a time zone.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-23T10:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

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
         * <p>This parameter is required.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The unique identifier of the memory store.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ms-2f5f9c5a8d0e4c3b</p>
         */
        @NameInMap("memoryStoreId")
        public String memoryStoreId;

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
         * <p>The unique ID of the memory rule.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>rule-2f5f9c5a8d0e4c3b</p>
         */
        @NameInMap("ruleId")
        public String ruleId;

        /**
         * <p>The memory extraction strategy, including the strategy type and custom extraction requirements.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("strategy")
        public UpdateMemoryRuleResponseBodyDataStrategy strategy;

        /**
         * <p>The custom conditions returned after default values are populated. Extraction is triggered when any condition is met. This field is not returned when the system default policy is used.</p>
         */
        @NameInMap("trigger")
        public UpdateMemoryRuleResponseBodyDataTrigger trigger;

        /**
         * <p>The last update time in RFC 3339 format with a time zone.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-23T10:00:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static UpdateMemoryRuleResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UpdateMemoryRuleResponseBodyData self = new UpdateMemoryRuleResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UpdateMemoryRuleResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public UpdateMemoryRuleResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public UpdateMemoryRuleResponseBodyData setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public UpdateMemoryRuleResponseBodyData setMemoryStoreId(String memoryStoreId) {
            this.memoryStoreId = memoryStoreId;
            return this;
        }
        public String getMemoryStoreId() {
            return this.memoryStoreId;
        }

        public UpdateMemoryRuleResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public UpdateMemoryRuleResponseBodyData setRuleId(String ruleId) {
            this.ruleId = ruleId;
            return this;
        }
        public String getRuleId() {
            return this.ruleId;
        }

        public UpdateMemoryRuleResponseBodyData setStrategy(UpdateMemoryRuleResponseBodyDataStrategy strategy) {
            this.strategy = strategy;
            return this;
        }
        public UpdateMemoryRuleResponseBodyDataStrategy getStrategy() {
            return this.strategy;
        }

        public UpdateMemoryRuleResponseBodyData setTrigger(UpdateMemoryRuleResponseBodyDataTrigger trigger) {
            this.trigger = trigger;
            return this;
        }
        public UpdateMemoryRuleResponseBodyDataTrigger getTrigger() {
            return this.trigger;
        }

        public UpdateMemoryRuleResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetMemoryRuleResponseBody extends TeaModel {
    /**
     * <p>The code of the request processing result.</p>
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
    public GetMemoryRuleResponseBodyData data;

    /**
     * <p>The HTTP status code corresponding to the request processing result.</p>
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
     * <p>The unique identifier of the request. You can provide this value for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>01A00000-0000-0000-0000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static GetMemoryRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetMemoryRuleResponseBody self = new GetMemoryRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public GetMemoryRuleResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetMemoryRuleResponseBody setData(GetMemoryRuleResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetMemoryRuleResponseBodyData getData() {
        return this.data;
    }

    public GetMemoryRuleResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetMemoryRuleResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetMemoryRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetMemoryRuleResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetMemoryRuleResponseBodyDataStrategy extends TeaModel {
        /**
         * <p>The custom extraction requirements used to restrict the content to be retained. If a conflict occurs with the memory store extraction instruction, the settings of this rule prevail. The auto type does not support non-empty instructions.</p>
         * 
         * <strong>example:</strong>
         * <p>Retain only long-term preferences explicitly expressed by the user</p>
         */
        @NameInMap("instruction")
        public String instruction;

        /**
         * <p>The type of the memory extraction strategy. Valid values: auto (automatic extraction, which currently generates semantic memories), semantic (semantic memory), skill (skill), user_profile (user preference), and session_summary (session summary).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>auto</p>
         */
        @NameInMap("type")
        public String type;

        public static GetMemoryRuleResponseBodyDataStrategy build(java.util.Map<String, ?> map) throws Exception {
            GetMemoryRuleResponseBodyDataStrategy self = new GetMemoryRuleResponseBodyDataStrategy();
            return TeaModel.build(map, self);
        }

        public GetMemoryRuleResponseBodyDataStrategy setInstruction(String instruction) {
            this.instruction = instruction;
            return this;
        }
        public String getInstruction() {
            return this.instruction;
        }

        public GetMemoryRuleResponseBodyDataStrategy setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class GetMemoryRuleResponseBodyDataTrigger extends TeaModel {
        /**
         * <p>The trigger interval. Timing starts when the server receives the earliest message to be extracted in the same session, and extraction is triggered when the specified interval is reached. Subsequent messages do not reset the timer. Extraction is not triggered when there are no messages to be extracted. Unit: seconds. Valid values: 10 to 3,000. Default value: 20.</p>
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
         * <p>The threshold for the number of messages to be extracted in the same session. Extraction is triggered when the cumulative number of messages reaches this value. Each message is counted once, regardless of the role and message type. Valid values: 1 to 50. Default value: 6.</p>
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
         * <p>The threshold for the number of tokens in the text of messages to be extracted in the same session. Extraction is triggered when the cumulative number of tokens reaches this value. Valid values: 100 to 500,000. Default value: 5,000.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("tokenCount")
        public Integer tokenCount;

        public static GetMemoryRuleResponseBodyDataTrigger build(java.util.Map<String, ?> map) throws Exception {
            GetMemoryRuleResponseBodyDataTrigger self = new GetMemoryRuleResponseBodyDataTrigger();
            return TeaModel.build(map, self);
        }

        public GetMemoryRuleResponseBodyDataTrigger setIntervalSeconds(Integer intervalSeconds) {
            this.intervalSeconds = intervalSeconds;
            return this;
        }
        public Integer getIntervalSeconds() {
            return this.intervalSeconds;
        }

        public GetMemoryRuleResponseBodyDataTrigger setMessageCount(Integer messageCount) {
            this.messageCount = messageCount;
            return this;
        }
        public Integer getMessageCount() {
            return this.messageCount;
        }

        public GetMemoryRuleResponseBodyDataTrigger setTokenCount(Integer tokenCount) {
            this.tokenCount = tokenCount;
            return this;
        }
        public Integer getTokenCount() {
            return this.tokenCount;
        }

    }

    public static class GetMemoryRuleResponseBodyData extends TeaModel {
        /**
         * <p>The time when the rule was created. The time is in RFC 3339 format with time zone information.</p>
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
         * <p>Indicates whether the rule is enabled.</p>
         * <p>This parameter is required.</p>
         */
        @NameInMap("enabled")
        public Boolean enabled;

        /**
         * <p>The number of failed tasks corresponding to the rule.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("failedTaskCount")
        public Long failedTaskCount;

        /**
         * <p>The start time of the latest task. The time is in RFC 3339 format with time zone information.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-23T10:00:00Z</p>
         */
        @NameInMap("lastExecutedAt")
        public String lastExecutedAt;

        /**
         * <p>The ID of the latest task for the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>task-2f5f9c5a8d0e4c3b</p>
         */
        @NameInMap("lastTaskId")
        public String lastTaskId;

        /**
         * <p>The execution status of the latest task for the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCEEDED</p>
         */
        @NameInMap("lastTaskStatus")
        public String lastTaskStatus;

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
         * <p>The unique identifier of the memory rule.</p>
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
        public GetMemoryRuleResponseBodyDataStrategy strategy;

        /**
         * <p>The number of successful tasks corresponding to the rule.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("succeededTaskCount")
        public Long succeededTaskCount;

        /**
         * <p>The total number of tasks corresponding to the rule.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        @NameInMap("taskCount")
        public Long taskCount;

        /**
         * <p>Returns all custom conditions with default values populated. Extraction is triggered when any condition is met. This field is not returned when the system default strategy is used.</p>
         */
        @NameInMap("trigger")
        public GetMemoryRuleResponseBodyDataTrigger trigger;

        /**
         * <p>The time when the rule was last updated. The time is in RFC 3339 format with time zone information.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-23T10:00:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static GetMemoryRuleResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetMemoryRuleResponseBodyData self = new GetMemoryRuleResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetMemoryRuleResponseBodyData setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public GetMemoryRuleResponseBodyData setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public GetMemoryRuleResponseBodyData setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public GetMemoryRuleResponseBodyData setFailedTaskCount(Long failedTaskCount) {
            this.failedTaskCount = failedTaskCount;
            return this;
        }
        public Long getFailedTaskCount() {
            return this.failedTaskCount;
        }

        public GetMemoryRuleResponseBodyData setLastExecutedAt(String lastExecutedAt) {
            this.lastExecutedAt = lastExecutedAt;
            return this;
        }
        public String getLastExecutedAt() {
            return this.lastExecutedAt;
        }

        public GetMemoryRuleResponseBodyData setLastTaskId(String lastTaskId) {
            this.lastTaskId = lastTaskId;
            return this;
        }
        public String getLastTaskId() {
            return this.lastTaskId;
        }

        public GetMemoryRuleResponseBodyData setLastTaskStatus(String lastTaskStatus) {
            this.lastTaskStatus = lastTaskStatus;
            return this;
        }
        public String getLastTaskStatus() {
            return this.lastTaskStatus;
        }

        public GetMemoryRuleResponseBodyData setMemoryStoreId(String memoryStoreId) {
            this.memoryStoreId = memoryStoreId;
            return this;
        }
        public String getMemoryStoreId() {
            return this.memoryStoreId;
        }

        public GetMemoryRuleResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetMemoryRuleResponseBodyData setRuleId(String ruleId) {
            this.ruleId = ruleId;
            return this;
        }
        public String getRuleId() {
            return this.ruleId;
        }

        public GetMemoryRuleResponseBodyData setStrategy(GetMemoryRuleResponseBodyDataStrategy strategy) {
            this.strategy = strategy;
            return this;
        }
        public GetMemoryRuleResponseBodyDataStrategy getStrategy() {
            return this.strategy;
        }

        public GetMemoryRuleResponseBodyData setSucceededTaskCount(Long succeededTaskCount) {
            this.succeededTaskCount = succeededTaskCount;
            return this;
        }
        public Long getSucceededTaskCount() {
            return this.succeededTaskCount;
        }

        public GetMemoryRuleResponseBodyData setTaskCount(Long taskCount) {
            this.taskCount = taskCount;
            return this;
        }
        public Long getTaskCount() {
            return this.taskCount;
        }

        public GetMemoryRuleResponseBodyData setTrigger(GetMemoryRuleResponseBodyDataTrigger trigger) {
            this.trigger = trigger;
            return this;
        }
        public GetMemoryRuleResponseBodyDataTrigger getTrigger() {
            return this.trigger;
        }

        public GetMemoryRuleResponseBodyData setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

}

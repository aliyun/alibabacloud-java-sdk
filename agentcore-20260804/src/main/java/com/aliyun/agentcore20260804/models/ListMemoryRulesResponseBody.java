// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListMemoryRulesResponseBody extends TeaModel {
    /**
     * <p>The result code of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The HTTP status code corresponding to the request processing result.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The records on the current page.</p>
     */
    @NameInMap("items")
    public java.util.List<ListMemoryRulesResponseBodyItems> items;

    /**
     * <p>The maximum number of records to return per page. Default value: 100. Valid values: 1 to 100.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The description of the request processing result.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The token for the next page. If this parameter is not returned, no more results exist.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJvZmZzZXQiOjIwMH0=</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The unique ID of the request. You can provide this value when troubleshooting call issues.</p>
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

    /**
     * <p>The total number of records that meet the filter conditions. This field may be empty if statistics are not provided.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("totalCount")
    public Long totalCount;

    public static ListMemoryRulesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListMemoryRulesResponseBody self = new ListMemoryRulesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListMemoryRulesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListMemoryRulesResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListMemoryRulesResponseBody setItems(java.util.List<ListMemoryRulesResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListMemoryRulesResponseBodyItems> getItems() {
        return this.items;
    }

    public ListMemoryRulesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListMemoryRulesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListMemoryRulesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListMemoryRulesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListMemoryRulesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ListMemoryRulesResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListMemoryRulesResponseBodyItemsStrategy extends TeaModel {
        /**
         * <p>The custom extraction requirements used to restrict the content to be retained. If a conflict occurs with the memory store extraction instruction, the settings of this rule prevail. The auto type does not support non-empty instructions.</p>
         * 
         * <strong>example:</strong>
         * <p>Retain only long-term preferences explicitly expressed by the user</p>
         */
        @NameInMap("instruction")
        public String instruction;

        /**
         * <p>The type of the memory extraction strategy. Valid values:</p>
         * <ul>
         * <li>auto: Automatic extraction, which currently generates semantic memories.</li>
         * <li>semantic: Semantic memory.</li>
         * <li>skill: Skill memory.</li>
         * <li>user_profile: User preference.</li>
         * <li>session_summary: Session summary.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>auto</p>
         */
        @NameInMap("type")
        public String type;

        public static ListMemoryRulesResponseBodyItemsStrategy build(java.util.Map<String, ?> map) throws Exception {
            ListMemoryRulesResponseBodyItemsStrategy self = new ListMemoryRulesResponseBodyItemsStrategy();
            return TeaModel.build(map, self);
        }

        public ListMemoryRulesResponseBodyItemsStrategy setInstruction(String instruction) {
            this.instruction = instruction;
            return this;
        }
        public String getInstruction() {
            return this.instruction;
        }

        public ListMemoryRulesResponseBodyItemsStrategy setType(String type) {
            this.type = type;
            return this;
        }
        public String getType() {
            return this.type;
        }

    }

    public static class ListMemoryRulesResponseBodyItemsTrigger extends TeaModel {
        /**
         * <p>The time interval for triggering extraction. Timing starts when the server receives the earliest message to be extracted in the same session, and extraction is triggered when the specified interval is reached. Subsequent messages do not reset the timer. Extraction is not triggered when there are no messages to be extracted. Unit: seconds. Valid values: 10 to 3,000. Default value for custom settings: 20.</p>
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
         * <p>The threshold for the number of messages to be extracted in the same session. Extraction is triggered when the cumulative number of messages reaches this value. Each message is counted once, regardless of the role and message type. Valid values: 1 to 50. Default value for custom settings: 6.</p>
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
         * <p>The threshold for the number of tokens in the text of messages to be extracted in the same session. Extraction is triggered when the cumulative number of tokens reaches this value. Valid values: 100 to 500,000. Default value for custom settings: 5,000.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         * 
         * <strong>if can be null:</strong>
         * <p>false</p>
         */
        @NameInMap("tokenCount")
        public Integer tokenCount;

        public static ListMemoryRulesResponseBodyItemsTrigger build(java.util.Map<String, ?> map) throws Exception {
            ListMemoryRulesResponseBodyItemsTrigger self = new ListMemoryRulesResponseBodyItemsTrigger();
            return TeaModel.build(map, self);
        }

        public ListMemoryRulesResponseBodyItemsTrigger setIntervalSeconds(Integer intervalSeconds) {
            this.intervalSeconds = intervalSeconds;
            return this;
        }
        public Integer getIntervalSeconds() {
            return this.intervalSeconds;
        }

        public ListMemoryRulesResponseBodyItemsTrigger setMessageCount(Integer messageCount) {
            this.messageCount = messageCount;
            return this;
        }
        public Integer getMessageCount() {
            return this.messageCount;
        }

        public ListMemoryRulesResponseBodyItemsTrigger setTokenCount(Integer tokenCount) {
            this.tokenCount = tokenCount;
            return this;
        }
        public Integer getTokenCount() {
            return this.tokenCount;
        }

    }

    public static class ListMemoryRulesResponseBodyItems extends TeaModel {
        /**
         * <p>The time when the rule was created. The time is displayed in the RFC 3339 format with a time zone.</p>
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
         * <p>The unique ID of the memory store.</p>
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
         * <p>Long-term preference</p>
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
        public ListMemoryRulesResponseBodyItemsStrategy strategy;

        /**
         * <p>The custom conditions with default values filled in. Extraction is triggered when any condition is met. This field is not returned when the system default strategy is used.</p>
         */
        @NameInMap("trigger")
        public ListMemoryRulesResponseBodyItemsTrigger trigger;

        /**
         * <p>The time when the rule was last updated. The time is displayed in the RFC 3339 format with a time zone.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-23T10:00:00Z</p>
         */
        @NameInMap("updatedAt")
        public String updatedAt;

        public static ListMemoryRulesResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListMemoryRulesResponseBodyItems self = new ListMemoryRulesResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListMemoryRulesResponseBodyItems setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListMemoryRulesResponseBodyItems setDescription(String description) {
            this.description = description;
            return this;
        }
        public String getDescription() {
            return this.description;
        }

        public ListMemoryRulesResponseBodyItems setEnabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }
        public Boolean getEnabled() {
            return this.enabled;
        }

        public ListMemoryRulesResponseBodyItems setMemoryStoreId(String memoryStoreId) {
            this.memoryStoreId = memoryStoreId;
            return this;
        }
        public String getMemoryStoreId() {
            return this.memoryStoreId;
        }

        public ListMemoryRulesResponseBodyItems setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public ListMemoryRulesResponseBodyItems setRuleId(String ruleId) {
            this.ruleId = ruleId;
            return this;
        }
        public String getRuleId() {
            return this.ruleId;
        }

        public ListMemoryRulesResponseBodyItems setStrategy(ListMemoryRulesResponseBodyItemsStrategy strategy) {
            this.strategy = strategy;
            return this;
        }
        public ListMemoryRulesResponseBodyItemsStrategy getStrategy() {
            return this.strategy;
        }

        public ListMemoryRulesResponseBodyItems setTrigger(ListMemoryRulesResponseBodyItemsTrigger trigger) {
            this.trigger = trigger;
            return this;
        }
        public ListMemoryRulesResponseBodyItemsTrigger getTrigger() {
            return this.trigger;
        }

        public ListMemoryRulesResponseBodyItems setUpdatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }
        public String getUpdatedAt() {
            return this.updatedAt;
        }

    }

}

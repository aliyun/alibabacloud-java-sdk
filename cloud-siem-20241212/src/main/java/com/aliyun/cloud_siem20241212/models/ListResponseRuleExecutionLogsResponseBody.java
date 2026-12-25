// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class ListResponseRuleExecutionLogsResponseBody extends TeaModel {
    /**
     * <p>A compatibility field. The number of entries per page is subject to PageSize.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>A compatibility field. Use PageNumber to turn pages.</p>
     * 
     * <strong>example:</strong>
     * <p>AAAAAUqc****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The current page number, starting from 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The maximum number of entries returned per page.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000002</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The execution logs on the current page.</p>
     */
    @NameInMap("ResponseRuleExecutionLogs")
    public java.util.List<ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogs> responseRuleExecutionLogs;

    /**
     * <p>The statistics of all entries that meet the query conditions, including all pages.</p>
     */
    @NameInMap("Summary")
    public ListResponseRuleExecutionLogsResponseBodySummary summary;

    /**
     * <p>The total number of entries that meet the query conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>5</p>
     */
    @NameInMap("TotalCount")
    public Long totalCount;

    public static ListResponseRuleExecutionLogsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListResponseRuleExecutionLogsResponseBody self = new ListResponseRuleExecutionLogsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListResponseRuleExecutionLogsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListResponseRuleExecutionLogsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListResponseRuleExecutionLogsResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListResponseRuleExecutionLogsResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListResponseRuleExecutionLogsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListResponseRuleExecutionLogsResponseBody setResponseRuleExecutionLogs(java.util.List<ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogs> responseRuleExecutionLogs) {
        this.responseRuleExecutionLogs = responseRuleExecutionLogs;
        return this;
    }
    public java.util.List<ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogs> getResponseRuleExecutionLogs() {
        return this.responseRuleExecutionLogs;
    }

    public ListResponseRuleExecutionLogsResponseBody setSummary(ListResponseRuleExecutionLogsResponseBodySummary summary) {
        this.summary = summary;
        return this;
    }
    public ListResponseRuleExecutionLogsResponseBodySummary getSummary() {
        return this.summary;
    }

    public ListResponseRuleExecutionLogsResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogsConditionResults extends TeaModel {
        /**
         * <p>The actual value recorded during evaluation. For the value stage, see ValueStage.</p>
         * 
         * <strong>example:</strong>
         * <p>other</p>
         */
        @NameInMap("Actual")
        public Object actual;

        /**
         * <p>The expected value set by the rule.</p>
         * 
         * <strong>example:</strong>
         * <p>malware</p>
         */
        @NameInMap("Expected")
        public Object expected;

        /**
         * <p>The index of the input record, starting from 0.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("InputIndex")
        public Integer inputIndex;

        /**
         * <p>The ID of the condition item.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("ItemId")
        public Integer itemId;

        /**
         * <p>The name of the field referenced by the condition.</p>
         * 
         * <strong>example:</strong>
         * <p>alert_type</p>
         */
        @NameInMap("Key")
        public String key;

        /**
         * <p>The comparison operator. &quot;equals&quot; indicates equality.</p>
         * 
         * <strong>example:</strong>
         * <p>equals</p>
         */
        @NameInMap("Operator")
        public String operator;

        /**
         * <p>Specifies whether the condition details are desensitized. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Sensitive content is masked.</li>
         * <li><strong>false</strong>: Sensitive content is not masked.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Redacted")
        public Boolean redacted;

        /**
         * <p>The condition evaluation result. Valid values:</p>
         * <ul>
         * <li><strong>TRUE</strong>: The condition is met.</li>
         * <li><strong>FALSE</strong>: The condition is not met.</li>
         * <li><strong>NOT_EVALUATED</strong>: Not evaluated.</li>
         * <li><strong>UNKNOWN</strong>: Unknown.</li>
         * <li><strong>ERROR</strong>: Evaluation error.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>FALSE</p>
         */
        @NameInMap("Result")
        public String result;

        /**
         * <p>Specifies whether the condition details are truncated. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Truncated.</li>
         * <li><strong>false</strong>: Not truncated.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("Truncated")
        public Boolean truncated;

        /**
         * <p>The value stage. Valid values:</p>
         * <ul>
         * <li><strong>NORMALIZED_INPUT</strong>: The normalized input value.</li>
         * <li><strong>ENGINE_OPERAND</strong>: The actual value compared by the engine.</li>
         * <li><strong>NOT_EVALUATED</strong>: The condition was not evaluated.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ENGINE_OPERAND</p>
         */
        @NameInMap("ValueStage")
        public String valueStage;

        public static ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogsConditionResults build(java.util.Map<String, ?> map) throws Exception {
            ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogsConditionResults self = new ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogsConditionResults();
            return TeaModel.build(map, self);
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogsConditionResults setActual(Object actual) {
            this.actual = actual;
            return this;
        }
        public Object getActual() {
            return this.actual;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogsConditionResults setExpected(Object expected) {
            this.expected = expected;
            return this;
        }
        public Object getExpected() {
            return this.expected;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogsConditionResults setInputIndex(Integer inputIndex) {
            this.inputIndex = inputIndex;
            return this;
        }
        public Integer getInputIndex() {
            return this.inputIndex;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogsConditionResults setItemId(Integer itemId) {
            this.itemId = itemId;
            return this;
        }
        public Integer getItemId() {
            return this.itemId;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogsConditionResults setKey(String key) {
            this.key = key;
            return this;
        }
        public String getKey() {
            return this.key;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogsConditionResults setOperator(String operator) {
            this.operator = operator;
            return this;
        }
        public String getOperator() {
            return this.operator;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogsConditionResults setRedacted(Boolean redacted) {
            this.redacted = redacted;
            return this;
        }
        public Boolean getRedacted() {
            return this.redacted;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogsConditionResults setResult(String result) {
            this.result = result;
            return this;
        }
        public String getResult() {
            return this.result;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogsConditionResults setTruncated(Boolean truncated) {
            this.truncated = truncated;
            return this;
        }
        public Boolean getTruncated() {
            return this.truncated;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogsConditionResults setValueStage(String valueStage) {
            this.valueStage = valueStage;
            return this;
        }
        public String getValueStage() {
            return this.valueStage;
        }

    }

    public static class ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogs extends TeaModel {
        /**
         * <p>The completeness of condition details. Valid values:</p>
         * <ul>
         * <li><strong>COMPLETE</strong>: Complete.</li>
         * <li><strong>PARTIAL</strong>: Only some conditions are recorded.</li>
         * <li><strong>UNAVAILABLE</strong>: No details are available.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>COMPLETE</p>
         */
        @NameInMap("ConditionCoverage")
        public String conditionCoverage;

        /**
         * <p>The evaluation results of each condition.</p>
         */
        @NameInMap("ConditionResults")
        public java.util.List<ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogsConditionResults> conditionResults;

        /**
         * <p>The time when the log was generated. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1767311940000</p>
         */
        @NameInMap("CreateTime")
        public Long createTime;

        /**
         * <p>The unique identifier of a single evaluation.</p>
         * 
         * <strong>example:</strong>
         * <p>8b706bde-f9fb-4cf0-b4af-a1eb2c980ac7</p>
         */
        @NameInMap("EvaluationId")
        public String evaluationId;

        /**
         * <p>The execution mode during evaluation. Valid values:</p>
         * <ul>
         * <li><strong>EXECUTE</strong>: Formal execution.</li>
         * <li><strong>WATCH</strong>: Records only the evaluation results without executing actions.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>EXECUTE</p>
         */
        @NameInMap("ExecutionMode")
        public String executionMode;

        /**
         * <p>The summary of action configurations planned to be executed when matched. A maximum of 10 items are included. This list is empty when not matched.</p>
         */
        @NameInMap("IntendedActionDetails")
        public java.util.List<?> intendedActionDetails;

        /**
         * <p>The list of action types planned to be executed when matched. This list is empty when not matched.</p>
         */
        @NameInMap("IntendedActions")
        public java.util.List<String> intendedActions;

        /**
         * <p>The match result. Valid values:</p>
         * <ul>
         * <li><strong>MATCHED</strong>: Matched.</li>
         * <li><strong>NOT_MATCHED</strong>: Not matched.</li>
         * <li><strong>UNKNOWN</strong>: Unknown.</li>
         * <li><strong>ERROR</strong>: Evaluation error.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>NOT_MATCHED</p>
         */
        @NameInMap("MatchResult")
        public String matchResult;

        /**
         * <p>The evaluation reason code. Valid values:</p>
         * <ul>
         * <li><strong>CONDITION_TRUE</strong>: The condition is met.</li>
         * <li><strong>CONDITION_FALSE</strong>: The condition is not met.</li>
         * <li><strong>DEDUP_SUPPRESSED</strong>: Blocked due to deduplication and counted as not matched.</li>
         * <li><strong>EVALUATION_FAILED</strong>: The evaluation failed.</li>
         * <li><strong>MISSING_TRIGGER_CONTEXT</strong>: The trigger context is missing.</li>
         * <li><strong>UNKNOWN</strong>: The reason is unknown.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CONDITION_FALSE</p>
         */
        @NameInMap("ReasonCode")
        public String reasonCode;

        /**
         * <p>The ID of the automatic response rule.</p>
         * 
         * <strong>example:</strong>
         * <p>100001</p>
         */
        @NameInMap("ResponseRuleId")
        public Long responseRuleId;

        /**
         * <p>The alert ID or event ID.</p>
         * 
         * <strong>example:</strong>
         * <p>siem_0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("SourceId")
        public String sourceId;

        /**
         * <p>The trigger type. Valid values:</p>
         * <ul>
         * <li><strong>alert</strong>: An alert occurred.</li>
         * <li><strong>event</strong>: An event occurred.</li>
         * <li><strong>event_update</strong>: An event was updated.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>alert</p>
         */
        @NameInMap("TriggerType")
        public String triggerType;

        public static ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogs build(java.util.Map<String, ?> map) throws Exception {
            ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogs self = new ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogs();
            return TeaModel.build(map, self);
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogs setConditionCoverage(String conditionCoverage) {
            this.conditionCoverage = conditionCoverage;
            return this;
        }
        public String getConditionCoverage() {
            return this.conditionCoverage;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogs setConditionResults(java.util.List<ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogsConditionResults> conditionResults) {
            this.conditionResults = conditionResults;
            return this;
        }
        public java.util.List<ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogsConditionResults> getConditionResults() {
            return this.conditionResults;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogs setCreateTime(Long createTime) {
            this.createTime = createTime;
            return this;
        }
        public Long getCreateTime() {
            return this.createTime;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogs setEvaluationId(String evaluationId) {
            this.evaluationId = evaluationId;
            return this;
        }
        public String getEvaluationId() {
            return this.evaluationId;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogs setExecutionMode(String executionMode) {
            this.executionMode = executionMode;
            return this;
        }
        public String getExecutionMode() {
            return this.executionMode;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogs setIntendedActionDetails(java.util.List<?> intendedActionDetails) {
            this.intendedActionDetails = intendedActionDetails;
            return this;
        }
        public java.util.List<?> getIntendedActionDetails() {
            return this.intendedActionDetails;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogs setIntendedActions(java.util.List<String> intendedActions) {
            this.intendedActions = intendedActions;
            return this;
        }
        public java.util.List<String> getIntendedActions() {
            return this.intendedActions;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogs setMatchResult(String matchResult) {
            this.matchResult = matchResult;
            return this;
        }
        public String getMatchResult() {
            return this.matchResult;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogs setReasonCode(String reasonCode) {
            this.reasonCode = reasonCode;
            return this;
        }
        public String getReasonCode() {
            return this.reasonCode;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogs setResponseRuleId(Long responseRuleId) {
            this.responseRuleId = responseRuleId;
            return this;
        }
        public Long getResponseRuleId() {
            return this.responseRuleId;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogs setSourceId(String sourceId) {
            this.sourceId = sourceId;
            return this;
        }
        public String getSourceId() {
            return this.sourceId;
        }

        public ListResponseRuleExecutionLogsResponseBodyResponseRuleExecutionLogs setTriggerType(String triggerType) {
            this.triggerType = triggerType;
            return this;
        }
        public String getTriggerType() {
            return this.triggerType;
        }

    }

    public static class ListResponseRuleExecutionLogsResponseBodySummary extends TeaModel {
        /**
         * <p>The number of evaluations in the formal execution mode, including mismatched records.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("ExecuteCount")
        public Long executeCount;

        /**
         * <p>The number of matches.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("Matched")
        public Long matched;

        /**
         * <p>The number of mismatches, excluding records with evaluation errors or unknown results.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("NotMatched")
        public Long notMatched;

        /**
         * <p>The total number of evaluations.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        @NameInMap("Total")
        public Long total;

        /**
         * <p>The number of evaluations in the monitor pattern.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("WatchCount")
        public Long watchCount;

        public static ListResponseRuleExecutionLogsResponseBodySummary build(java.util.Map<String, ?> map) throws Exception {
            ListResponseRuleExecutionLogsResponseBodySummary self = new ListResponseRuleExecutionLogsResponseBodySummary();
            return TeaModel.build(map, self);
        }

        public ListResponseRuleExecutionLogsResponseBodySummary setExecuteCount(Long executeCount) {
            this.executeCount = executeCount;
            return this;
        }
        public Long getExecuteCount() {
            return this.executeCount;
        }

        public ListResponseRuleExecutionLogsResponseBodySummary setMatched(Long matched) {
            this.matched = matched;
            return this;
        }
        public Long getMatched() {
            return this.matched;
        }

        public ListResponseRuleExecutionLogsResponseBodySummary setNotMatched(Long notMatched) {
            this.notMatched = notMatched;
            return this;
        }
        public Long getNotMatched() {
            return this.notMatched;
        }

        public ListResponseRuleExecutionLogsResponseBodySummary setTotal(Long total) {
            this.total = total;
            return this;
        }
        public Long getTotal() {
            return this.total;
        }

        public ListResponseRuleExecutionLogsResponseBodySummary setWatchCount(Long watchCount) {
            this.watchCount = watchCount;
            return this;
        }
        public Long getWatchCount() {
            return this.watchCount;
        }

    }

}

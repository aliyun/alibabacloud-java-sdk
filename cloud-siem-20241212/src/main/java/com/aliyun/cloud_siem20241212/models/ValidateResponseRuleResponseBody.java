// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloud_siem20241212.models;

import com.aliyun.tea.*;

public class ValidateResponseRuleResponseBody extends TeaModel {
    /**
     * <p>The simulation statistics and individual results.</p>
     */
    @NameInMap("Data")
    public ValidateResponseRuleResponseBodyData data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ValidateResponseRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ValidateResponseRuleResponseBody self = new ValidateResponseRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public ValidateResponseRuleResponseBody setData(ValidateResponseRuleResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ValidateResponseRuleResponseBodyData getData() {
        return this.data;
    }

    public ValidateResponseRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ValidateResponseRuleResponseBodyDataResultsConditionResults extends TeaModel {
        /**
         * <p>The path of the condition in the expression. The array index starts from 0.</p>
         * 
         * <strong>example:</strong>
         * <p>$.conditions[0]</p>
         */
        @NameInMap("Path")
        public String path;

        /**
         * <p>The reason code for the condition evaluation.</p>
         * <ul>
         * <li><strong>BACKEND_CONDITION_EVALUATED</strong>: The evaluation is completed.</li>
         * <li><strong>ENGINE_SHORT_CIRCUIT_OR_INPUT_UNAVAILABLE</strong>: Logic short-circuit or input unavailable.</li>
         * <li><strong>CONDITION_EVALUATION_UNAVAILABLE</strong>: The condition cannot be evaluated.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>BACKEND_CONDITION_EVALUATED</p>
         */
        @NameInMap("ReasonCode")
        public String reasonCode;

        /**
         * <p>The condition evaluation result.</p>
         * <ul>
         * <li><strong>TRUE</strong>: The condition is met.</li>
         * <li><strong>FALSE</strong>: The condition is not met.</li>
         * <li><strong>NOT_EVALUATED</strong>: Not evaluated.</li>
         * <li><strong>UNKNOWN</strong>: Unknown.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>TRUE</p>
         */
        @NameInMap("Result")
        public String result;

        public static ValidateResponseRuleResponseBodyDataResultsConditionResults build(java.util.Map<String, ?> map) throws Exception {
            ValidateResponseRuleResponseBodyDataResultsConditionResults self = new ValidateResponseRuleResponseBodyDataResultsConditionResults();
            return TeaModel.build(map, self);
        }

        public ValidateResponseRuleResponseBodyDataResultsConditionResults setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public ValidateResponseRuleResponseBodyDataResultsConditionResults setReasonCode(String reasonCode) {
            this.reasonCode = reasonCode;
            return this;
        }
        public String getReasonCode() {
            return this.reasonCode;
        }

        public ValidateResponseRuleResponseBodyDataResultsConditionResults setResult(String result) {
            this.result = result;
            return this;
        }
        public String getResult() {
            return this.result;
        }

    }

    public static class ValidateResponseRuleResponseBodyDataResults extends TeaModel {
        /**
         * <p>The evaluation results of each condition.</p>
         */
        @NameInMap("ConditionResults")
        public java.util.List<ValidateResponseRuleResponseBodyDataResultsConditionResults> conditionResults;

        /**
         * <p>The evaluation result of the action execution condition.</p>
         * <ul>
         * <li><strong>DRAFT_NOT_SAVED</strong>: The rule is not saved.</li>
         * <li><strong>RULE_DISABLED</strong>: The rule is disabled.</li>
         * <li><strong>WATCH_ONLY</strong>: The rule is in the monitor pattern.</li>
         * <li><strong>EXECUTION_NOT_VERIFIED</strong>: Matched, but the action execution is not authenticated.</li>
         * <li><strong>CONDITION_NOT_MATCHED</strong>: The condition is not matched.</li>
         * <li><strong>CONDITION_UNKNOWN</strong>: It cannot be determined whether the condition is met.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>DRAFT_NOT_SAVED</p>
         */
        @NameInMap("Eligibility")
        public String eligibility;

        /**
         * <p>The list of action types configured in the rule. This parameter may also be returned when the rule is not matched.</p>
         */
        @NameInMap("IntendedActions")
        public java.util.List<String> intendedActions;

        /**
         * <p>The reason code for the simulation.</p>
         * <ul>
         * <li><strong>BACKEND_CONDITION_EVALUATED</strong>: The condition evaluation is completed.</li>
         * <li><strong>ACTION_COMPATIBILITY_NOT_EVALUATED</strong>: The action type is missing.</li>
         * <li><strong>REGEXP_RUNTIME_NOT_BOUNDED</strong>: The regular expression is not executed during simulation.</li>
         * <li><strong>UPDATE_TRIGGER_CONTEXT_UNAVAILABLE</strong>: The event update context is missing.</li>
         * <li><strong>MISSING_NORMALIZED_INPUT</strong>: The sample is missing required fields.</li>
         * <li><strong>ENGINE_RESULT_UNKNOWN</strong>: The engine cannot determine the result.</li>
         * <li><strong>EVALUATION_FAILED</strong>: The evaluation failed.</li>
         * <li><strong>SOURCE_UNAVAILABLE</strong>: The source is unavailable.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>BACKEND_CONDITION_EVALUATED</p>
         */
        @NameInMap("ReasonCode")
        public String reasonCode;

        /**
         * <p>The simulation result.</p>
         * <ul>
         * <li><strong>MATCHED</strong>: Matched.</li>
         * <li><strong>NOT_MATCHED</strong>: Not matched.</li>
         * <li><strong>UNKNOWN</strong>: Unknown.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>MATCHED</p>
         */
        @NameInMap("Result")
        public String result;

        /**
         * <p>The sample index, starting from 0. The value is -1 when the source has no available samples.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("SampleIndex")
        public Long sampleIndex;

        /**
         * <p>The source index in Sources, starting from 0. This parameter is returned only when you simulate by source ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("SourceIndex")
        public Long sourceIndex;

        public static ValidateResponseRuleResponseBodyDataResults build(java.util.Map<String, ?> map) throws Exception {
            ValidateResponseRuleResponseBodyDataResults self = new ValidateResponseRuleResponseBodyDataResults();
            return TeaModel.build(map, self);
        }

        public ValidateResponseRuleResponseBodyDataResults setConditionResults(java.util.List<ValidateResponseRuleResponseBodyDataResultsConditionResults> conditionResults) {
            this.conditionResults = conditionResults;
            return this;
        }
        public java.util.List<ValidateResponseRuleResponseBodyDataResultsConditionResults> getConditionResults() {
            return this.conditionResults;
        }

        public ValidateResponseRuleResponseBodyDataResults setEligibility(String eligibility) {
            this.eligibility = eligibility;
            return this;
        }
        public String getEligibility() {
            return this.eligibility;
        }

        public ValidateResponseRuleResponseBodyDataResults setIntendedActions(java.util.List<String> intendedActions) {
            this.intendedActions = intendedActions;
            return this;
        }
        public java.util.List<String> getIntendedActions() {
            return this.intendedActions;
        }

        public ValidateResponseRuleResponseBodyDataResults setReasonCode(String reasonCode) {
            this.reasonCode = reasonCode;
            return this;
        }
        public String getReasonCode() {
            return this.reasonCode;
        }

        public ValidateResponseRuleResponseBodyDataResults setResult(String result) {
            this.result = result;
            return this;
        }
        public String getResult() {
            return this.result;
        }

        public ValidateResponseRuleResponseBodyDataResults setSampleIndex(Long sampleIndex) {
            this.sampleIndex = sampleIndex;
            return this;
        }
        public Long getSampleIndex() {
            return this.sampleIndex;
        }

        public ValidateResponseRuleResponseBodyDataResults setSourceIndex(Long sourceIndex) {
            this.sourceIndex = sourceIndex;
            return this;
        }
        public Long getSourceIndex() {
            return this.sourceIndex;
        }

    }

    public static class ValidateResponseRuleResponseBodyDataSources extends TeaModel {
        /**
         * <p>The reason code for sample retrieval.</p>
         * <ul>
         * <li><strong>PRODUCTION_INPUT_PREPARATION</strong>: Prepares samples in the same way as during rule execution.</li>
         * <li><strong>BOUNDED_SAMPLE_LIMIT</strong>: The maximum number of samples is reached.</li>
         * <li><strong>SOURCE_UNAVAILABLE</strong>: The source is unavailable.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PRODUCTION_INPUT_PREPARATION</p>
         */
        @NameInMap("ReasonCode")
        public String reasonCode;

        /**
         * <p>The number of samples provided by the source.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("RecordCount")
        public Long recordCount;

        /**
         * <p>The alert ID or event ID.</p>
         * 
         * <strong>example:</strong>
         * <p>siem_0123456789abcdef0123456789abcdef</p>
         */
        @NameInMap("SourceId")
        public String sourceId;

        /**
         * <p>The availability status of the sample.</p>
         * <ul>
         * <li><strong>AVAILABLE</strong>: Available.</li>
         * <li><strong>PARTIAL</strong>: Partially available.</li>
         * <li><strong>UNAVAILABLE</strong>: Unavailable.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AVAILABLE</p>
         */
        @NameInMap("Status")
        public String status;

        public static ValidateResponseRuleResponseBodyDataSources build(java.util.Map<String, ?> map) throws Exception {
            ValidateResponseRuleResponseBodyDataSources self = new ValidateResponseRuleResponseBodyDataSources();
            return TeaModel.build(map, self);
        }

        public ValidateResponseRuleResponseBodyDataSources setReasonCode(String reasonCode) {
            this.reasonCode = reasonCode;
            return this;
        }
        public String getReasonCode() {
            return this.reasonCode;
        }

        public ValidateResponseRuleResponseBodyDataSources setRecordCount(Long recordCount) {
            this.recordCount = recordCount;
            return this;
        }
        public Long getRecordCount() {
            return this.recordCount;
        }

        public ValidateResponseRuleResponseBodyDataSources setSourceId(String sourceId) {
            this.sourceId = sourceId;
            return this;
        }
        public String getSourceId() {
            return this.sourceId;
        }

        public ValidateResponseRuleResponseBodyDataSources setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class ValidateResponseRuleResponseBodyData extends TeaModel {
        /**
         * <p>The hash of the rule configuration before temporary adjustments. This parameter can be empty when you simulate a new rule.</p>
         * 
         * <strong>example:</strong>
         * <p>67cccd8f5393d70e534061284e053768da9fd87b8d4cd8797a518695e449096f</p>
         */
        @NameInMap("BaseContentHash")
        public String baseContentHash;

        /**
         * <p>The time when the source snapshot is read. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1767225600000</p>
         */
        @NameInMap("CapturedAt")
        public Long capturedAt;

        /**
         * <p>The hash of the rule configuration used in this simulation.</p>
         * 
         * <strong>example:</strong>
         * <p>79d1105872aee994c65b5a14498ce0d3888f8d5bd038ceac253788aa7413ec65</p>
         */
        @NameInMap("ContentHash")
        public String contentHash;

        /**
         * <p>The simulation coverage.</p>
         * <ul>
         * <li><strong>COMPLETE_SELECTED_INPUT</strong>: All selected inputs are covered.</li>
         * <li><strong>PARTIAL</strong>: Only some inputs are covered.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>COMPLETE_SELECTED_INPUT</p>
         */
        @NameInMap("Coverage")
        public String coverage;

        /**
         * <p>The simulation engine. backend indicates the server-side rule engine.</p>
         * 
         * <strong>example:</strong>
         * <p>backend</p>
         */
        @NameInMap("Engine")
        public String engine;

        /**
         * <p>Specifies whether any samples are excluded from the simulation due to quantity limits.</p>
         * <ul>
         * <li><strong>true</strong>: Yes.</li>
         * <li><strong>false</strong>: No.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        @NameInMap("HasMore")
        public Boolean hasMore;

        /**
         * <p>The sample field parsing mode.</p>
         * <ul>
         * <li><strong>PRESERVE_EXPLICIT_KEYS</strong>: Retains the original field names.</li>
         * <li><strong>LEGACY_JSONPATH</strong>: Parses fields by using JSONPath.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PRESERVE_EXPLICIT_KEYS</p>
         */
        @NameInMap("InputNormalizationMode")
        public String inputNormalizationMode;

        /**
         * <p>The result type. The value is fixed as SIMULATION, which indicates simulation.</p>
         * 
         * <strong>example:</strong>
         * <p>SIMULATION</p>
         */
        @NameInMap("Kind")
        public String kind;

        /**
         * <p>The number of matched samples.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("MatchedCount")
        public Long matchedCount;

        /**
         * <p>The number of unmatched samples.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("NotMatchedCount")
        public Long notMatchedCount;

        /**
         * <p>The individual simulation results. An UNKNOWN record is also returned for sources without available samples.</p>
         */
        @NameInMap("Results")
        public java.util.List<ValidateResponseRuleResponseBodyDataResults> results;

        /**
         * <p>The ID of the saved rule. This parameter can be empty when you simulate a new rule.</p>
         * 
         * <strong>example:</strong>
         * <p>100001</p>
         */
        @NameInMap("RuleId")
        public String ruleId;

        /**
         * <p>The number of samples involved in the simulation.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("SampleCount")
        public Long sampleCount;

        /**
         * <p>The list of normalized samples. This parameter is returned only when ReturnSamples is set to true.</p>
         */
        @NameInMap("Samples")
        public java.util.List<?> samples;

        /**
         * <p>The sample source.</p>
         * <ul>
         * <li><strong>CALLER_NORMALIZED_INPUT</strong>: Normalized samples passed by the caller.</li>
         * <li><strong>CURRENT_STORED_SNAPSHOT</strong>: Current snapshot read by source ID.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CALLER_NORMALIZED_INPUT</p>
         */
        @NameInMap("SourceState")
        public String sourceState;

        /**
         * <p>The list of results for retrieving samples by source ID.</p>
         */
        @NameInMap("Sources")
        public java.util.List<ValidateResponseRuleResponseBodyDataSources> sources;

        /**
         * <p>The number of results that cannot be determined, including sources that failed to provide samples.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        @NameInMap("UnknownCount")
        public Long unknownCount;

        public static ValidateResponseRuleResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ValidateResponseRuleResponseBodyData self = new ValidateResponseRuleResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ValidateResponseRuleResponseBodyData setBaseContentHash(String baseContentHash) {
            this.baseContentHash = baseContentHash;
            return this;
        }
        public String getBaseContentHash() {
            return this.baseContentHash;
        }

        public ValidateResponseRuleResponseBodyData setCapturedAt(Long capturedAt) {
            this.capturedAt = capturedAt;
            return this;
        }
        public Long getCapturedAt() {
            return this.capturedAt;
        }

        public ValidateResponseRuleResponseBodyData setContentHash(String contentHash) {
            this.contentHash = contentHash;
            return this;
        }
        public String getContentHash() {
            return this.contentHash;
        }

        public ValidateResponseRuleResponseBodyData setCoverage(String coverage) {
            this.coverage = coverage;
            return this;
        }
        public String getCoverage() {
            return this.coverage;
        }

        public ValidateResponseRuleResponseBodyData setEngine(String engine) {
            this.engine = engine;
            return this;
        }
        public String getEngine() {
            return this.engine;
        }

        public ValidateResponseRuleResponseBodyData setHasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }
        public Boolean getHasMore() {
            return this.hasMore;
        }

        public ValidateResponseRuleResponseBodyData setInputNormalizationMode(String inputNormalizationMode) {
            this.inputNormalizationMode = inputNormalizationMode;
            return this;
        }
        public String getInputNormalizationMode() {
            return this.inputNormalizationMode;
        }

        public ValidateResponseRuleResponseBodyData setKind(String kind) {
            this.kind = kind;
            return this;
        }
        public String getKind() {
            return this.kind;
        }

        public ValidateResponseRuleResponseBodyData setMatchedCount(Long matchedCount) {
            this.matchedCount = matchedCount;
            return this;
        }
        public Long getMatchedCount() {
            return this.matchedCount;
        }

        public ValidateResponseRuleResponseBodyData setNotMatchedCount(Long notMatchedCount) {
            this.notMatchedCount = notMatchedCount;
            return this;
        }
        public Long getNotMatchedCount() {
            return this.notMatchedCount;
        }

        public ValidateResponseRuleResponseBodyData setResults(java.util.List<ValidateResponseRuleResponseBodyDataResults> results) {
            this.results = results;
            return this;
        }
        public java.util.List<ValidateResponseRuleResponseBodyDataResults> getResults() {
            return this.results;
        }

        public ValidateResponseRuleResponseBodyData setRuleId(String ruleId) {
            this.ruleId = ruleId;
            return this;
        }
        public String getRuleId() {
            return this.ruleId;
        }

        public ValidateResponseRuleResponseBodyData setSampleCount(Long sampleCount) {
            this.sampleCount = sampleCount;
            return this;
        }
        public Long getSampleCount() {
            return this.sampleCount;
        }

        public ValidateResponseRuleResponseBodyData setSamples(java.util.List<?> samples) {
            this.samples = samples;
            return this;
        }
        public java.util.List<?> getSamples() {
            return this.samples;
        }

        public ValidateResponseRuleResponseBodyData setSourceState(String sourceState) {
            this.sourceState = sourceState;
            return this;
        }
        public String getSourceState() {
            return this.sourceState;
        }

        public ValidateResponseRuleResponseBodyData setSources(java.util.List<ValidateResponseRuleResponseBodyDataSources> sources) {
            this.sources = sources;
            return this;
        }
        public java.util.List<ValidateResponseRuleResponseBodyDataSources> getSources() {
            return this.sources;
        }

        public ValidateResponseRuleResponseBodyData setUnknownCount(Long unknownCount) {
            this.unknownCount = unknownCount;
            return this;
        }
        public Long getUnknownCount() {
            return this.unknownCount;
        }

    }

}

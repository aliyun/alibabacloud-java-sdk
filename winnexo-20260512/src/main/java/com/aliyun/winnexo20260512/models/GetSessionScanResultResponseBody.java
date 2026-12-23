// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class GetSessionScanResultResponseBody extends TeaModel {
    /**
     * <p>The query time for the suggestion handling status, in UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-12-14T01:10:00Z</p>
     */
    @NameInMap("asOf")
    public String asOf;

    /**
     * <p>The message ID of the assistant&quot;s response in the current turn.</p>
     * 
     * <strong>example:</strong>
     * <p>msg-22</p>
     */
    @NameInMap("assistantMessageId")
    public String assistantMessageId;

    /**
     * <p>The identifier for the reason why the operation cannot be executed currently. This field is empty if the operation can be executed.</p>
     * 
     * <strong>example:</strong>
     * <p>ANALYSIS_RESULT_NOT_READY</p>
     */
    @NameInMap("blockedReason")
    public String blockedReason;

    /**
     * <p>Indicates whether the current execution allows a new follow-up question. This value is always false for semantic optimization.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("canContinue")
    public Boolean canContinue;

    /**
     * <p>The business status code. A value of 200 indicates success. A backend error code (ERR.* or InvalidParameter.*) indicates failure.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The text content. This field is not empty and contains a maximum of 20,000 characters.</p>
     * 
     * <strong>example:</strong>
     * <p>Summarize the reasons by position</p>
     */
    @NameInMap("content")
    public String content;

    /**
     * <p>The candidates and source turn returned when the user is required to select a skill.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;sourceTurnId&quot;:&quot;gen-01&quot;,&quot;candidates&quot;:[{&quot;skillCode&quot;:&quot;sales-report&quot;,&quot;displayName&quot;:&quot;Sales report&quot;}]}</p>
     */
    @NameInMap("creditConfirmation")
    public GetSessionScanResultResponseBodyCreditConfirmation creditConfirmation;

    /**
     * <p>The public failure reason. This field is empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>Analysis materials are unavailable</p>
     */
    @NameInMap("failureReason")
    public String failureReason;

    /**
     * <p>The turn ID for custom analysis, used to locate the response within the same execution.</p>
     * 
     * <strong>example:</strong>
     * <p>gen-01</p>
     */
    @NameInMap("generationId")
    public String generationId;

    /**
     * <p>The generation status. Valid values:</p>
     * <ul>
     * <li>QUEUED: Queued.</li>
     * <li>RUNNING: Running.</li>
     * <li>SUCCESS: Successful.</li>
     * <li>FAILED: Failed.</li>
     * <li>CANCELLED: Canceled.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("generationStatus")
    public String generationStatus;

    /**
     * <p>The list of currently readable semantic suggestions.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;suggestionId&quot;:&quot;81&quot;,&quot;graphName&quot;:&quot;sales&quot;,&quot;resourceName&quot;:&quot;customer&quot;,&quot;suggestionSummary&quot;:&quot;Supplement the statistical definition for active customers&quot;,&quot;riskLevel&quot;:&quot;LOW&quot;,&quot;handlingStatus&quot;:&quot;PENDING&quot;}]</p>
     */
    @NameInMap("items")
    public java.util.List<GetSessionScanResultResponseBodyItems> items;

    /**
     * <p>The error description. This field is empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The page number. Pages start from 1. Default value: 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("pageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("pageSize")
    public Integer pageSize;

    /**
     * <p>Indicates whether partial readable results are retained despite an unsuccessful execution.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("partial")
    public Boolean partial;

    /**
     * <p>Indicates whether the queried content is ready. Stop polling if the status is failed or canceled.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("ready")
    public Boolean ready;

    /**
     * <p>The request tracking ID.</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The result category. Valid values: SUGGESTIONS (semantic suggestions), REPORT (initial report), and ANSWER (response for a specified turn).</p>
     * 
     * <strong>example:</strong>
     * <p>REPORT</p>
     */
    @NameInMap("resultKind")
    public String resultKind;

    /**
     * <p>The scan status. Valid values:</p>
     * <ul>
     * <li>QUEUED: queued</li>
     * <li>RUNNING: running</li>
     * <li>SUCCESS: successful</li>
     * <li>FAILED: failed</li>
     * <li>CANCELLED: cancelled</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("status")
    public String status;

    /**
     * <p>The execution ID of a scan, which is returned by the run operation or the execution record list.</p>
     * 
     * <strong>example:</strong>
     * <p>SCAN-20261214-0123456789ab</p>
     */
    @NameInMap("taskKey")
    public String taskKey;

    /**
     * <p>The total number of records visible based on the current permissions and filter conditions.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("total")
    public Integer total;

    public static GetSessionScanResultResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetSessionScanResultResponseBody self = new GetSessionScanResultResponseBody();
        return TeaModel.build(map, self);
    }

    public GetSessionScanResultResponseBody setAsOf(String asOf) {
        this.asOf = asOf;
        return this;
    }
    public String getAsOf() {
        return this.asOf;
    }

    public GetSessionScanResultResponseBody setAssistantMessageId(String assistantMessageId) {
        this.assistantMessageId = assistantMessageId;
        return this;
    }
    public String getAssistantMessageId() {
        return this.assistantMessageId;
    }

    public GetSessionScanResultResponseBody setBlockedReason(String blockedReason) {
        this.blockedReason = blockedReason;
        return this;
    }
    public String getBlockedReason() {
        return this.blockedReason;
    }

    public GetSessionScanResultResponseBody setCanContinue(Boolean canContinue) {
        this.canContinue = canContinue;
        return this;
    }
    public Boolean getCanContinue() {
        return this.canContinue;
    }

    public GetSessionScanResultResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetSessionScanResultResponseBody setContent(String content) {
        this.content = content;
        return this;
    }
    public String getContent() {
        return this.content;
    }

    public GetSessionScanResultResponseBody setCreditConfirmation(GetSessionScanResultResponseBodyCreditConfirmation creditConfirmation) {
        this.creditConfirmation = creditConfirmation;
        return this;
    }
    public GetSessionScanResultResponseBodyCreditConfirmation getCreditConfirmation() {
        return this.creditConfirmation;
    }

    public GetSessionScanResultResponseBody setFailureReason(String failureReason) {
        this.failureReason = failureReason;
        return this;
    }
    public String getFailureReason() {
        return this.failureReason;
    }

    public GetSessionScanResultResponseBody setGenerationId(String generationId) {
        this.generationId = generationId;
        return this;
    }
    public String getGenerationId() {
        return this.generationId;
    }

    public GetSessionScanResultResponseBody setGenerationStatus(String generationStatus) {
        this.generationStatus = generationStatus;
        return this;
    }
    public String getGenerationStatus() {
        return this.generationStatus;
    }

    public GetSessionScanResultResponseBody setItems(java.util.List<GetSessionScanResultResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<GetSessionScanResultResponseBodyItems> getItems() {
        return this.items;
    }

    public GetSessionScanResultResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetSessionScanResultResponseBody setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public GetSessionScanResultResponseBody setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public GetSessionScanResultResponseBody setPartial(Boolean partial) {
        this.partial = partial;
        return this;
    }
    public Boolean getPartial() {
        return this.partial;
    }

    public GetSessionScanResultResponseBody setReady(Boolean ready) {
        this.ready = ready;
        return this;
    }
    public Boolean getReady() {
        return this.ready;
    }

    public GetSessionScanResultResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetSessionScanResultResponseBody setResultKind(String resultKind) {
        this.resultKind = resultKind;
        return this;
    }
    public String getResultKind() {
        return this.resultKind;
    }

    public GetSessionScanResultResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public GetSessionScanResultResponseBody setTaskKey(String taskKey) {
        this.taskKey = taskKey;
        return this;
    }
    public String getTaskKey() {
        return this.taskKey;
    }

    public GetSessionScanResultResponseBody setTotal(Integer total) {
        this.total = total;
        return this;
    }
    public Integer getTotal() {
        return this.total;
    }

    public static class GetSessionScanResultResponseBodyCreditConfirmationCandidates extends TeaModel {
        /**
         * <p>The display name of the skill.</p>
         * 
         * <strong>example:</strong>
         * <p>Sales report</p>
         */
        @NameInMap("displayName")
        public String displayName;

        /**
         * <p>The unique code of the skill.</p>
         * 
         * <strong>example:</strong>
         * <p>sales-report</p>
         */
        @NameInMap("skillCode")
        public String skillCode;

        public static GetSessionScanResultResponseBodyCreditConfirmationCandidates build(java.util.Map<String, ?> map) throws Exception {
            GetSessionScanResultResponseBodyCreditConfirmationCandidates self = new GetSessionScanResultResponseBodyCreditConfirmationCandidates();
            return TeaModel.build(map, self);
        }

        public GetSessionScanResultResponseBodyCreditConfirmationCandidates setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public GetSessionScanResultResponseBodyCreditConfirmationCandidates setSkillCode(String skillCode) {
            this.skillCode = skillCode;
            return this;
        }
        public String getSkillCode() {
            return this.skillCode;
        }

    }

    public static class GetSessionScanResultResponseBodyCreditConfirmation extends TeaModel {
        /**
         * <p>The list of target skills available for selection.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;skillCode&quot;:&quot;sales-report&quot;,&quot;displayName&quot;:&quot;Sales report&quot;}]</p>
         */
        @NameInMap("candidates")
        public java.util.List<GetSessionScanResultResponseBodyCreditConfirmationCandidates> candidates;

        /**
         * <p>The turn ID that generated the candidates, used as the confirmationTurnId during confirmation.</p>
         * 
         * <strong>example:</strong>
         * <p>gen-01</p>
         */
        @NameInMap("sourceTurnId")
        public String sourceTurnId;

        public static GetSessionScanResultResponseBodyCreditConfirmation build(java.util.Map<String, ?> map) throws Exception {
            GetSessionScanResultResponseBodyCreditConfirmation self = new GetSessionScanResultResponseBodyCreditConfirmation();
            return TeaModel.build(map, self);
        }

        public GetSessionScanResultResponseBodyCreditConfirmation setCandidates(java.util.List<GetSessionScanResultResponseBodyCreditConfirmationCandidates> candidates) {
            this.candidates = candidates;
            return this;
        }
        public java.util.List<GetSessionScanResultResponseBodyCreditConfirmationCandidates> getCandidates() {
            return this.candidates;
        }

        public GetSessionScanResultResponseBodyCreditConfirmation setSourceTurnId(String sourceTurnId) {
            this.sourceTurnId = sourceTurnId;
            return this;
        }
        public String getSourceTurnId() {
            return this.sourceTurnId;
        }

    }

    public static class GetSessionScanResultResponseBodyItems extends TeaModel {
        /**
         * <p>The technical name of the graph associated with the analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        @NameInMap("graphName")
        public String graphName;

        /**
         * <p>The handling status of the suggestion at the time of the query.</p>
         * 
         * <strong>example:</strong>
         * <p>PENDING</p>
         */
        @NameInMap("handlingStatus")
        public String handlingStatus;

        /**
         * <p>The technical name of the resource targeted by the suggestion.</p>
         * 
         * <strong>example:</strong>
         * <p>customer</p>
         */
        @NameInMap("resourceName")
        public String resourceName;

        /**
         * <p>The risk level of the suggestion. Valid values: LOW, MEDIUM, and HIGH.</p>
         * 
         * <strong>example:</strong>
         * <p>LOW</p>
         */
        @NameInMap("riskLevel")
        public String riskLevel;

        /**
         * <p>The ID of the readable optimization suggestions associated with this execute.</p>
         * 
         * <strong>example:</strong>
         * <p>81</p>
         */
        @NameInMap("suggestionId")
        public String suggestionId;

        /**
         * <p>The content summary of the optimization suggestions.</p>
         * 
         * <strong>example:</strong>
         * <p>Supplement the statistical definition for active customers</p>
         */
        @NameInMap("suggestionSummary")
        public String suggestionSummary;

        public static GetSessionScanResultResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            GetSessionScanResultResponseBodyItems self = new GetSessionScanResultResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public GetSessionScanResultResponseBodyItems setGraphName(String graphName) {
            this.graphName = graphName;
            return this;
        }
        public String getGraphName() {
            return this.graphName;
        }

        public GetSessionScanResultResponseBodyItems setHandlingStatus(String handlingStatus) {
            this.handlingStatus = handlingStatus;
            return this;
        }
        public String getHandlingStatus() {
            return this.handlingStatus;
        }

        public GetSessionScanResultResponseBodyItems setResourceName(String resourceName) {
            this.resourceName = resourceName;
            return this;
        }
        public String getResourceName() {
            return this.resourceName;
        }

        public GetSessionScanResultResponseBodyItems setRiskLevel(String riskLevel) {
            this.riskLevel = riskLevel;
            return this;
        }
        public String getRiskLevel() {
            return this.riskLevel;
        }

        public GetSessionScanResultResponseBodyItems setSuggestionId(String suggestionId) {
            this.suggestionId = suggestionId;
            return this;
        }
        public String getSuggestionId() {
            return this.suggestionId;
        }

        public GetSessionScanResultResponseBodyItems setSuggestionSummary(String suggestionSummary) {
            this.suggestionSummary = suggestionSummary;
            return this;
        }
        public String getSuggestionSummary() {
            return this.suggestionSummary;
        }

    }

}

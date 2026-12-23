// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ListSessionScanMessagesResponseBody extends TeaModel {
    /**
     * <p>The identifier of the reason why the operation cannot be performed currently. This parameter is empty if the operation can be performed.</p>
     * 
     * <strong>example:</strong>
     * <p>ANALYSIS_RESULT_NOT_READY</p>
     */
    @NameInMap("blockedReason")
    public String blockedReason;

    /**
     * <p>Specifies whether the current execution allows a new round of follow-up questions. The value is always false for semantic optimization.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("canContinue")
    public Boolean canContinue;

    /**
     * <p>The business status code. A value of 200 indicates success. A backend error code such as ERR.* or InvalidParameter.* indicates failure.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>Specifies whether there are earlier messages.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("hasMore")
    public Boolean hasMore;

    /**
     * <p>The initial report message ID of the current execution.</p>
     * 
     * <strong>example:</strong>
     * <p>msg-01</p>
     */
    @NameInMap("initialAssistantMessageId")
    public String initialAssistantMessageId;

    /**
     * <p>The list of result messages on the current page.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;messageId&quot;:&quot;msg-22&quot;,&quot;role&quot;:&quot;assistant&quot;,&quot;content&quot;:&quot;Summarize reasons by position&quot;,&quot;status&quot;:&quot;COMPLETED&quot;,&quot;createdAt&quot;:&quot;2026-12-14T01:00:00Z&quot;}]</p>
     */
    @NameInMap("items")
    public java.util.List<ListSessionScanMessagesResponseBodyItems> items;

    /**
     * <p>The error description. This parameter is empty if the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The cursor used to retrieve earlier failed turns.</p>
     * 
     * <strong>example:</strong>
     * <p>gen-03</p>
     */
    @NameInMap("nextBeforeFailedGenerationId")
    public String nextBeforeFailedGenerationId;

    /**
     * <p>The cursor used to retrieve earlier messages.</p>
     * 
     * <strong>example:</strong>
     * <p>msg-21</p>
     */
    @NameInMap("nextBeforeMessageId")
    public String nextBeforeMessageId;

    /**
     * <p>The request tracking ID.</p>
     * 
     * <strong>example:</strong>
     * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The failed turns that are not accepted by the generation service.</p>
     * 
     * <strong>example:</strong>
     * <p>[{&quot;generationId&quot;:&quot;gen-01&quot;,&quot;assistantMessageId&quot;:&quot;msg-22&quot;,&quot;generationStatus&quot;:&quot;SUCCESS&quot;,&quot;submitStatus&quot;:&quot;ACCEPTED&quot;}]</p>
     */
    @NameInMap("unacceptedGenerations")
    public java.util.List<ListSessionScanMessagesResponseBodyUnacceptedGenerations> unacceptedGenerations;

    public static ListSessionScanMessagesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListSessionScanMessagesResponseBody self = new ListSessionScanMessagesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListSessionScanMessagesResponseBody setBlockedReason(String blockedReason) {
        this.blockedReason = blockedReason;
        return this;
    }
    public String getBlockedReason() {
        return this.blockedReason;
    }

    public ListSessionScanMessagesResponseBody setCanContinue(Boolean canContinue) {
        this.canContinue = canContinue;
        return this;
    }
    public Boolean getCanContinue() {
        return this.canContinue;
    }

    public ListSessionScanMessagesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListSessionScanMessagesResponseBody setHasMore(Boolean hasMore) {
        this.hasMore = hasMore;
        return this;
    }
    public Boolean getHasMore() {
        return this.hasMore;
    }

    public ListSessionScanMessagesResponseBody setInitialAssistantMessageId(String initialAssistantMessageId) {
        this.initialAssistantMessageId = initialAssistantMessageId;
        return this;
    }
    public String getInitialAssistantMessageId() {
        return this.initialAssistantMessageId;
    }

    public ListSessionScanMessagesResponseBody setItems(java.util.List<ListSessionScanMessagesResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListSessionScanMessagesResponseBodyItems> getItems() {
        return this.items;
    }

    public ListSessionScanMessagesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListSessionScanMessagesResponseBody setNextBeforeFailedGenerationId(String nextBeforeFailedGenerationId) {
        this.nextBeforeFailedGenerationId = nextBeforeFailedGenerationId;
        return this;
    }
    public String getNextBeforeFailedGenerationId() {
        return this.nextBeforeFailedGenerationId;
    }

    public ListSessionScanMessagesResponseBody setNextBeforeMessageId(String nextBeforeMessageId) {
        this.nextBeforeMessageId = nextBeforeMessageId;
        return this;
    }
    public String getNextBeforeMessageId() {
        return this.nextBeforeMessageId;
    }

    public ListSessionScanMessagesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListSessionScanMessagesResponseBody setUnacceptedGenerations(java.util.List<ListSessionScanMessagesResponseBodyUnacceptedGenerations> unacceptedGenerations) {
        this.unacceptedGenerations = unacceptedGenerations;
        return this;
    }
    public java.util.List<ListSessionScanMessagesResponseBodyUnacceptedGenerations> getUnacceptedGenerations() {
        return this.unacceptedGenerations;
    }

    public static class ListSessionScanMessagesResponseBodyItemsCreditConfirmationCandidates extends TeaModel {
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

        public static ListSessionScanMessagesResponseBodyItemsCreditConfirmationCandidates build(java.util.Map<String, ?> map) throws Exception {
            ListSessionScanMessagesResponseBodyItemsCreditConfirmationCandidates self = new ListSessionScanMessagesResponseBodyItemsCreditConfirmationCandidates();
            return TeaModel.build(map, self);
        }

        public ListSessionScanMessagesResponseBodyItemsCreditConfirmationCandidates setDisplayName(String displayName) {
            this.displayName = displayName;
            return this;
        }
        public String getDisplayName() {
            return this.displayName;
        }

        public ListSessionScanMessagesResponseBodyItemsCreditConfirmationCandidates setSkillCode(String skillCode) {
            this.skillCode = skillCode;
            return this;
        }
        public String getSkillCode() {
            return this.skillCode;
        }

    }

    public static class ListSessionScanMessagesResponseBodyItemsCreditConfirmation extends TeaModel {
        /**
         * <p>The list of target skills available for selection.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;skillCode&quot;:&quot;sales-report&quot;,&quot;displayName&quot;:&quot;Sales report&quot;}]</p>
         */
        @NameInMap("candidates")
        public java.util.List<ListSessionScanMessagesResponseBodyItemsCreditConfirmationCandidates> candidates;

        /**
         * <p>The turn ID that generated the candidates, which is used as the confirmationTurnId during confirmation.</p>
         * 
         * <strong>example:</strong>
         * <p>gen-01</p>
         */
        @NameInMap("sourceTurnId")
        public String sourceTurnId;

        public static ListSessionScanMessagesResponseBodyItemsCreditConfirmation build(java.util.Map<String, ?> map) throws Exception {
            ListSessionScanMessagesResponseBodyItemsCreditConfirmation self = new ListSessionScanMessagesResponseBodyItemsCreditConfirmation();
            return TeaModel.build(map, self);
        }

        public ListSessionScanMessagesResponseBodyItemsCreditConfirmation setCandidates(java.util.List<ListSessionScanMessagesResponseBodyItemsCreditConfirmationCandidates> candidates) {
            this.candidates = candidates;
            return this;
        }
        public java.util.List<ListSessionScanMessagesResponseBodyItemsCreditConfirmationCandidates> getCandidates() {
            return this.candidates;
        }

        public ListSessionScanMessagesResponseBodyItemsCreditConfirmation setSourceTurnId(String sourceTurnId) {
            this.sourceTurnId = sourceTurnId;
            return this;
        }
        public String getSourceTurnId() {
            return this.sourceTurnId;
        }

    }

    public static class ListSessionScanMessagesResponseBodyItems extends TeaModel {
        /**
         * <p>The text content. The value cannot be empty and can contain up to 20,000 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Summarize reasons by position</p>
         */
        @NameInMap("content")
        public String content;

        /**
         * <p>The time when the record was created. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-14T01:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The candidates and source turn returned when the user is required to select a skill.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;sourceTurnId&quot;:&quot;gen-01&quot;,&quot;candidates&quot;:[{&quot;skillCode&quot;:&quot;sales-report&quot;,&quot;displayName&quot;:&quot;Sales report&quot;}]}</p>
         */
        @NameInMap("creditConfirmation")
        public ListSessionScanMessagesResponseBodyItemsCreditConfirmation creditConfirmation;

        /**
         * <p>The turn ID of the custom analysis, which is used to locate the answer within the same execution.</p>
         * 
         * <strong>example:</strong>
         * <p>gen-01</p>
         */
        @NameInMap("generationId")
        public String generationId;

        /**
         * <p>The message ID.</p>
         * 
         * <strong>example:</strong>
         * <p>msg-22</p>
         */
        @NameInMap("messageId")
        public String messageId;

        /**
         * <p>The message role. A value of user indicates the questioner, and assistant indicates the assistant.</p>
         * 
         * <strong>example:</strong>
         * <p>assistant</p>
         */
        @NameInMap("role")
        public String role;

        /**
         * <p>The message status. A value of COMPLETED indicates that the message is completed.</p>
         * 
         * <strong>example:</strong>
         * <p>COMPLETED</p>
         */
        @NameInMap("status")
        public String status;

        public static ListSessionScanMessagesResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListSessionScanMessagesResponseBodyItems self = new ListSessionScanMessagesResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListSessionScanMessagesResponseBodyItems setContent(String content) {
            this.content = content;
            return this;
        }
        public String getContent() {
            return this.content;
        }

        public ListSessionScanMessagesResponseBodyItems setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListSessionScanMessagesResponseBodyItems setCreditConfirmation(ListSessionScanMessagesResponseBodyItemsCreditConfirmation creditConfirmation) {
            this.creditConfirmation = creditConfirmation;
            return this;
        }
        public ListSessionScanMessagesResponseBodyItemsCreditConfirmation getCreditConfirmation() {
            return this.creditConfirmation;
        }

        public ListSessionScanMessagesResponseBodyItems setGenerationId(String generationId) {
            this.generationId = generationId;
            return this;
        }
        public String getGenerationId() {
            return this.generationId;
        }

        public ListSessionScanMessagesResponseBodyItems setMessageId(String messageId) {
            this.messageId = messageId;
            return this;
        }
        public String getMessageId() {
            return this.messageId;
        }

        public ListSessionScanMessagesResponseBodyItems setRole(String role) {
            this.role = role;
            return this;
        }
        public String getRole() {
            return this.role;
        }

        public ListSessionScanMessagesResponseBodyItems setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class ListSessionScanMessagesResponseBodyUnacceptedGenerations extends TeaModel {
        /**
         * <p>The message ID of the assistant&quot;s answer in the current turn.</p>
         * 
         * <strong>example:</strong>
         * <p>msg-22</p>
         */
        @NameInMap("assistantMessageId")
        public String assistantMessageId;

        /**
         * <p>The time when the record was created. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-14T01:00:00Z</p>
         */
        @NameInMap("createdAt")
        public String createdAt;

        /**
         * <p>The public failure reason. This parameter is empty if the generation is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>Analysis materials are unavailable</p>
         */
        @NameInMap("failureReason")
        public String failureReason;

        /**
         * <p>The turn ID of the custom analysis, which is used to locate the answer within the same execution.</p>
         * 
         * <strong>example:</strong>
         * <p>gen-01</p>
         */
        @NameInMap("generationId")
        public String generationId;

        /**
         * <p>The generation status. Valid values: QUEUED (queued), RUNNING (generating), SUCCESS (successful), FAILED (failed), and CANCELLED (canceled).</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        @NameInMap("generationStatus")
        public String generationStatus;

        /**
         * <p>The processing phase of the generation in the current turn.</p>
         * 
         * <strong>example:</strong>
         * <p>PREPARING</p>
         */
        @NameInMap("phase")
        public String phase;

        /**
         * <p>The original question content, which is visible only to the original questioner.</p>
         * 
         * <strong>example:</strong>
         * <p>Summarize reasons by position</p>
         */
        @NameInMap("question")
        public String question;

        /**
         * <p>The acceptance status of the generation request. A value of PENDING indicates pending acceptance, and ACCEPTED indicates accepted.</p>
         * 
         * <strong>example:</strong>
         * <p>ACCEPTED</p>
         */
        @NameInMap("submitStatus")
        public String submitStatus;

        public static ListSessionScanMessagesResponseBodyUnacceptedGenerations build(java.util.Map<String, ?> map) throws Exception {
            ListSessionScanMessagesResponseBodyUnacceptedGenerations self = new ListSessionScanMessagesResponseBodyUnacceptedGenerations();
            return TeaModel.build(map, self);
        }

        public ListSessionScanMessagesResponseBodyUnacceptedGenerations setAssistantMessageId(String assistantMessageId) {
            this.assistantMessageId = assistantMessageId;
            return this;
        }
        public String getAssistantMessageId() {
            return this.assistantMessageId;
        }

        public ListSessionScanMessagesResponseBodyUnacceptedGenerations setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListSessionScanMessagesResponseBodyUnacceptedGenerations setFailureReason(String failureReason) {
            this.failureReason = failureReason;
            return this;
        }
        public String getFailureReason() {
            return this.failureReason;
        }

        public ListSessionScanMessagesResponseBodyUnacceptedGenerations setGenerationId(String generationId) {
            this.generationId = generationId;
            return this;
        }
        public String getGenerationId() {
            return this.generationId;
        }

        public ListSessionScanMessagesResponseBodyUnacceptedGenerations setGenerationStatus(String generationStatus) {
            this.generationStatus = generationStatus;
            return this;
        }
        public String getGenerationStatus() {
            return this.generationStatus;
        }

        public ListSessionScanMessagesResponseBodyUnacceptedGenerations setPhase(String phase) {
            this.phase = phase;
            return this;
        }
        public String getPhase() {
            return this.phase;
        }

        public ListSessionScanMessagesResponseBodyUnacceptedGenerations setQuestion(String question) {
            this.question = question;
            return this;
        }
        public String getQuestion() {
            return this.question;
        }

        public ListSessionScanMessagesResponseBodyUnacceptedGenerations setSubmitStatus(String submitStatus) {
            this.submitStatus = submitStatus;
            return this;
        }
        public String getSubmitStatus() {
            return this.submitStatus;
        }

    }

}

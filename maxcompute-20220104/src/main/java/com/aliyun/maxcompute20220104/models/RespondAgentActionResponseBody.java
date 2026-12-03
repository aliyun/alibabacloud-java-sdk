// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class RespondAgentActionResponseBody extends TeaModel {
    /**
     * <p>The response result.</p>
     */
    @NameInMap("data")
    public RespondAgentActionResponseBodyData data;

    /**
     * <p>The error code. This field is not returned if the call is successful. If the call fails, a specific error code is returned to help locate the cause of the error.</p>
     * 
     * <strong>example:</strong>
     * <p>InvalidParameter</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message. This field is not returned if the call is successful. If the call fails, a human-readable error description is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>The specified parameter is invalid.</p>
     */
    @NameInMap("errorMsg")
    public String errorMsg;

    /**
     * <p>The business status code. This field is not returned if the call is successful. If the call fails, the corresponding HTTP error code is returned, such as 400, 403, 404, or 500.</p>
     * 
     * <strong>example:</strong>
     * <p>400</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The request ID, which uniquely identifies the request and can be used for troubleshooting and log correlation.</p>
     * 
     * <strong>example:</strong>
     * <p>A3F5B7C9-1D2E-4F6A-8B9C-0D1E2F3A4B5C</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static RespondAgentActionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RespondAgentActionResponseBody self = new RespondAgentActionResponseBody();
        return TeaModel.build(map, self);
    }

    public RespondAgentActionResponseBody setData(RespondAgentActionResponseBodyData data) {
        this.data = data;
        return this;
    }
    public RespondAgentActionResponseBodyData getData() {
        return this.data;
    }

    public RespondAgentActionResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public RespondAgentActionResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public RespondAgentActionResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public RespondAgentActionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class RespondAgentActionResponseBodyDataResponse extends TeaModel {
        /**
         * <p>The action ID.</p>
         * 
         * <strong>example:</strong>
         * <p>exec:01J5ZKQ8M7N2P4R6T8V0W2X4Y6</p>
         */
        @NameInMap("id")
        public String id;

        /**
         * <p>The failure reason. For example, empty_answer indicates that no option or text answer was provided for a question action, and unsupported_decision indicates that the approval decision is not within the accepted range.</p>
         * 
         * <strong>example:</strong>
         * <p>empty_answer</p>
         */
        @NameInMap("reason")
        public String reason;

        /**
         * <p>The action processing status, such as resolved.</p>
         * 
         * <strong>example:</strong>
         * <p>resolved</p>
         */
        @NameInMap("status")
        public String status;

        public static RespondAgentActionResponseBodyDataResponse build(java.util.Map<String, ?> map) throws Exception {
            RespondAgentActionResponseBodyDataResponse self = new RespondAgentActionResponseBodyDataResponse();
            return TeaModel.build(map, self);
        }

        public RespondAgentActionResponseBodyDataResponse setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public RespondAgentActionResponseBodyDataResponse setReason(String reason) {
            this.reason = reason;
            return this;
        }
        public String getReason() {
            return this.reason;
        }

        public RespondAgentActionResponseBodyDataResponse setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class RespondAgentActionResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the responded action.</p>
         * 
         * <strong>example:</strong>
         * <p>exec:01J5ZKQ8M7N2P4R6T8V0W2X4Y6</p>
         */
        @NameInMap("actionId")
        public String actionId;

        /**
         * <p>The action category. Valid values: exec, plugin, and question.</p>
         * 
         * <strong>example:</strong>
         * <p>exec</p>
         */
        @NameInMap("approvalKind")
        public String approvalKind;

        /**
         * <p>The conversation ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789012****#cn-shanghai#1ee04bea-0488-46b6-b85b-827e3cd37e55</p>
         */
        @NameInMap("conversationId")
        public String conversationId;

        /**
         * <p>The effective decision. For approval actions, the value is allow-once or deny. For question actions, the value is resolved.</p>
         * 
         * <strong>example:</strong>
         * <p>allow-once</p>
         */
        @NameInMap("decision")
        public String decision;

        /**
         * <p>The detailed result of the action processing. If the response fails, this field contains the failure reason. Examples include empty_answer (no answer is provided for a question action) and unsupported_decision (the approval decision is not accepted, and allowedDecisions is returned to list the valid values).</p>
         */
        @NameInMap("response")
        public RespondAgentActionResponseBodyDataResponse response;

        /**
         * <p>The agent run ID to which the action belongs. If no run is associated, an empty string is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>9f8e7d6c5b4a39281706f5e4d3c2b1a0</p>
         */
        @NameInMap("runId")
        public String runId;

        /**
         * <p>Indicates whether the action was successfully responded to.</p>
         */
        @NameInMap("success")
        public Boolean success;

        public static RespondAgentActionResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            RespondAgentActionResponseBodyData self = new RespondAgentActionResponseBodyData();
            return TeaModel.build(map, self);
        }

        public RespondAgentActionResponseBodyData setActionId(String actionId) {
            this.actionId = actionId;
            return this;
        }
        public String getActionId() {
            return this.actionId;
        }

        public RespondAgentActionResponseBodyData setApprovalKind(String approvalKind) {
            this.approvalKind = approvalKind;
            return this;
        }
        public String getApprovalKind() {
            return this.approvalKind;
        }

        public RespondAgentActionResponseBodyData setConversationId(String conversationId) {
            this.conversationId = conversationId;
            return this;
        }
        public String getConversationId() {
            return this.conversationId;
        }

        public RespondAgentActionResponseBodyData setDecision(String decision) {
            this.decision = decision;
            return this;
        }
        public String getDecision() {
            return this.decision;
        }

        public RespondAgentActionResponseBodyData setResponse(RespondAgentActionResponseBodyDataResponse response) {
            this.response = response;
            return this;
        }
        public RespondAgentActionResponseBodyDataResponse getResponse() {
            return this.response;
        }

        public RespondAgentActionResponseBodyData setRunId(String runId) {
            this.runId = runId;
            return this;
        }
        public String getRunId() {
            return this.runId;
        }

        public RespondAgentActionResponseBodyData setSuccess(Boolean success) {
            this.success = success;
            return this;
        }
        public Boolean getSuccess() {
            return this.success;
        }

    }

}

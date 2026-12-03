// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CancelAgentChatResponseBody extends TeaModel {
    /**
     * <p>The cancellation result.</p>
     */
    @NameInMap("data")
    public CancelAgentChatResponseBodyData data;

    /**
     * <p>The error code. This field is not returned if the call is successful. If the call fails, a specific error code is returned to help identify the cause of the error.</p>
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

    public static CancelAgentChatResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CancelAgentChatResponseBody self = new CancelAgentChatResponseBody();
        return TeaModel.build(map, self);
    }

    public CancelAgentChatResponseBody setData(CancelAgentChatResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CancelAgentChatResponseBodyData getData() {
        return this.data;
    }

    public CancelAgentChatResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public CancelAgentChatResponseBody setErrorMsg(String errorMsg) {
        this.errorMsg = errorMsg;
        return this;
    }
    public String getErrorMsg() {
        return this.errorMsg;
    }

    public CancelAgentChatResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public CancelAgentChatResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CancelAgentChatResponseBodyData extends TeaModel {
        /**
         * <p>The conversation ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123456789012****#cn-shanghai#1ee04bea-0488-46b6-b85b-827e3cd37e55</p>
         */
        @NameInMap("conversationId")
        public String conversationId;

        /**
         * <p>Indicates whether the cancellation request is successfully propagated to the agent runtime.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        @NameInMap("openclawCancelled")
        public String openclawCancelled;

        /**
         * <p>The reason for the cancellation failure or why no cancellation occurred. An empty string is returned if the cancellation is successful. If expectedTurnId is specified and the turn has already ended, TURN_ENDED is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>TURN_ENDED</p>
         */
        @NameInMap("reason")
        public String reason;

        /**
         * <p>The ID of the canceled agent run. An empty string is returned if no active run is canceled.</p>
         * 
         * <strong>example:</strong>
         * <p>9f8e7d6c5b4a39281706f5e4d3c2b1a0</p>
         */
        @NameInMap("runId")
        public String runId;

        /**
         * <p>Indicates whether the generation is successfully stopped.</p>
         */
        @NameInMap("success")
        public Boolean success;

        public static CancelAgentChatResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CancelAgentChatResponseBodyData self = new CancelAgentChatResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CancelAgentChatResponseBodyData setConversationId(String conversationId) {
            this.conversationId = conversationId;
            return this;
        }
        public String getConversationId() {
            return this.conversationId;
        }

        public CancelAgentChatResponseBodyData setOpenclawCancelled(String openclawCancelled) {
            this.openclawCancelled = openclawCancelled;
            return this;
        }
        public String getOpenclawCancelled() {
            return this.openclawCancelled;
        }

        public CancelAgentChatResponseBodyData setReason(String reason) {
            this.reason = reason;
            return this;
        }
        public String getReason() {
            return this.reason;
        }

        public CancelAgentChatResponseBodyData setRunId(String runId) {
            this.runId = runId;
            return this;
        }
        public String getRunId() {
            return this.runId;
        }

        public CancelAgentChatResponseBodyData setSuccess(Boolean success) {
            this.success = success;
            return this;
        }
        public Boolean getSuccess() {
            return this.success;
        }

    }

}

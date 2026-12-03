// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class GetPushGitResultResponseBody extends TeaModel {
    /**
     * <p>The result of the asynchronous Git push operation.</p>
     */
    @NameInMap("data")
    public GetPushGitResultResponseBodyData data;

    /**
     * <p>The business error code. This parameter is not empty when success is false, and is empty when success is true.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The business error message. This parameter is not empty when success is false, and is empty when success is true.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("errorMessage")
    public String errorMessage;

    /**
     * <p>The business status code, which is uniformly set to 200. The success field indicates whether the business request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpCode")
    public Integer httpCode;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>CBC799F0-AS7S-1D30-8A4F-882ED4DD****</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the business request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static GetPushGitResultResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetPushGitResultResponseBody self = new GetPushGitResultResponseBody();
        return TeaModel.build(map, self);
    }

    public GetPushGitResultResponseBody setData(GetPushGitResultResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetPushGitResultResponseBodyData getData() {
        return this.data;
    }

    public GetPushGitResultResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetPushGitResultResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public GetPushGitResultResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetPushGitResultResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetPushGitResultResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetPushGitResultResponseBodyData extends TeaModel {
        /**
         * <p>The latest commit ID after the push operation is completed.</p>
         * 
         * <strong>example:</strong>
         * <p>a1b2c3d4e5f6a7b8c9d0e1f2a3b4c5d6e7f8****</p>
         */
        @NameInMap("latestCommitId")
        public String latestCommitId;

        /**
         * <p>The push operation information.</p>
         * 
         * <strong>example:</strong>
         * <p>Current ticket status is EXECUTING, please wait</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>Indicates whether the push operation is successful.</p>
         */
        @NameInMap("pushSuccess")
        public Boolean pushSuccess;

        /**
         * <p>The ticket status. Valid values: EXECUTING (executing), FINISHED (finished), and FAILED (failed).</p>
         * 
         * <strong>example:</strong>
         * <p>EXECUTING</p>
         */
        @NameInMap("ticketStatus")
        public String ticketStatus;

        public static GetPushGitResultResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetPushGitResultResponseBodyData self = new GetPushGitResultResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetPushGitResultResponseBodyData setLatestCommitId(String latestCommitId) {
            this.latestCommitId = latestCommitId;
            return this;
        }
        public String getLatestCommitId() {
            return this.latestCommitId;
        }

        public GetPushGitResultResponseBodyData setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public GetPushGitResultResponseBodyData setPushSuccess(Boolean pushSuccess) {
            this.pushSuccess = pushSuccess;
            return this;
        }
        public Boolean getPushSuccess() {
            return this.pushSuccess;
        }

        public GetPushGitResultResponseBodyData setTicketStatus(String ticketStatus) {
            this.ticketStatus = ticketStatus;
            return this;
        }
        public String getTicketStatus() {
            return this.ticketStatus;
        }

    }

}

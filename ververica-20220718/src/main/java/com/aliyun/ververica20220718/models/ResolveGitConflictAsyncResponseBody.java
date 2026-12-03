// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class ResolveGitConflictAsyncResponseBody extends TeaModel {
    /**
     * <p>The asynchronous ticket information.</p>
     */
    @NameInMap("data")
    public ResolveGitConflictAsyncResponseBodyData data;

    /**
     * <p>The error code. This field is not empty when success is false and is empty when success is true.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The error message. This field is not empty when success is false and is empty when success is true.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("errorMessage")
    public String errorMessage;

    /**
     * <p>The business status code. The value is always 200. Use the success field to determine whether the request is successful.</p>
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
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static ResolveGitConflictAsyncResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ResolveGitConflictAsyncResponseBody self = new ResolveGitConflictAsyncResponseBody();
        return TeaModel.build(map, self);
    }

    public ResolveGitConflictAsyncResponseBody setData(ResolveGitConflictAsyncResponseBodyData data) {
        this.data = data;
        return this;
    }
    public ResolveGitConflictAsyncResponseBodyData getData() {
        return this.data;
    }

    public ResolveGitConflictAsyncResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public ResolveGitConflictAsyncResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public ResolveGitConflictAsyncResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public ResolveGitConflictAsyncResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ResolveGitConflictAsyncResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class ResolveGitConflictAsyncResponseBodyData extends TeaModel {
        /**
         * <p>The asynchronous ticket ID. You can use this ID to query the result of the asynchronous operation.</p>
         * 
         * <strong>example:</strong>
         * <p>5f2d9a8c-xxxx-xxxx-xxxx-xxxxxxxxxxxx</p>
         */
        @NameInMap("ticketId")
        public String ticketId;

        public static ResolveGitConflictAsyncResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            ResolveGitConflictAsyncResponseBodyData self = new ResolveGitConflictAsyncResponseBodyData();
            return TeaModel.build(map, self);
        }

        public ResolveGitConflictAsyncResponseBodyData setTicketId(String ticketId) {
            this.ticketId = ticketId;
            return this;
        }
        public String getTicketId() {
            return this.ticketId;
        }

    }

}

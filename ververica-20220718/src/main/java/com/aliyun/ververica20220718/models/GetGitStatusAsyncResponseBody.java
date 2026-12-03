// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class GetGitStatusAsyncResponseBody extends TeaModel {
    /**
     * <p>The asynchronous ticket information.</p>
     */
    @NameInMap("data")
    public GetGitStatusAsyncResponseBodyData data;

    /**
     * <p>The business error code. This field is not empty when success is false and is empty when success is true.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("errorCode")
    public String errorCode;

    /**
     * <p>The business error message. This field is not empty when success is false and is empty when success is true.</p>
     * 
     * <strong>example:</strong>
     * <p>&quot;&quot;</p>
     */
    @NameInMap("errorMessage")
    public String errorMessage;

    /**
     * <p>The business status code, which is uniformly set to 200. Use the success field to determine whether the business request is successful.</p>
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

    public static GetGitStatusAsyncResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetGitStatusAsyncResponseBody self = new GetGitStatusAsyncResponseBody();
        return TeaModel.build(map, self);
    }

    public GetGitStatusAsyncResponseBody setData(GetGitStatusAsyncResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetGitStatusAsyncResponseBodyData getData() {
        return this.data;
    }

    public GetGitStatusAsyncResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetGitStatusAsyncResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public GetGitStatusAsyncResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetGitStatusAsyncResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetGitStatusAsyncResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetGitStatusAsyncResponseBodyData extends TeaModel {
        /**
         * <p>The asynchronous ticket ID. You can use this ID to query the result of the asynchronous operation.</p>
         * 
         * <strong>example:</strong>
         * <p>5f2d9a8c-xxxx-xxxx-xxxx-xxxxxxxxxxxx</p>
         */
        @NameInMap("ticketId")
        public String ticketId;

        public static GetGitStatusAsyncResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetGitStatusAsyncResponseBodyData self = new GetGitStatusAsyncResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetGitStatusAsyncResponseBodyData setTicketId(String ticketId) {
            this.ticketId = ticketId;
            return this;
        }
        public String getTicketId() {
            return this.ticketId;
        }

    }

}

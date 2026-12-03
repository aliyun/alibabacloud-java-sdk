// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class GetGitStatusResultResponseBody extends TeaModel {
    /**
     * <p>The result of the Git status asynchronous operation.</p>
     */
    @NameInMap("data")
    public GetGitStatusResultResponseBodyData data;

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
     * <p>The business status code, which is always 200. The success parameter indicates whether the business request is successful.</p>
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

    public static GetGitStatusResultResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetGitStatusResultResponseBody self = new GetGitStatusResultResponseBody();
        return TeaModel.build(map, self);
    }

    public GetGitStatusResultResponseBody setData(GetGitStatusResultResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetGitStatusResultResponseBodyData getData() {
        return this.data;
    }

    public GetGitStatusResultResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetGitStatusResultResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public GetGitStatusResultResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetGitStatusResultResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetGitStatusResultResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetGitStatusResultResponseBodyData extends TeaModel {
        /**
         * <p>The diff content between the local and remote repositories. The key is the diff type (ADD, MODIFY, DELETE, RENAME, or COPY), and the value is the list of diff files of this type.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ADD&quot;: []}</p>
         */
        @NameInMap("diffs")
        public java.util.Map<String, java.util.List<DataDiffsValue>> diffs;

        /**
         * <p>The status operation message.</p>
         * 
         * <strong>example:</strong>
         * <p>Current ticket status is EXECUTING, please wait</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>Indicates whether the Git status query is successful.</p>
         */
        @NameInMap("statusSuccess")
        public Boolean statusSuccess;

        /**
         * <p>The ticket status. Valid values: EXECUTING, FINISHED, and FAILED.</p>
         * 
         * <strong>example:</strong>
         * <p>EXECUTING</p>
         */
        @NameInMap("ticketStatus")
        public String ticketStatus;

        public static GetGitStatusResultResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetGitStatusResultResponseBodyData self = new GetGitStatusResultResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetGitStatusResultResponseBodyData setDiffs(java.util.Map<String, java.util.List<DataDiffsValue>> diffs) {
            this.diffs = diffs;
            return this;
        }
        public java.util.Map<String, java.util.List<DataDiffsValue>> getDiffs() {
            return this.diffs;
        }

        public GetGitStatusResultResponseBodyData setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public GetGitStatusResultResponseBodyData setStatusSuccess(Boolean statusSuccess) {
            this.statusSuccess = statusSuccess;
            return this;
        }
        public Boolean getStatusSuccess() {
            return this.statusSuccess;
        }

        public GetGitStatusResultResponseBodyData setTicketStatus(String ticketStatus) {
            this.ticketStatus = ticketStatus;
            return this;
        }
        public String getTicketStatus() {
            return this.ticketStatus;
        }

    }

}

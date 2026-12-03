// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class GetResolveGitConflictResultResponseBody extends TeaModel {
    /**
     * <p>The result of the asynchronous Git conflict resolution operation.</p>
     */
    @NameInMap("data")
    public GetResolveGitConflictResultResponseBodyData data;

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
     * <p>The business status code, which is always 200. The success field indicates whether the business request is successful.</p>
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

    public static GetResolveGitConflictResultResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetResolveGitConflictResultResponseBody self = new GetResolveGitConflictResultResponseBody();
        return TeaModel.build(map, self);
    }

    public GetResolveGitConflictResultResponseBody setData(GetResolveGitConflictResultResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetResolveGitConflictResultResponseBodyData getData() {
        return this.data;
    }

    public GetResolveGitConflictResultResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public GetResolveGitConflictResultResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public GetResolveGitConflictResultResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public GetResolveGitConflictResultResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetResolveGitConflictResultResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetResolveGitConflictResultResponseBodyDataApplyChangeDataErrors extends TeaModel {
        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>Failed to update the draft file</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>The path of the file where the error occurred.</p>
         * 
         * <strong>example:</strong>
         * <p>sql/my_job.sql</p>
         */
        @NameInMap("path")
        public String path;

        public static GetResolveGitConflictResultResponseBodyDataApplyChangeDataErrors build(java.util.Map<String, ?> map) throws Exception {
            GetResolveGitConflictResultResponseBodyDataApplyChangeDataErrors self = new GetResolveGitConflictResultResponseBodyDataApplyChangeDataErrors();
            return TeaModel.build(map, self);
        }

        public GetResolveGitConflictResultResponseBodyDataApplyChangeDataErrors setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public GetResolveGitConflictResultResponseBodyDataApplyChangeDataErrors setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

    }

    public static class GetResolveGitConflictResultResponseBodyData extends TeaModel {
        /**
         * <p>The list of errors that occur when applying changes to the draft after conflict resolution.</p>
         */
        @NameInMap("applyChangeDataErrors")
        public java.util.List<GetResolveGitConflictResultResponseBodyDataApplyChangeDataErrors> applyChangeDataErrors;

        /**
         * <p>The message about the conflict resolution operation.</p>
         * 
         * <strong>example:</strong>
         * <p>Current ticket status is EXECUTING, please wait</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>Indicates whether the conflict resolution operation is successful.</p>
         */
        @NameInMap("resolveConflictSuccess")
        public Boolean resolveConflictSuccess;

        /**
         * <p>The ticket status. Valid values:</p>
         * <ul>
         * <li>EXECUTING: The execution is in progress.</li>
         * <li>FINISHED: The execution is completed.</li>
         * <li>FAILED: The execution failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>EXECUTING</p>
         */
        @NameInMap("ticketStatus")
        public String ticketStatus;

        public static GetResolveGitConflictResultResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetResolveGitConflictResultResponseBodyData self = new GetResolveGitConflictResultResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetResolveGitConflictResultResponseBodyData setApplyChangeDataErrors(java.util.List<GetResolveGitConflictResultResponseBodyDataApplyChangeDataErrors> applyChangeDataErrors) {
            this.applyChangeDataErrors = applyChangeDataErrors;
            return this;
        }
        public java.util.List<GetResolveGitConflictResultResponseBodyDataApplyChangeDataErrors> getApplyChangeDataErrors() {
            return this.applyChangeDataErrors;
        }

        public GetResolveGitConflictResultResponseBodyData setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public GetResolveGitConflictResultResponseBodyData setResolveConflictSuccess(Boolean resolveConflictSuccess) {
            this.resolveConflictSuccess = resolveConflictSuccess;
            return this;
        }
        public Boolean getResolveConflictSuccess() {
            return this.resolveConflictSuccess;
        }

        public GetResolveGitConflictResultResponseBodyData setTicketStatus(String ticketStatus) {
            this.ticketStatus = ticketStatus;
            return this;
        }
        public String getTicketStatus() {
            return this.ticketStatus;
        }

    }

}

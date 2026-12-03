// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class FetchGitResponseBody extends TeaModel {
    /**
     * <p>The result of the fetch operation.</p>
     */
    @NameInMap("data")
    public FetchGitResponseBodyData data;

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

    public static FetchGitResponseBody build(java.util.Map<String, ?> map) throws Exception {
        FetchGitResponseBody self = new FetchGitResponseBody();
        return TeaModel.build(map, self);
    }

    public FetchGitResponseBody setData(FetchGitResponseBodyData data) {
        this.data = data;
        return this;
    }
    public FetchGitResponseBodyData getData() {
        return this.data;
    }

    public FetchGitResponseBody setErrorCode(String errorCode) {
        this.errorCode = errorCode;
        return this;
    }
    public String getErrorCode() {
        return this.errorCode;
    }

    public FetchGitResponseBody setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public FetchGitResponseBody setHttpCode(Integer httpCode) {
        this.httpCode = httpCode;
        return this;
    }
    public Integer getHttpCode() {
        return this.httpCode;
    }

    public FetchGitResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public FetchGitResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class FetchGitResponseBodyData extends TeaModel {
        /**
         * <p>Indicates whether the fetch operation is successful.</p>
         */
        @NameInMap("fetchSuccess")
        public Boolean fetchSuccess;

        /**
         * <p>The latest commit ID of the remote repository.</p>
         * 
         * <strong>example:</strong>
         * <p>a1b2c3d4e5f6a7b8c9d0e1f2a3b4c5d6e7f8****</p>
         */
        @NameInMap("latestCommitId")
        public String latestCommitId;

        /**
         * <p>The message of the fetch operation.</p>
         * 
         * <strong>example:</strong>
         * <p>Current ticket status is EXECUTING, please wait</p>
         */
        @NameInMap("message")
        public String message;

        /**
         * <p>Indicates whether the remote repository has updates.</p>
         */
        @NameInMap("remoteHasUpdated")
        public Boolean remoteHasUpdated;

        public static FetchGitResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            FetchGitResponseBodyData self = new FetchGitResponseBodyData();
            return TeaModel.build(map, self);
        }

        public FetchGitResponseBodyData setFetchSuccess(Boolean fetchSuccess) {
            this.fetchSuccess = fetchSuccess;
            return this;
        }
        public Boolean getFetchSuccess() {
            return this.fetchSuccess;
        }

        public FetchGitResponseBodyData setLatestCommitId(String latestCommitId) {
            this.latestCommitId = latestCommitId;
            return this;
        }
        public String getLatestCommitId() {
            return this.latestCommitId;
        }

        public FetchGitResponseBodyData setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

        public FetchGitResponseBodyData setRemoteHasUpdated(Boolean remoteHasUpdated) {
            this.remoteHasUpdated = remoteHasUpdated;
            return this;
        }
        public Boolean getRemoteHasUpdated() {
            return this.remoteHasUpdated;
        }

    }

}

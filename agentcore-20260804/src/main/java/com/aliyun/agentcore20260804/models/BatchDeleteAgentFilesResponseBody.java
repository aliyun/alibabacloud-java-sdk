// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class BatchDeleteAgentFilesResponseBody extends TeaModel {
    /**
     * <p>The service result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The business result of deleting agent files or directories.</p>
     */
    @NameInMap("data")
    public BatchDeleteAgentFilesResponseBodyData data;

    /**
     * <p>The HTTP status code returned by the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result description of the call.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The unique identifier of the request, which can be used to locate the call record.</p>
     * 
     * <strong>example:</strong>
     * <p>req-example</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the call was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static BatchDeleteAgentFilesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        BatchDeleteAgentFilesResponseBody self = new BatchDeleteAgentFilesResponseBody();
        return TeaModel.build(map, self);
    }

    public BatchDeleteAgentFilesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public BatchDeleteAgentFilesResponseBody setData(BatchDeleteAgentFilesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public BatchDeleteAgentFilesResponseBodyData getData() {
        return this.data;
    }

    public BatchDeleteAgentFilesResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public BatchDeleteAgentFilesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public BatchDeleteAgentFilesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public BatchDeleteAgentFilesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class BatchDeleteAgentFilesResponseBodyDataResults extends TeaModel {
        /**
         * <p>The service error code returned when the deletion of the item fails.</p>
         * 
         * <strong>example:</strong>
         * <p>ACCESS_DENIED</p>
         */
        @NameInMap("code")
        public String code;

        /**
         * <p>The list of paths that failed to be deleted during recursive deletion.</p>
         */
        @NameInMap("failedPaths")
        public java.util.List<String> failedPaths;

        /**
         * <p>The path of the item in the selected file space. A directory path must end with a forward slash (/).</p>
         * 
         * <strong>example:</strong>
         * <p>/data/notes.txt</p>
         */
        @NameInMap("path")
        public String path;

        /**
         * <p>The deletion result status of a single item.</p>
         * 
         * <strong>example:</strong>
         * <p>DELETED</p>
         */
        @NameInMap("status")
        public String status;

        public static BatchDeleteAgentFilesResponseBodyDataResults build(java.util.Map<String, ?> map) throws Exception {
            BatchDeleteAgentFilesResponseBodyDataResults self = new BatchDeleteAgentFilesResponseBodyDataResults();
            return TeaModel.build(map, self);
        }

        public BatchDeleteAgentFilesResponseBodyDataResults setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public BatchDeleteAgentFilesResponseBodyDataResults setFailedPaths(java.util.List<String> failedPaths) {
            this.failedPaths = failedPaths;
            return this;
        }
        public java.util.List<String> getFailedPaths() {
            return this.failedPaths;
        }

        public BatchDeleteAgentFilesResponseBodyDataResults setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public BatchDeleteAgentFilesResponseBodyDataResults setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class BatchDeleteAgentFilesResponseBodyData extends TeaModel {
        /**
         * <p>The processing mode. Valid values: DONE (the deletion is completed) and TASK (the deletion is processed asynchronously).</p>
         * 
         * <strong>example:</strong>
         * <p>DONE</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The list of deletion results returned for each selected item.</p>
         */
        @NameInMap("results")
        public java.util.List<BatchDeleteAgentFilesResponseBodyDataResults> results;

        /**
         * <p>The overall status of the deletion.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCEEDED</p>
         */
        @NameInMap("state")
        public String state;

        /**
         * <p>The ID of the asynchronous task. You can call the GetAgentFileTask operation in the same file space to query the progress and result.</p>
         * 
         * <strong>example:</strong>
         * <p>td1</p>
         */
        @NameInMap("taskId")
        public String taskId;

        public static BatchDeleteAgentFilesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            BatchDeleteAgentFilesResponseBodyData self = new BatchDeleteAgentFilesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public BatchDeleteAgentFilesResponseBodyData setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public BatchDeleteAgentFilesResponseBodyData setResults(java.util.List<BatchDeleteAgentFilesResponseBodyDataResults> results) {
            this.results = results;
            return this;
        }
        public java.util.List<BatchDeleteAgentFilesResponseBodyDataResults> getResults() {
            return this.results;
        }

        public BatchDeleteAgentFilesResponseBodyData setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public BatchDeleteAgentFilesResponseBodyData setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

    }

}

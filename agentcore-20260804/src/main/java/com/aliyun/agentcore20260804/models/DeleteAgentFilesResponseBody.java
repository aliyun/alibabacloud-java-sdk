// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class DeleteAgentFilesResponseBody extends TeaModel {
    /**
     * <p>The business result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The business result of deleting the agent file or directory.</p>
     */
    @NameInMap("data")
    public DeleteAgentFilesResponseBodyData data;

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

    public static DeleteAgentFilesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteAgentFilesResponseBody self = new DeleteAgentFilesResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteAgentFilesResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DeleteAgentFilesResponseBody setData(DeleteAgentFilesResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DeleteAgentFilesResponseBodyData getData() {
        return this.data;
    }

    public DeleteAgentFilesResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public DeleteAgentFilesResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DeleteAgentFilesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DeleteAgentFilesResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DeleteAgentFilesResponseBodyDataResults extends TeaModel {
        /**
         * <p>The business error code returned when the item fails to be deleted.</p>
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

        public static DeleteAgentFilesResponseBodyDataResults build(java.util.Map<String, ?> map) throws Exception {
            DeleteAgentFilesResponseBodyDataResults self = new DeleteAgentFilesResponseBodyDataResults();
            return TeaModel.build(map, self);
        }

        public DeleteAgentFilesResponseBodyDataResults setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public DeleteAgentFilesResponseBodyDataResults setFailedPaths(java.util.List<String> failedPaths) {
            this.failedPaths = failedPaths;
            return this;
        }
        public java.util.List<String> getFailedPaths() {
            return this.failedPaths;
        }

        public DeleteAgentFilesResponseBodyDataResults setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public DeleteAgentFilesResponseBodyDataResults setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class DeleteAgentFilesResponseBodyData extends TeaModel {
        /**
         * <p>The deletion mode. Valid values: DONE: indicates that the deletion is completed. TASK: indicates that the deletion is processed asynchronously.</p>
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
        public java.util.List<DeleteAgentFilesResponseBodyDataResults> results;

        /**
         * <p>The overall state of the deletion.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCEEDED</p>
         */
        @NameInMap("state")
        public String state;

        /**
         * <p>The ID of the asynchronous task. You can call GetAgentFileTask in the same file space to query the progress and results.</p>
         * 
         * <strong>example:</strong>
         * <p>td1</p>
         */
        @NameInMap("taskId")
        public String taskId;

        public static DeleteAgentFilesResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DeleteAgentFilesResponseBodyData self = new DeleteAgentFilesResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DeleteAgentFilesResponseBodyData setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public DeleteAgentFilesResponseBodyData setResults(java.util.List<DeleteAgentFilesResponseBodyDataResults> results) {
            this.results = results;
            return this;
        }
        public java.util.List<DeleteAgentFilesResponseBodyDataResults> getResults() {
            return this.results;
        }

        public DeleteAgentFilesResponseBodyData setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public DeleteAgentFilesResponseBodyData setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

    }

}

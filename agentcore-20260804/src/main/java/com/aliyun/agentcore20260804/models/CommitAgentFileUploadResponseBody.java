// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CommitAgentFileUploadResponseBody extends TeaModel {
    /**
     * <p>The business result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The business result of submitting the agent file upload.</p>
     */
    @NameInMap("data")
    public CommitAgentFileUploadResponseBodyData data;

    /**
     * <p>The HTTP status code returned by the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>202</p>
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

    public static CommitAgentFileUploadResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CommitAgentFileUploadResponseBody self = new CommitAgentFileUploadResponseBody();
        return TeaModel.build(map, self);
    }

    public CommitAgentFileUploadResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CommitAgentFileUploadResponseBody setData(CommitAgentFileUploadResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CommitAgentFileUploadResponseBodyData getData() {
        return this.data;
    }

    public CommitAgentFileUploadResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CommitAgentFileUploadResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CommitAgentFileUploadResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CommitAgentFileUploadResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CommitAgentFileUploadResponseBodyData extends TeaModel {
        /**
         * <p>The state of the current file upload session.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLISHING</p>
         */
        @NameInMap("state")
        public String state;

        /**
         * <p>The asynchronous task ID. Call GetAgentFileTask in the same file space to query the progress and result.</p>
         * 
         * <strong>example:</strong>
         * <p>tu1</p>
         */
        @NameInMap("taskId")
        public String taskId;

        /**
         * <p>The upload session ID of a single file, used to submit the publish request or stop the upload.</p>
         * 
         * <strong>example:</strong>
         * <p>u1</p>
         */
        @NameInMap("uploadId")
        public String uploadId;

        public static CommitAgentFileUploadResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CommitAgentFileUploadResponseBodyData self = new CommitAgentFileUploadResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CommitAgentFileUploadResponseBodyData setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public CommitAgentFileUploadResponseBodyData setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public CommitAgentFileUploadResponseBodyData setUploadId(String uploadId) {
            this.uploadId = uploadId;
            return this;
        }
        public String getUploadId() {
            return this.uploadId;
        }

    }

}

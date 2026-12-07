// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CancelAgentFileUploadResponseBody extends TeaModel {
    /**
     * <p>The business result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The business result of stopping the agent file upload.</p>
     */
    @NameInMap("data")
    public CancelAgentFileUploadResponseBodyData data;

    /**
     * <p>The HTTP status code returned by the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The description of the call result.</p>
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

    public static CancelAgentFileUploadResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CancelAgentFileUploadResponseBody self = new CancelAgentFileUploadResponseBody();
        return TeaModel.build(map, self);
    }

    public CancelAgentFileUploadResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CancelAgentFileUploadResponseBody setData(CancelAgentFileUploadResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CancelAgentFileUploadResponseBodyData getData() {
        return this.data;
    }

    public CancelAgentFileUploadResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CancelAgentFileUploadResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CancelAgentFileUploadResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CancelAgentFileUploadResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CancelAgentFileUploadResponseBodyData extends TeaModel {
        /**
         * <p>The state of the current file upload session.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLISHING</p>
         */
        @NameInMap("state")
        public String state;

        /**
         * <p>The ID of the asynchronous task. You can call the GetAgentFileTask operation in the same file space to query the progress and result.</p>
         * 
         * <strong>example:</strong>
         * <p>tu1</p>
         */
        @NameInMap("taskId")
        public String taskId;

        /**
         * <p>The ID of the upload session for a single file, used to submit and publish or stop the upload.</p>
         * 
         * <strong>example:</strong>
         * <p>u1</p>
         */
        @NameInMap("uploadId")
        public String uploadId;

        public static CancelAgentFileUploadResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CancelAgentFileUploadResponseBodyData self = new CancelAgentFileUploadResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CancelAgentFileUploadResponseBodyData setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public CancelAgentFileUploadResponseBodyData setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public CancelAgentFileUploadResponseBodyData setUploadId(String uploadId) {
            this.uploadId = uploadId;
            return this;
        }
        public String getUploadId() {
            return this.uploadId;
        }

    }

}

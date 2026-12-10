// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateAgentFileUploadResponseBody extends TeaModel {
    /**
     * <p>The business result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The business result of the agent file upload request.</p>
     */
    @NameInMap("data")
    public CreateAgentFileUploadResponseBodyData data;

    /**
     * <p>The HTTP status code returned by the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The result message of the call.</p>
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
     * <p>Indicates whether the call is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static CreateAgentFileUploadResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateAgentFileUploadResponseBody self = new CreateAgentFileUploadResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateAgentFileUploadResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateAgentFileUploadResponseBody setData(CreateAgentFileUploadResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateAgentFileUploadResponseBodyData getData() {
        return this.data;
    }

    public CreateAgentFileUploadResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CreateAgentFileUploadResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateAgentFileUploadResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateAgentFileUploadResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateAgentFileUploadResponseBodyDataFilesStaging extends TeaModel {
        /**
         * <p>The channel identifier used for staging upload.</p>
         * 
         * <strong>example:</strong>
         * <p>OSS_STAGING</p>
         */
        @NameInMap("channel")
        public String channel;

        /**
         * <p>The expiration time of the session or temporary address, in RFC 3339 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-30T02:30:00Z</p>
         */
        @NameInMap("expiresAt")
        public String expiresAt;

        /**
         * <p>The request header key-value pairs that must be carried as-is during direct upload.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Content-Type&quot;:&quot;application/octet-stream&quot;}</p>
         */
        @NameInMap("headers")
        public java.util.Map<String, String> headers;

        /**
         * <p>The maximum number of bytes allowed for this staging upload.</p>
         * 
         * <strong>example:</strong>
         * <p>256</p>
         */
        @NameInMap("maxSize")
        public Long maxSize;

        /**
         * <p>The staging credential for the current upload session. Pass it back as-is when submitting for publication after the file is directly uploaded.</p>
         * 
         * <strong>example:</strong>
         * <p>ref-u1</p>
         */
        @NameInMap("receipt")
        public String receipt;

        /**
         * <p>The HTTP method used for direct upload, subject to the return value of this session.</p>
         * 
         * <strong>example:</strong>
         * <p>PUT</p>
         */
        @NameInMap("uploadMethod")
        public String uploadMethod;

        /**
         * <p>The short-term upload URL for the current file, which must be used before expiration.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://upload.example.invalid/staging/f1">https://upload.example.invalid/staging/f1</a></p>
         */
        @NameInMap("uploadUrl")
        public String uploadUrl;

        public static CreateAgentFileUploadResponseBodyDataFilesStaging build(java.util.Map<String, ?> map) throws Exception {
            CreateAgentFileUploadResponseBodyDataFilesStaging self = new CreateAgentFileUploadResponseBodyDataFilesStaging();
            return TeaModel.build(map, self);
        }

        public CreateAgentFileUploadResponseBodyDataFilesStaging setChannel(String channel) {
            this.channel = channel;
            return this;
        }
        public String getChannel() {
            return this.channel;
        }

        public CreateAgentFileUploadResponseBodyDataFilesStaging setExpiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }
        public String getExpiresAt() {
            return this.expiresAt;
        }

        public CreateAgentFileUploadResponseBodyDataFilesStaging setHeaders(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        public CreateAgentFileUploadResponseBodyDataFilesStaging setMaxSize(Long maxSize) {
            this.maxSize = maxSize;
            return this;
        }
        public Long getMaxSize() {
            return this.maxSize;
        }

        public CreateAgentFileUploadResponseBodyDataFilesStaging setReceipt(String receipt) {
            this.receipt = receipt;
            return this;
        }
        public String getReceipt() {
            return this.receipt;
        }

        public CreateAgentFileUploadResponseBodyDataFilesStaging setUploadMethod(String uploadMethod) {
            this.uploadMethod = uploadMethod;
            return this;
        }
        public String getUploadMethod() {
            return this.uploadMethod;
        }

        public CreateAgentFileUploadResponseBodyDataFilesStaging setUploadUrl(String uploadUrl) {
            this.uploadUrl = uploadUrl;
            return this;
        }
        public String getUploadUrl() {
            return this.uploadUrl;
        }

    }

    public static class CreateAgentFileUploadResponseBodyDataFiles extends TeaModel {
        /**
         * <p>The unique identifier assigned to the file by the caller in this batch upload, used to match the returned upload session.</p>
         * 
         * <strong>example:</strong>
         * <p>f1</p>
         */
        @NameInMap("clientFileId")
        public String clientFileId;

        /**
         * <p>The expiration time of the session or temporary address, in RFC 3339 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-30T02:30:00Z</p>
         */
        @NameInMap("expiresAt")
        public String expiresAt;

        /**
         * <p>The temporary direct upload information for the current file, including the address, request method, request headers, and commit credentials.</p>
         */
        @NameInMap("staging")
        public CreateAgentFileUploadResponseBodyDataFilesStaging staging;

        /**
         * <p>The state of the current file upload session.</p>
         * 
         * <strong>example:</strong>
         * <p>STAGING</p>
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
         * <p>The upload session ID of a single file, which is used to submit, publish, or stop the upload.</p>
         * 
         * <strong>example:</strong>
         * <p>u1</p>
         */
        @NameInMap("uploadId")
        public String uploadId;

        public static CreateAgentFileUploadResponseBodyDataFiles build(java.util.Map<String, ?> map) throws Exception {
            CreateAgentFileUploadResponseBodyDataFiles self = new CreateAgentFileUploadResponseBodyDataFiles();
            return TeaModel.build(map, self);
        }

        public CreateAgentFileUploadResponseBodyDataFiles setClientFileId(String clientFileId) {
            this.clientFileId = clientFileId;
            return this;
        }
        public String getClientFileId() {
            return this.clientFileId;
        }

        public CreateAgentFileUploadResponseBodyDataFiles setExpiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }
        public String getExpiresAt() {
            return this.expiresAt;
        }

        public CreateAgentFileUploadResponseBodyDataFiles setStaging(CreateAgentFileUploadResponseBodyDataFilesStaging staging) {
            this.staging = staging;
            return this;
        }
        public CreateAgentFileUploadResponseBodyDataFilesStaging getStaging() {
            return this.staging;
        }

        public CreateAgentFileUploadResponseBodyDataFiles setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public CreateAgentFileUploadResponseBodyDataFiles setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public CreateAgentFileUploadResponseBodyDataFiles setUploadId(String uploadId) {
            this.uploadId = uploadId;
            return this;
        }
        public String getUploadId() {
            return this.uploadId;
        }

    }

    public static class CreateAgentFileUploadResponseBodyData extends TeaModel {
        /**
         * <p>The upload sessions returned for each file, corresponding to the clientFileId in the request.</p>
         */
        @NameInMap("files")
        public java.util.List<CreateAgentFileUploadResponseBodyDataFiles> files;

        public static CreateAgentFileUploadResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateAgentFileUploadResponseBodyData self = new CreateAgentFileUploadResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateAgentFileUploadResponseBodyData setFiles(java.util.List<CreateAgentFileUploadResponseBodyDataFiles> files) {
            this.files = files;
            return this;
        }
        public java.util.List<CreateAgentFileUploadResponseBodyDataFiles> getFiles() {
            return this.files;
        }

    }

}

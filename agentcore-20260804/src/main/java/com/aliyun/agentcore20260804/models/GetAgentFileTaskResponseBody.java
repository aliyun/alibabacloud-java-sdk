// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetAgentFileTaskResponseBody extends TeaModel {
    /**
     * <p>The business result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The business result of querying the agent file task.</p>
     */
    @NameInMap("data")
    public GetAgentFileTaskResponseBodyData data;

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
     * <p>Indicates whether the call was successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static GetAgentFileTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetAgentFileTaskResponseBody self = new GetAgentFileTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public GetAgentFileTaskResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public GetAgentFileTaskResponseBody setData(GetAgentFileTaskResponseBodyData data) {
        this.data = data;
        return this;
    }
    public GetAgentFileTaskResponseBodyData getData() {
        return this.data;
    }

    public GetAgentFileTaskResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public GetAgentFileTaskResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public GetAgentFileTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetAgentFileTaskResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class GetAgentFileTaskResponseBodyDataDownload extends TeaModel {
        /**
         * <p>The expiration time of the session or temporary URL, in RFC 3339 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-30T02:30:00Z</p>
         */
        @NameInMap("expiresAt")
        public String expiresAt;

        /**
         * <p>The recommended file name for downloading.</p>
         * 
         * <strong>example:</strong>
         * <p>notes.txt</p>
         */
        @NameInMap("name")
        public String name;

        /**
         * <p>The size of the file, in bytes.</p>
         * 
         * <strong>example:</strong>
         * <p>256</p>
         */
        @NameInMap("sizeBytes")
        public Long sizeBytes;

        /**
         * <p>The short-term download URL of the file or archive.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://files.example.invalid/d/f1">https://files.example.invalid/d/f1</a></p>
         */
        @NameInMap("url")
        public String url;

        public static GetAgentFileTaskResponseBodyDataDownload build(java.util.Map<String, ?> map) throws Exception {
            GetAgentFileTaskResponseBodyDataDownload self = new GetAgentFileTaskResponseBodyDataDownload();
            return TeaModel.build(map, self);
        }

        public GetAgentFileTaskResponseBodyDataDownload setExpiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }
        public String getExpiresAt() {
            return this.expiresAt;
        }

        public GetAgentFileTaskResponseBodyDataDownload setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public GetAgentFileTaskResponseBodyDataDownload setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        public GetAgentFileTaskResponseBodyDataDownload setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class GetAgentFileTaskResponseBodyDataResults extends TeaModel {
        /**
         * <p>The business error code returned when the deletion of the item fails.</p>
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
         * <p>The path of the item in the selected file space. Directory paths end with a forward slash (/).</p>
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

        public static GetAgentFileTaskResponseBodyDataResults build(java.util.Map<String, ?> map) throws Exception {
            GetAgentFileTaskResponseBodyDataResults self = new GetAgentFileTaskResponseBodyDataResults();
            return TeaModel.build(map, self);
        }

        public GetAgentFileTaskResponseBodyDataResults setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public GetAgentFileTaskResponseBodyDataResults setFailedPaths(java.util.List<String> failedPaths) {
            this.failedPaths = failedPaths;
            return this;
        }
        public java.util.List<String> getFailedPaths() {
            return this.failedPaths;
        }

        public GetAgentFileTaskResponseBodyDataResults setPath(String path) {
            this.path = path;
            return this;
        }
        public String getPath() {
            return this.path;
        }

        public GetAgentFileTaskResponseBodyDataResults setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

    public static class GetAgentFileTaskResponseBodyData extends TeaModel {
        /**
         * <p>The information about the downloadable file or archive, including the temporary URL, file name, size, and expiration time.</p>
         */
        @NameInMap("download")
        public GetAgentFileTaskResponseBodyDataDownload download;

        /**
         * <p>The business error code returned when the task fails.</p>
         * 
         * <strong>example:</strong>
         * <p>ACCESS_DENIED</p>
         */
        @NameInMap("errorCode")
        public String errorCode;

        /**
         * <p>The number of bytes published to the destination space. This parameter is empty when the progress is unknown.</p>
         * 
         * <strong>example:</strong>
         * <p>128</p>
         */
        @NameInMap("publishedBytes")
        public Long publishedBytes;

        /**
         * <p>The list of deletion results returned for the selected items.</p>
         */
        @NameInMap("results")
        public java.util.List<GetAgentFileTaskResponseBodyDataResults> results;

        /**
         * <p>The execution status of the current task.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLISHING</p>
         */
        @NameInMap("state")
        public String state;

        /**
         * <p>The ID of the asynchronous task. Call GetAgentFileTask in the same file space to query the progress and results.</p>
         * 
         * <strong>example:</strong>
         * <p>tu1</p>
         */
        @NameInMap("taskId")
        public String taskId;

        /**
         * <p>The task type, which is used to distinguish between file upload, archive download, and recursive deletion.</p>
         * 
         * <strong>example:</strong>
         * <p>UPLOAD</p>
         */
        @NameInMap("taskType")
        public String taskType;

        /**
         * <p>The total number of bytes of the files in the upload task.</p>
         * 
         * <strong>example:</strong>
         * <p>256</p>
         */
        @NameInMap("totalBytes")
        public Long totalBytes;

        /**
         * <p>The upload session ID of a single file, which is used to commit and publish or stop the upload.</p>
         * 
         * <strong>example:</strong>
         * <p>u1</p>
         */
        @NameInMap("uploadId")
        public String uploadId;

        public static GetAgentFileTaskResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            GetAgentFileTaskResponseBodyData self = new GetAgentFileTaskResponseBodyData();
            return TeaModel.build(map, self);
        }

        public GetAgentFileTaskResponseBodyData setDownload(GetAgentFileTaskResponseBodyDataDownload download) {
            this.download = download;
            return this;
        }
        public GetAgentFileTaskResponseBodyDataDownload getDownload() {
            return this.download;
        }

        public GetAgentFileTaskResponseBodyData setErrorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }
        public String getErrorCode() {
            return this.errorCode;
        }

        public GetAgentFileTaskResponseBodyData setPublishedBytes(Long publishedBytes) {
            this.publishedBytes = publishedBytes;
            return this;
        }
        public Long getPublishedBytes() {
            return this.publishedBytes;
        }

        public GetAgentFileTaskResponseBodyData setResults(java.util.List<GetAgentFileTaskResponseBodyDataResults> results) {
            this.results = results;
            return this;
        }
        public java.util.List<GetAgentFileTaskResponseBodyDataResults> getResults() {
            return this.results;
        }

        public GetAgentFileTaskResponseBodyData setState(String state) {
            this.state = state;
            return this;
        }
        public String getState() {
            return this.state;
        }

        public GetAgentFileTaskResponseBodyData setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

        public GetAgentFileTaskResponseBodyData setTaskType(String taskType) {
            this.taskType = taskType;
            return this;
        }
        public String getTaskType() {
            return this.taskType;
        }

        public GetAgentFileTaskResponseBodyData setTotalBytes(Long totalBytes) {
            this.totalBytes = totalBytes;
            return this;
        }
        public Long getTotalBytes() {
            return this.totalBytes;
        }

        public GetAgentFileTaskResponseBodyData setUploadId(String uploadId) {
            this.uploadId = uploadId;
            return this;
        }
        public String getUploadId() {
            return this.uploadId;
        }

    }

}

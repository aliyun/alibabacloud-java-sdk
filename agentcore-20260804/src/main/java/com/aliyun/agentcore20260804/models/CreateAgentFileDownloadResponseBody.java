// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CreateAgentFileDownloadResponseBody extends TeaModel {
    /**
     * <p>The business result code.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The business result of the agent file download request.</p>
     */
    @NameInMap("data")
    public CreateAgentFileDownloadResponseBodyData data;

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

    public static CreateAgentFileDownloadResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateAgentFileDownloadResponseBody self = new CreateAgentFileDownloadResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateAgentFileDownloadResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public CreateAgentFileDownloadResponseBody setData(CreateAgentFileDownloadResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateAgentFileDownloadResponseBodyData getData() {
        return this.data;
    }

    public CreateAgentFileDownloadResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public CreateAgentFileDownloadResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public CreateAgentFileDownloadResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateAgentFileDownloadResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateAgentFileDownloadResponseBodyDataDownload extends TeaModel {
        /**
         * <p>The expiration time of the session or temporary URL, in RFC 3339 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-30T02:30:00Z</p>
         */
        @NameInMap("expiresAt")
        public String expiresAt;

        /**
         * <p>The recommended file name for the download.</p>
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

        public static CreateAgentFileDownloadResponseBodyDataDownload build(java.util.Map<String, ?> map) throws Exception {
            CreateAgentFileDownloadResponseBodyDataDownload self = new CreateAgentFileDownloadResponseBodyDataDownload();
            return TeaModel.build(map, self);
        }

        public CreateAgentFileDownloadResponseBodyDataDownload setExpiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }
        public String getExpiresAt() {
            return this.expiresAt;
        }

        public CreateAgentFileDownloadResponseBodyDataDownload setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateAgentFileDownloadResponseBodyDataDownload setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        public CreateAgentFileDownloadResponseBodyDataDownload setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

    public static class CreateAgentFileDownloadResponseBodyData extends TeaModel {
        /**
         * <p>The information about the downloadable file or archive, including the temporary URL, file name, size, and expiration time.</p>
         */
        @NameInMap("download")
        public CreateAgentFileDownloadResponseBodyDataDownload download;

        /**
         * <p>The download mode. DIRECT indicates that the download URL is returned directly for a single file. TASK indicates that an archive task is returned for packaged downloads.</p>
         * 
         * <strong>example:</strong>
         * <p>DIRECT</p>
         */
        @NameInMap("mode")
        public String mode;

        /**
         * <p>The ID of the asynchronous task. You can call the GetAgentFileTask operation in the same file space to query the progress and result.</p>
         * 
         * <strong>example:</strong>
         * <p>ta1</p>
         */
        @NameInMap("taskId")
        public String taskId;

        public static CreateAgentFileDownloadResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateAgentFileDownloadResponseBodyData self = new CreateAgentFileDownloadResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateAgentFileDownloadResponseBodyData setDownload(CreateAgentFileDownloadResponseBodyDataDownload download) {
            this.download = download;
            return this;
        }
        public CreateAgentFileDownloadResponseBodyDataDownload getDownload() {
            return this.download;
        }

        public CreateAgentFileDownloadResponseBodyData setMode(String mode) {
            this.mode = mode;
            return this;
        }
        public String getMode() {
            return this.mode;
        }

        public CreateAgentFileDownloadResponseBodyData setTaskId(String taskId) {
            this.taskId = taskId;
            return this;
        }
        public String getTaskId() {
            return this.taskId;
        }

    }

}

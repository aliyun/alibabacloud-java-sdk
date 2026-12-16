// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class DownloadProtectedOriginalResponseBody extends TeaModel {
    /**
     * <p>The business status code. SUCCESS is returned if the request succeeds, and the corresponding error code is returned if the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The bytes unsealed after the current authentication. The original file response must not be cached.</p>
     */
    @NameInMap("data")
    public DownloadProtectedOriginalResponseBodyData data;

    /**
     * <p>The HTTP status code returned for the request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The processing result of the request. If the request fails, you can check the cause by using the code.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The unique identifier of the request. Provide this ID when you troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A4B61D85-7B55-4CE2-A1AC-117D60F34026</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static DownloadProtectedOriginalResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DownloadProtectedOriginalResponseBody self = new DownloadProtectedOriginalResponseBody();
        return TeaModel.build(map, self);
    }

    public DownloadProtectedOriginalResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DownloadProtectedOriginalResponseBody setData(DownloadProtectedOriginalResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DownloadProtectedOriginalResponseBodyData getData() {
        return this.data;
    }

    public DownloadProtectedOriginalResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public DownloadProtectedOriginalResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DownloadProtectedOriginalResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DownloadProtectedOriginalResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DownloadProtectedOriginalResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the asset read in the current request.</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        @NameInMap("assetId")
        public String assetId;

        /**
         * <p>The standard Base64 encoding of the raw bytes of the original file.</p>
         * 
         * <strong>example:</strong>
         * <p>dGVzdA==</p>
         */
        @NameInMap("contentBase64")
        public String contentBase64;

        /**
         * <p>The file name to be used by the caller when saving the file.</p>
         * 
         * <strong>example:</strong>
         * <p>guide.txt</p>
         */
        @NameInMap("fileName")
        public String fileName;

        public static DownloadProtectedOriginalResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DownloadProtectedOriginalResponseBodyData self = new DownloadProtectedOriginalResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DownloadProtectedOriginalResponseBodyData setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public DownloadProtectedOriginalResponseBodyData setContentBase64(String contentBase64) {
            this.contentBase64 = contentBase64;
            return this;
        }
        public String getContentBase64() {
            return this.contentBase64;
        }

        public DownloadProtectedOriginalResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

    }

}

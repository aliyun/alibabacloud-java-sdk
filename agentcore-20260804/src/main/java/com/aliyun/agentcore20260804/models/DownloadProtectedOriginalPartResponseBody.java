// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class DownloadProtectedOriginalPartResponseBody extends TeaModel {
    /**
     * <p>Returns SUCCESS if the request succeeds, or the corresponding error code if the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The bytes unsealed after the current authentication. Do not cache responses for original files.</p>
     */
    @NameInMap("data")
    public DownloadProtectedOriginalPartResponseBodyData data;

    /**
     * <p>The HTTP status code returned for the request.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The processing result of the request. If the request fails, you can check the cause based on the code.</p>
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

    public static DownloadProtectedOriginalPartResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DownloadProtectedOriginalPartResponseBody self = new DownloadProtectedOriginalPartResponseBody();
        return TeaModel.build(map, self);
    }

    public DownloadProtectedOriginalPartResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public DownloadProtectedOriginalPartResponseBody setData(DownloadProtectedOriginalPartResponseBodyData data) {
        this.data = data;
        return this;
    }
    public DownloadProtectedOriginalPartResponseBodyData getData() {
        return this.data;
    }

    public DownloadProtectedOriginalPartResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public DownloadProtectedOriginalPartResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public DownloadProtectedOriginalPartResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DownloadProtectedOriginalPartResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class DownloadProtectedOriginalPartResponseBodyData extends TeaModel {
        /**
         * <p>The ID of the asset read in this request.</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        @NameInMap("assetId")
        public String assetId;

        /**
         * <p>The standard Base64 encoding of the original bytes of the current part.</p>
         * 
         * <strong>example:</strong>
         * <p>dGVzdA==</p>
         */
        @NameInMap("contentBase64")
        public String contentBase64;

        /**
         * <p>The file name used by the caller when saving the file.</p>
         * 
         * <strong>example:</strong>
         * <p>guide.txt</p>
         */
        @NameInMap("fileName")
        public String fileName;

        /**
         * <p>The SHA-256 hash of the original bytes of the complete file, represented as a 64-character lowercase hexadecimal string.</p>
         * 
         * <strong>example:</strong>
         * <p>9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08</p>
         */
        @NameInMap("fileSha256")
        public String fileSha256;

        /**
         * <p>The total number of bytes after decoding. Valid values: 1 to 52428800.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("fileSize")
        public Long fileSize;

        /**
         * <p>The total number of parts calculated based on 4 MiB per part. The last part can be smaller.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("partCount")
        public Integer partCount;

        /**
         * <p>The sequence number of the part. Valid values: 1 to 13.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("partNumber")
        public Integer partNumber;

        /**
         * <p>The SHA-256 hash of the original bytes of the current part, represented as a 64-character lowercase hexadecimal string.</p>
         * 
         * <strong>example:</strong>
         * <p>9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08</p>
         */
        @NameInMap("partSha256")
        public String partSha256;

        public static DownloadProtectedOriginalPartResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            DownloadProtectedOriginalPartResponseBodyData self = new DownloadProtectedOriginalPartResponseBodyData();
            return TeaModel.build(map, self);
        }

        public DownloadProtectedOriginalPartResponseBodyData setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public DownloadProtectedOriginalPartResponseBodyData setContentBase64(String contentBase64) {
            this.contentBase64 = contentBase64;
            return this;
        }
        public String getContentBase64() {
            return this.contentBase64;
        }

        public DownloadProtectedOriginalPartResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public DownloadProtectedOriginalPartResponseBodyData setFileSha256(String fileSha256) {
            this.fileSha256 = fileSha256;
            return this;
        }
        public String getFileSha256() {
            return this.fileSha256;
        }

        public DownloadProtectedOriginalPartResponseBodyData setFileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }
        public Long getFileSize() {
            return this.fileSize;
        }

        public DownloadProtectedOriginalPartResponseBodyData setPartCount(Integer partCount) {
            this.partCount = partCount;
            return this;
        }
        public Integer getPartCount() {
            return this.partCount;
        }

        public DownloadProtectedOriginalPartResponseBodyData setPartNumber(Integer partNumber) {
            this.partNumber = partNumber;
            return this;
        }
        public Integer getPartNumber() {
            return this.partNumber;
        }

        public DownloadProtectedOriginalPartResponseBodyData setPartSha256(String partSha256) {
            this.partSha256 = partSha256;
            return this;
        }
        public String getPartSha256() {
            return this.partSha256;
        }

    }

}

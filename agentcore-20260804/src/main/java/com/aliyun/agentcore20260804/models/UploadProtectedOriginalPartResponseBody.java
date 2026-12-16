// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UploadProtectedOriginalPartResponseBody extends TeaModel {
    /**
     * <p>The business status code. Returns SUCCESS if the request succeeds, or the corresponding error code if the request fails.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>Confirms only that the current part is saved. Submit the original file after all parts are uploaded.</p>
     */
    @NameInMap("data")
    public UploadProtectedOriginalPartResponseBodyData data;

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
     * <p>Indicates whether the request is successful. A value of true indicates that the current part is saved. After all parts are uploaded, call CompleteProtectedOriginalUpload to merge the original file.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static UploadProtectedOriginalPartResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UploadProtectedOriginalPartResponseBody self = new UploadProtectedOriginalPartResponseBody();
        return TeaModel.build(map, self);
    }

    public UploadProtectedOriginalPartResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public UploadProtectedOriginalPartResponseBody setData(UploadProtectedOriginalPartResponseBodyData data) {
        this.data = data;
        return this;
    }
    public UploadProtectedOriginalPartResponseBodyData getData() {
        return this.data;
    }

    public UploadProtectedOriginalPartResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public UploadProtectedOriginalPartResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public UploadProtectedOriginalPartResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UploadProtectedOriginalPartResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class UploadProtectedOriginalPartResponseBodyData extends TeaModel {
        /**
         * <p>The SHA-256 hash of the raw bytes of the complete file, represented as a 64-character lowercase hexadecimal string.</p>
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
         * <p>The total number of parts calculated based on a size of 4 MiB per part. The last part can be smaller.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("partCount")
        public Integer partCount;

        /**
         * <p>The sequence number of the part, starting from 1. A maximum of 13 parts are supported.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("partNumber")
        public Integer partNumber;

        /**
         * <p>The SHA-256 hash of the raw bytes of the current part, represented as a 64-character lowercase hexadecimal string.</p>
         * 
         * <strong>example:</strong>
         * <p>9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08</p>
         */
        @NameInMap("partSha256")
        public String partSha256;

        public static UploadProtectedOriginalPartResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            UploadProtectedOriginalPartResponseBodyData self = new UploadProtectedOriginalPartResponseBodyData();
            return TeaModel.build(map, self);
        }

        public UploadProtectedOriginalPartResponseBodyData setFileSha256(String fileSha256) {
            this.fileSha256 = fileSha256;
            return this;
        }
        public String getFileSha256() {
            return this.fileSha256;
        }

        public UploadProtectedOriginalPartResponseBodyData setFileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }
        public Long getFileSize() {
            return this.fileSize;
        }

        public UploadProtectedOriginalPartResponseBodyData setPartCount(Integer partCount) {
            this.partCount = partCount;
            return this;
        }
        public Integer getPartCount() {
            return this.partCount;
        }

        public UploadProtectedOriginalPartResponseBodyData setPartNumber(Integer partNumber) {
            this.partNumber = partNumber;
            return this;
        }
        public Integer getPartNumber() {
            return this.partNumber;
        }

        public UploadProtectedOriginalPartResponseBodyData setPartSha256(String partSha256) {
            this.partSha256 = partSha256;
            return this;
        }
        public String getPartSha256() {
            return this.partSha256;
        }

    }

}

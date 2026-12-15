// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UploadProtectedOriginalPartResponseBody extends TeaModel {
    /**
     * <p>请求成功时返回 SUCCESS，失败时返回对应的错误码。</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>只确认本片已保存。全部分片上传后再提交原件。</p>
     */
    @NameInMap("data")
    public UploadProtectedOriginalPartResponseBodyData data;

    /**
     * <p>本次请求返回的 HTTP 状态码。</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>请求的处理结果。请求失败时，可结合 code 查看原因。</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>本次请求的唯一标识。排查问题时，请提供此 ID。</p>
     * 
     * <strong>example:</strong>
     * <p>A4B61D85-7B55-4CE2-A1AC-117D60F34026</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>返回 true 表示当前分片已保存。全部分片上传成功后，请调用 CompleteProtectedOriginalUpload 合并原件。</p>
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
         * <p>完整文件原始字节的 SHA-256，64 位小写十六进制。</p>
         * 
         * <strong>example:</strong>
         * <p>9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08</p>
         */
        @NameInMap("fileSha256")
        public String fileSha256;

        /**
         * <p>解码后的总字节数，范围为 1 至 52428800。</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("fileSize")
        public Long fileSize;

        /**
         * <p>按 4 MiB 计算，末片可以更小。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("partCount")
        public Integer partCount;

        /**
         * <p>从 1 开始，最多 13 片。</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("partNumber")
        public Integer partNumber;

        /**
         * <p>本片原始字节的 SHA-256，64 位小写十六进制。</p>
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

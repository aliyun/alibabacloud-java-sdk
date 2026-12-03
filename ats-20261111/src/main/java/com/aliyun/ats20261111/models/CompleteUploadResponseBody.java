// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class CompleteUploadResponseBody extends TeaModel {
    /**
     * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
     */
    @NameInMap("Data")
    public CompleteUploadResponseBodyData data;

    /**
     * <p>请求的唯一标识，可用于定位本次调用。</p>
     * 
     * <strong>example:</strong>
     * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CompleteUploadResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CompleteUploadResponseBody self = new CompleteUploadResponseBody();
        return TeaModel.build(map, self);
    }

    public CompleteUploadResponseBody setData(CompleteUploadResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CompleteUploadResponseBodyData getData() {
        return this.data;
    }

    public CompleteUploadResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CompleteUploadResponseBodyDataError extends TeaModel {
        /**
         * <p>代码。</p>
         * 
         * <strong>example:</strong>
         * <p>ResourceNotFound</p>
         */
        @NameInMap("Code")
        public String code;

        /**
         * <p>消息。</p>
         * 
         * <strong>example:</strong>
         * <p>登录用例已完成</p>
         */
        @NameInMap("Message")
        public String message;

        public static CompleteUploadResponseBodyDataError build(java.util.Map<String, ?> map) throws Exception {
            CompleteUploadResponseBodyDataError self = new CompleteUploadResponseBodyDataError();
            return TeaModel.build(map, self);
        }

        public CompleteUploadResponseBodyDataError setCode(String code) {
            this.code = code;
            return this;
        }
        public String getCode() {
            return this.code;
        }

        public CompleteUploadResponseBodyDataError setMessage(String message) {
            this.message = message;
            return this;
        }
        public String getMessage() {
            return this.message;
        }

    }

    public static class CompleteUploadResponseBodyDataMaterialRef extends TeaModel {
        /**
         * <p>文件内容的 SHA-256 摘要，使用十六进制字符串表示。</p>
         * 
         * <strong>example:</strong>
         * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
         */
        @NameInMap("Sha256")
        public String sha256;

        /**
         * <p>内容大小，单位为字节。</p>
         * 
         * <strong>example:</strong>
         * <p>128</p>
         */
        @NameInMap("SizeBytes")
        public Long sizeBytes;

        /**
         * <p>上传 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>62911584-31ea-5300-a449-e1d87f2cb843</p>
         */
        @NameInMap("UploadId")
        public String uploadId;

        public static CompleteUploadResponseBodyDataMaterialRef build(java.util.Map<String, ?> map) throws Exception {
            CompleteUploadResponseBodyDataMaterialRef self = new CompleteUploadResponseBodyDataMaterialRef();
            return TeaModel.build(map, self);
        }

        public CompleteUploadResponseBodyDataMaterialRef setSha256(String sha256) {
            this.sha256 = sha256;
            return this;
        }
        public String getSha256() {
            return this.sha256;
        }

        public CompleteUploadResponseBodyDataMaterialRef setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        public CompleteUploadResponseBodyDataMaterialRef setUploadId(String uploadId) {
            this.uploadId = uploadId;
            return this;
        }
        public String getUploadId() {
            return this.uploadId;
        }

    }

    public static class CompleteUploadResponseBodyData extends TeaModel {
        /**
         * <p>实际文件大小，单位为字节。</p>
         * 
         * <strong>example:</strong>
         * <p>16</p>
         */
        @NameInMap("ActualSizeBytes")
        public Long actualSizeBytes;

        /**
         * <p>错误。</p>
         */
        @NameInMap("Error")
        public CompleteUploadResponseBodyDataError error;

        /**
         * <p>过期时刻，示例使用 ISO 8601 格式。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-12T00:00:00Z</p>
         */
        @NameInMap("ExpiresAt")
        public String expiresAt;

        /**
         * <p>文件名称。</p>
         * 
         * <strong>example:</strong>
         * <p>login.md</p>
         */
        @NameInMap("FileName")
        public String fileName;

        /**
         * <p>材料引用。</p>
         */
        @NameInMap("MaterialRef")
        public CompleteUploadResponseBodyDataMaterialRef materialRef;

        /**
         * <p>上传文件解析任务的状态。</p>
         * 
         * <strong>example:</strong>
         * <p>processing</p>
         */
        @NameInMap("ParseStatus")
        public String parseStatus;

        /**
         * <p>用途。</p>
         * 
         * <strong>example:</strong>
         * <p>CHAT_ATTACHMENT</p>
         */
        @NameInMap("Purpose")
        public String purpose;

        /**
         * <p>当前资源或操作的处理状态。</p>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>上传 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>62911584-31ea-5300-a449-e1d87f2cb843</p>
         */
        @NameInMap("UploadId")
        public String uploadId;

        /**
         * <p>服务端核验得到的文件 SHA-256 摘要。</p>
         * 
         * <strong>example:</strong>
         * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
         */
        @NameInMap("VerifiedSha256")
        public String verifiedSha256;

        public static CompleteUploadResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CompleteUploadResponseBodyData self = new CompleteUploadResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CompleteUploadResponseBodyData setActualSizeBytes(Long actualSizeBytes) {
            this.actualSizeBytes = actualSizeBytes;
            return this;
        }
        public Long getActualSizeBytes() {
            return this.actualSizeBytes;
        }

        public CompleteUploadResponseBodyData setError(CompleteUploadResponseBodyDataError error) {
            this.error = error;
            return this;
        }
        public CompleteUploadResponseBodyDataError getError() {
            return this.error;
        }

        public CompleteUploadResponseBodyData setExpiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }
        public String getExpiresAt() {
            return this.expiresAt;
        }

        public CompleteUploadResponseBodyData setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public CompleteUploadResponseBodyData setMaterialRef(CompleteUploadResponseBodyDataMaterialRef materialRef) {
            this.materialRef = materialRef;
            return this;
        }
        public CompleteUploadResponseBodyDataMaterialRef getMaterialRef() {
            return this.materialRef;
        }

        public CompleteUploadResponseBodyData setParseStatus(String parseStatus) {
            this.parseStatus = parseStatus;
            return this;
        }
        public String getParseStatus() {
            return this.parseStatus;
        }

        public CompleteUploadResponseBodyData setPurpose(String purpose) {
            this.purpose = purpose;
            return this;
        }
        public String getPurpose() {
            return this.purpose;
        }

        public CompleteUploadResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public CompleteUploadResponseBodyData setUploadId(String uploadId) {
            this.uploadId = uploadId;
            return this;
        }
        public String getUploadId() {
            return this.uploadId;
        }

        public CompleteUploadResponseBodyData setVerifiedSha256(String verifiedSha256) {
            this.verifiedSha256 = verifiedSha256;
            return this;
        }
        public String getVerifiedSha256() {
            return this.verifiedSha256;
        }

    }

}

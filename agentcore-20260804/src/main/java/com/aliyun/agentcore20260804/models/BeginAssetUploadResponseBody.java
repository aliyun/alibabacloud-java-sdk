// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class BeginAssetUploadResponseBody extends TeaModel {
    /**
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>返回 assetId、uploadId 和当前 status。仅有效的 UPLOADING 会话返回上传地址。携带 sourceETag 复用会话且状态为 PENDING、PROCESSING 或 COMPLETED 时，无需再次上传或确认。未携带 sourceETag、使用相同 clientToken 重试并收到 PENDING 时，请重试 CompleteAssetUpload。</p>
     */
    @NameInMap("data")
    public BeginAssetUploadResponseBodyData data;

    /**
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <strong>example:</strong>
     * <p>01A00000-0000-0000-0000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    @NameInMap("success")
    public Boolean success;

    public static BeginAssetUploadResponseBody build(java.util.Map<String, ?> map) throws Exception {
        BeginAssetUploadResponseBody self = new BeginAssetUploadResponseBody();
        return TeaModel.build(map, self);
    }

    public BeginAssetUploadResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public BeginAssetUploadResponseBody setData(BeginAssetUploadResponseBodyData data) {
        this.data = data;
        return this;
    }
    public BeginAssetUploadResponseBodyData getData() {
        return this.data;
    }

    public BeginAssetUploadResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public BeginAssetUploadResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public BeginAssetUploadResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public BeginAssetUploadResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class BeginAssetUploadResponseBodyData extends TeaModel {
        /**
         * <p>本次上传所属资产的稳定 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>asset-001</p>
         */
        @NameInMap("assetId")
        public String assetId;

        /**
         * <p>平台校验或推导后的原件 MIME 类型；返回上传签名时与 headers 中的 Content-Type 一致，上传必须原样携带。</p>
         * 
         * <strong>example:</strong>
         * <p>application/pdf</p>
         */
        @NameInMap("contentType")
        public String contentType;

        /**
         * <p>上传地址的过期时间，采用 ISO 8601 格式，时区为 UTC。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-27T02:15:00Z</p>
         */
        @NameInMap("expiresAt")
        public String expiresAt;

        /**
         * <p>PUT 上传时必须原样携带的请求头，包括 Content-Type。请勿修改或省略参与签名的请求头。</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Content-Type&quot;:&quot;application/pdf&quot;}</p>
         */
        @NameInMap("headers")
        public java.util.Map<String, String> headers;

        /**
         * <p>当前上传或处理状态。新建会话为 UPLOADING，复用会话时返回实际状态。</p>
         * 
         * <strong>example:</strong>
         * <p>UPLOADING</p>
         */
        @NameInMap("status")
        public String status;

        /**
         * <p>上传会话标识。PUT 成功后，调用 CompleteAssetUpload 时须原样传入。</p>
         * 
         * <strong>example:</strong>
         * <p>upload-001</p>
         */
        @NameInMap("uploadId")
        public String uploadId;

        /**
         * <p>临时 PUT 上传地址，仅在上传会话有效且状态为 UPLOADING 时返回。请勿记录签名地址。</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/tenants/1234567890123456/workspaces/ws-001/kb/kb-001/assets/asset-001/original/upload-001/source?signature=REDACTED">https://example.com/tenants/1234567890123456/workspaces/ws-001/kb/kb-001/assets/asset-001/original/upload-001/source?signature=REDACTED</a></p>
         */
        @NameInMap("uploadUrl")
        public String uploadUrl;

        public static BeginAssetUploadResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            BeginAssetUploadResponseBodyData self = new BeginAssetUploadResponseBodyData();
            return TeaModel.build(map, self);
        }

        public BeginAssetUploadResponseBodyData setAssetId(String assetId) {
            this.assetId = assetId;
            return this;
        }
        public String getAssetId() {
            return this.assetId;
        }

        public BeginAssetUploadResponseBodyData setContentType(String contentType) {
            this.contentType = contentType;
            return this;
        }
        public String getContentType() {
            return this.contentType;
        }

        public BeginAssetUploadResponseBodyData setExpiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }
        public String getExpiresAt() {
            return this.expiresAt;
        }

        public BeginAssetUploadResponseBodyData setHeaders(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        public BeginAssetUploadResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public BeginAssetUploadResponseBodyData setUploadId(String uploadId) {
            this.uploadId = uploadId;
            return this;
        }
        public String getUploadId() {
            return this.uploadId;
        }

        public BeginAssetUploadResponseBodyData setUploadUrl(String uploadUrl) {
            this.uploadUrl = uploadUrl;
            return this;
        }
        public String getUploadUrl() {
            return this.uploadUrl;
        }

    }

}

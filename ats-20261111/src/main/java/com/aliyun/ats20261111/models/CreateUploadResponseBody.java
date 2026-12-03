// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class CreateUploadResponseBody extends TeaModel {
    /**
     * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
     */
    @NameInMap("Data")
    public CreateUploadResponseBodyData data;

    /**
     * <p>请求的唯一标识，可用于定位本次调用。</p>
     * 
     * <strong>example:</strong>
     * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateUploadResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateUploadResponseBody self = new CreateUploadResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateUploadResponseBody setData(CreateUploadResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateUploadResponseBodyData getData() {
        return this.data;
    }

    public CreateUploadResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CreateUploadResponseBodyData extends TeaModel {
        /**
         * <p>客户端期望的文件 SHA-256 摘要，用于上传校验。</p>
         * 
         * <strong>example:</strong>
         * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
         */
        @NameInMap("ExpectedSha256")
        public String expectedSha256;

        /**
         * <p>过期时刻，示例使用 ISO 8601 格式。</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-12T00:00:00Z</p>
         */
        @NameInMap("ExpiresAt")
        public String expiresAt;

        /**
         * <p>表单字段。</p>
         */
        @NameInMap("FormFields")
        public java.util.Map<String, String> formFields;

        /**
         * <p>业务响应的 HTTP 头，例如 Content-Type。</p>
         */
        @NameInMap("Headers")
        public java.util.Map<String, String> headers;

        /**
         * <p>方式。</p>
         * 
         * <strong>example:</strong>
         * <p>PUT</p>
         */
        @NameInMap("Method")
        public String method;

        /**
         * <p>用途。</p>
         * 
         * <strong>example:</strong>
         * <p>CHAT_ATTACHMENT</p>
         */
        @NameInMap("Purpose")
        public String purpose;

        /**
         * <p>上传授权要求的文件大小，单位为字节。</p>
         * 
         * <strong>example:</strong>
         * <p>128</p>
         */
        @NameInMap("RequiredSizeBytes")
        public Long requiredSizeBytes;

        /**
         * <p>上传 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>62911584-31ea-5300-a449-e1d87f2cb843</p>
         */
        @NameInMap("UploadId")
        public String uploadId;

        /**
         * <p>访问资源的 URL。</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/artifacts/report.json">https://example.com/artifacts/report.json</a></p>
         */
        @NameInMap("Url")
        public String url;

        public static CreateUploadResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateUploadResponseBodyData self = new CreateUploadResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateUploadResponseBodyData setExpectedSha256(String expectedSha256) {
            this.expectedSha256 = expectedSha256;
            return this;
        }
        public String getExpectedSha256() {
            return this.expectedSha256;
        }

        public CreateUploadResponseBodyData setExpiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }
        public String getExpiresAt() {
            return this.expiresAt;
        }

        public CreateUploadResponseBodyData setFormFields(java.util.Map<String, String> formFields) {
            this.formFields = formFields;
            return this;
        }
        public java.util.Map<String, String> getFormFields() {
            return this.formFields;
        }

        public CreateUploadResponseBodyData setHeaders(java.util.Map<String, String> headers) {
            this.headers = headers;
            return this;
        }
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        public CreateUploadResponseBodyData setMethod(String method) {
            this.method = method;
            return this;
        }
        public String getMethod() {
            return this.method;
        }

        public CreateUploadResponseBodyData setPurpose(String purpose) {
            this.purpose = purpose;
            return this;
        }
        public String getPurpose() {
            return this.purpose;
        }

        public CreateUploadResponseBodyData setRequiredSizeBytes(Long requiredSizeBytes) {
            this.requiredSizeBytes = requiredSizeBytes;
            return this;
        }
        public Long getRequiredSizeBytes() {
            return this.requiredSizeBytes;
        }

        public CreateUploadResponseBodyData setUploadId(String uploadId) {
            this.uploadId = uploadId;
            return this;
        }
        public String getUploadId() {
            return this.uploadId;
        }

        public CreateUploadResponseBodyData setUrl(String url) {
            this.url = url;
            return this;
        }
        public String getUrl() {
            return this.url;
        }

    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.openagent20260801.models;

import com.aliyun.tea.*;

public class CreateAttachmentsUploadTaskResponseBody extends TeaModel {
    /**
     * <p>The session attachment upload task and direct upload credential information.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("data")
    public CreateAttachmentsUploadTaskResponseBodyData data;

    /**
     * <p>The request ID, which is used to locate and troubleshoot issues.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. A value of true indicates success.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("success")
    public Boolean success;

    public static CreateAttachmentsUploadTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateAttachmentsUploadTaskResponseBody self = new CreateAttachmentsUploadTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateAttachmentsUploadTaskResponseBody setData(CreateAttachmentsUploadTaskResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateAttachmentsUploadTaskResponseBodyData getData() {
        return this.data;
    }

    public CreateAttachmentsUploadTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateAttachmentsUploadTaskResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public static class CreateAttachmentsUploadTaskResponseBodyData extends TeaModel {
        /**
         * <p>The expiration time of the credential or download URL, in ISO 8601 format (UTC).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-01-01T00:15:00Z</p>
         */
        @NameInMap("expiresAt")
        public String expiresAt;

        /**
         * <p>The ID of the attachment file, returned by the upload task creation API.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>att_12345678</p>
         */
        @NameInMap("fileId")
        public String fileId;

        /**
         * <p>The set of signature fields required for direct form-based upload. When uploading the file, you must submit all key-value pairs as form fields exactly as they are.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;key&quot;:&quot;source/att_12345678.md&quot;,&quot;policy&quot;:&quot;eyJleHBpcmF0aW9uIjoiMjAyNi0wMS0wMVQwMDoxNTowMFoifQ==&quot;,&quot;x-oss-signature-version&quot;:&quot;OSS4-HMAC-SHA256&quot;}</p>
         */
        @NameInMap("formFields")
        public java.util.Map<String, String> formFields;

        /**
         * <p>The destination HTTPS URL for direct form-based upload of the file (HTTP POST multipart/form-data).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com">https://example-bucket.oss-cn-hangzhou.aliyuncs.com</a></p>
         */
        @NameInMap("uploadUrl")
        public String uploadUrl;

        /**
         * <p>The relative path of the file in the session workspace. This path is consistent with the workspacePath returned when the upload task is created.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>source/att_12345678.md</p>
         */
        @NameInMap("workspacePath")
        public String workspacePath;

        public static CreateAttachmentsUploadTaskResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateAttachmentsUploadTaskResponseBodyData self = new CreateAttachmentsUploadTaskResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateAttachmentsUploadTaskResponseBodyData setExpiresAt(String expiresAt) {
            this.expiresAt = expiresAt;
            return this;
        }
        public String getExpiresAt() {
            return this.expiresAt;
        }

        public CreateAttachmentsUploadTaskResponseBodyData setFileId(String fileId) {
            this.fileId = fileId;
            return this;
        }
        public String getFileId() {
            return this.fileId;
        }

        public CreateAttachmentsUploadTaskResponseBodyData setFormFields(java.util.Map<String, String> formFields) {
            this.formFields = formFields;
            return this;
        }
        public java.util.Map<String, String> getFormFields() {
            return this.formFields;
        }

        public CreateAttachmentsUploadTaskResponseBodyData setUploadUrl(String uploadUrl) {
            this.uploadUrl = uploadUrl;
            return this;
        }
        public String getUploadUrl() {
            return this.uploadUrl;
        }

        public CreateAttachmentsUploadTaskResponseBodyData setWorkspacePath(String workspacePath) {
            this.workspacePath = workspacePath;
            return this;
        }
        public String getWorkspacePath() {
            return this.workspacePath;
        }

    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class CreateDashboardSourceUploadResponseBody extends TeaModel {
    /**
     * <p>The expiration time of the upload ticket and the signed form. The value is a UNIX timestamp in milliseconds. The ticket is valid for 15 minutes from the time of creation. If you submit a request after the ticket expires, the 410 SourceUpload.Expired error is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>1795166100000</p>
     */
    @NameInMap("ExpiresAt")
    public Long expiresAt;

    /**
     * <p>The key-value pairs of the signed fields required for form upload. When you submit the upload request, these fields must be placed before the file field. Keep them secure to prevent leakage.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;key&quot;:&quot;tmp-resource/0123456789abcdef0123456789abcdef/source.json&quot;,&quot;policy&quot;:&quot;eyJleHBpcmF0aW9uIjoiMjAyNi0xMS0yMFQwOToxNTowMFoifQ==&quot;,&quot;OSSAccessKeyId&quot;:&quot;STS.ExampleAccessKeyId&quot;,&quot;signature&quot;:&quot;exampleSignatureValue=&quot;,&quot;x-oss-security-token&quot;:&quot;exampleSecurityToken&quot;,&quot;x-oss-forbid-overwrite&quot;:&quot;true&quot;,&quot;Content-Type&quot;:&quot;application/json&quot;}</p>
     */
    @NameInMap("FormFields")
    public java.util.Map<String, String> formFields;

    /**
     * <p>The unique identity of the request. This ID is used for Tracing Analysis and troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The ID of the signed temporary upload ticket. After the upload is complete, pass this ID as is to the SourceUploadId parameter of CreateDashboard or UpdateDashboard.</p>
     * 
     * <strong>example:</strong>
     * <p>dsu_exampleUploadTicketPayload.0123456789abcdef0123456789abcdef0123456789a</p>
     */
    @NameInMap("UploadId")
    public String uploadId;

    /**
     * <p>The OSS URL that receives the multipart/form-data POST upload request.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://example-bucket.oss-cn-hangzhou.aliyuncs.com">https://example-bucket.oss-cn-hangzhou.aliyuncs.com</a></p>
     */
    @NameInMap("UploadUrl")
    public String uploadUrl;

    public static CreateDashboardSourceUploadResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateDashboardSourceUploadResponseBody self = new CreateDashboardSourceUploadResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateDashboardSourceUploadResponseBody setExpiresAt(Long expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }
    public Long getExpiresAt() {
        return this.expiresAt;
    }

    public CreateDashboardSourceUploadResponseBody setFormFields(java.util.Map<String, String> formFields) {
        this.formFields = formFields;
        return this;
    }
    public java.util.Map<String, String> getFormFields() {
        return this.formFields;
    }

    public CreateDashboardSourceUploadResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateDashboardSourceUploadResponseBody setUploadId(String uploadId) {
        this.uploadId = uploadId;
        return this;
    }
    public String getUploadId() {
        return this.uploadId;
    }

    public CreateDashboardSourceUploadResponseBody setUploadUrl(String uploadUrl) {
        this.uploadUrl = uploadUrl;
        return this;
    }
    public String getUploadUrl() {
        return this.uploadUrl;
    }

}

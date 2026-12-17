// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class CreateOssUploadResponseBody extends TeaModel {
    /**
     * <p>The temporary AccessKey ID for this upload.</p>
     * 
     * <strong>example:</strong>
     * <p>STS.ABC1****9XYZ</p>
     */
    @NameInMap("AccessKeyId")
    public String accessKeyId;

    /**
     * <p>The temporary AccessKey secret for this upload.</p>
     * 
     * <strong>example:</strong>
     * <p>a6Ft****s8Qp</p>
     */
    @NameInMap("AccessKeySecret")
    public String accessKeySecret;

    /**
     * <p>The destination bucket for this upload.</p>
     * 
     * <strong>example:</strong>
     * <p>creative-assets-7c82a9</p>
     */
    @NameInMap("Bucket")
    public String bucket;

    /**
     * <p>The destination OSS endpoint for this upload.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://oss-cn-shanghai.aliyuncs.com">https://oss-cn-shanghai.aliyuncs.com</a></p>
     */
    @NameInMap("Endpoint")
    public String endpoint;

    /**
     * <p>The expiration time of the temporary upload credential.</p>
     * 
     * <strong>example:</strong>
     * <p>2030-01-07T04:00:00Z</p>
     */
    @NameInMap("Expiration")
    public String expiration;

    /**
     * <p>The destination object key for this upload.</p>
     * 
     * <strong>example:</strong>
     * <p>assets/2030/01/07/08/image/d493ec9b612371f1b3e6bb9d5492a201.png</p>
     */
    @NameInMap("ObjectKey")
    public String objectKey;

    /**
     * <p>The temporary URL for preview. This value may be empty.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://cdn.example.com/assets/2030/01/07/08/image/d493ec9b612371f1b3e6bb9d5492a201.png">https://cdn.example.com/assets/2030/01/07/08/image/d493ec9b612371f1b3e6bb9d5492a201.png</a></p>
     */
    @NameInMap("PreviewUrl")
    public String previewUrl;

    /**
     * <p>The region associated with the temporary credentials. This value may be empty.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-shanghai</p>
     */
    @NameInMap("Region")
    public String region;

    /**
     * <p>The ID of the request.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>C7B3E87C-586C-5EB7-AEA8-5A5DFFD7F359</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The security token that is used together with the temporary access key.</p>
     * 
     * <strong>example:</strong>
     * <p>CAIS****9w==</p>
     */
    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>Indicates whether the request was successful. The value is true if the request is successful.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The ID of the upload record. You can use this ID to confirm the upload or reference the file.</p>
     * 
     * <strong>example:</strong>
     * <p>upl_5811457b1f3949239c7183159b67a2ec</p>
     */
    @NameInMap("UploadRecordId")
    public String uploadRecordId;

    public static CreateOssUploadResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateOssUploadResponseBody self = new CreateOssUploadResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateOssUploadResponseBody setAccessKeyId(String accessKeyId) {
        this.accessKeyId = accessKeyId;
        return this;
    }
    public String getAccessKeyId() {
        return this.accessKeyId;
    }

    public CreateOssUploadResponseBody setAccessKeySecret(String accessKeySecret) {
        this.accessKeySecret = accessKeySecret;
        return this;
    }
    public String getAccessKeySecret() {
        return this.accessKeySecret;
    }

    public CreateOssUploadResponseBody setBucket(String bucket) {
        this.bucket = bucket;
        return this;
    }
    public String getBucket() {
        return this.bucket;
    }

    public CreateOssUploadResponseBody setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }
    public String getEndpoint() {
        return this.endpoint;
    }

    public CreateOssUploadResponseBody setExpiration(String expiration) {
        this.expiration = expiration;
        return this;
    }
    public String getExpiration() {
        return this.expiration;
    }

    public CreateOssUploadResponseBody setObjectKey(String objectKey) {
        this.objectKey = objectKey;
        return this;
    }
    public String getObjectKey() {
        return this.objectKey;
    }

    public CreateOssUploadResponseBody setPreviewUrl(String previewUrl) {
        this.previewUrl = previewUrl;
        return this;
    }
    public String getPreviewUrl() {
        return this.previewUrl;
    }

    public CreateOssUploadResponseBody setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public CreateOssUploadResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateOssUploadResponseBody setSecurityToken(String securityToken) {
        this.securityToken = securityToken;
        return this;
    }
    public String getSecurityToken() {
        return this.securityToken;
    }

    public CreateOssUploadResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public CreateOssUploadResponseBody setUploadRecordId(String uploadRecordId) {
        this.uploadRecordId = uploadRecordId;
        return this;
    }
    public String getUploadRecordId() {
        return this.uploadRecordId;
    }

}

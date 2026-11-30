// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class CreateOssUploadResponseBody extends TeaModel {
    /**
     * <p>本次上传专用 STS 临时 AccessKeyId；不得记录到日志。</p>
     */
    @NameInMap("AccessKeyId")
    public String accessKeyId;

    /**
     * <p>本次上传专用 STS 临时密钥；不得持久化或记录到日志。</p>
     */
    @NameInMap("AccessKeySecret")
    public String accessKeySecret;

    /**
     * <p>本次上传目标 Bucket；调用方使用签发结果，不自行指定。</p>
     */
    @NameInMap("Bucket")
    public String bucket;

    /**
     * <p>本次上传目标 OSS Endpoint。</p>
     */
    @NameInMap("Endpoint")
    public String endpoint;

    /**
     * <p>临时上传凭证过期时间。</p>
     */
    @NameInMap("Expiration")
    public String expiration;

    /**
     * <p>本次上传目标对象键。</p>
     */
    @NameInMap("ObjectKey")
    public String objectKey;

    /**
     * <p>预览临时地址，可能为空。</p>
     */
    @NameInMap("PreviewUrl")
    public String previewUrl;

    /**
     * <p>临时凭证附带的区域，可能为空。</p>
     */
    @NameInMap("Region")
    public String region;

    /**
     * <p>本次请求标识。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>本次上传专用 STS SecurityToken。</p>
     */
    @NameInMap("SecurityToken")
    public String securityToken;

    /**
     * <p>POP 成功响应固定为 true；由 PopResponseAdvice 在 DTO 外补充。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>上传记录业务句柄；值是服务端返回的字符串，不是自增主键。</p>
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

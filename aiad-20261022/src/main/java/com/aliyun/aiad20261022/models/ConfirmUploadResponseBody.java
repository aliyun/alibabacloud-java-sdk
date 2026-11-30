// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class ConfirmUploadResponseBody extends TeaModel {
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
     * <p>文件大小，字节。</p>
     */
    @NameInMap("FileSize")
    public Long fileSize;

    /**
     * <p>媒资业务 ID。</p>
     */
    @NameInMap("MediaId")
    public String mediaId;

    /**
     * <p>本次上传目标对象键。</p>
     */
    @NameInMap("ObjectKey")
    public String objectKey;

    /**
     * <p>本次请求标识。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>状态；不同模块的枚举见状态说明。</p>
     */
    @NameInMap("Status")
    public String status;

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

    public static ConfirmUploadResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ConfirmUploadResponseBody self = new ConfirmUploadResponseBody();
        return TeaModel.build(map, self);
    }

    public ConfirmUploadResponseBody setBucket(String bucket) {
        this.bucket = bucket;
        return this;
    }
    public String getBucket() {
        return this.bucket;
    }

    public ConfirmUploadResponseBody setEndpoint(String endpoint) {
        this.endpoint = endpoint;
        return this;
    }
    public String getEndpoint() {
        return this.endpoint;
    }

    public ConfirmUploadResponseBody setFileSize(Long fileSize) {
        this.fileSize = fileSize;
        return this;
    }
    public Long getFileSize() {
        return this.fileSize;
    }

    public ConfirmUploadResponseBody setMediaId(String mediaId) {
        this.mediaId = mediaId;
        return this;
    }
    public String getMediaId() {
        return this.mediaId;
    }

    public ConfirmUploadResponseBody setObjectKey(String objectKey) {
        this.objectKey = objectKey;
        return this;
    }
    public String getObjectKey() {
        return this.objectKey;
    }

    public ConfirmUploadResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ConfirmUploadResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public ConfirmUploadResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ConfirmUploadResponseBody setUploadRecordId(String uploadRecordId) {
        this.uploadRecordId = uploadRecordId;
        return this;
    }
    public String getUploadRecordId() {
        return this.uploadRecordId;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class ConfirmUploadResponseBody extends TeaModel {
    /**
     * <p>The destination bucket for the current upload.</p>
     * 
     * <strong>example:</strong>
     * <p>creative-assets-7c82a9</p>
     */
    @NameInMap("Bucket")
    public String bucket;

    /**
     * <p>The destination OSS endpoint for the current upload.</p>
     * 
     * <strong>example:</strong>
     * <p><a href="https://oss-cn-shanghai.aliyuncs.com">https://oss-cn-shanghai.aliyuncs.com</a></p>
     */
    @NameInMap("Endpoint")
    public String endpoint;

    /**
     * <p>The file size, in bytes.</p>
     * 
     * <strong>example:</strong>
     * <p>245760</p>
     */
    @NameInMap("FileSize")
    public Long fileSize;

    /**
     * <p>The media asset business ID.</p>
     * 
     * <strong>example:</strong>
     * <p>d493ec9b612371f1b3e6bb9d5492a201</p>
     */
    @NameInMap("MediaId")
    public String mediaId;

    /**
     * <p>The destination object key for the current upload.</p>
     * 
     * <strong>example:</strong>
     * <p>assets/2030/01/07/08/image/d493ec9b612371f1b3e6bb9d5492a201.png</p>
     */
    @NameInMap("ObjectKey")
    public String objectKey;

    /**
     * <p>The ID of the request.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1F48455F-482B-5E6A-94DD-C633F3BB6629</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The current status.</p>
     * 
     * <strong>example:</strong>
     * <p>REGISTERED</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>Indicates whether the request is successful. A value of <code>true</code> indicates that the request is successful.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    /**
     * <p>The upload record ID, which can be used to confirm the upload or reference the file.</p>
     * 
     * <strong>example:</strong>
     * <p>upl_5811457b1f3949239c7183159b67a2ec</p>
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

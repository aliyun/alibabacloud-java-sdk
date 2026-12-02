// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CompleteAssetUploadRequest extends TeaModel {
    /**
     * <p>Explicitly specifies the upload session returned by BeginAssetUpload to prevent delayed confirmations from affecting subsequent uploads.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public CompleteAssetUploadRequestBody body;

    public static CompleteAssetUploadRequest build(java.util.Map<String, ?> map) throws Exception {
        CompleteAssetUploadRequest self = new CompleteAssetUploadRequest();
        return TeaModel.build(map, self);
    }

    public CompleteAssetUploadRequest setBody(CompleteAssetUploadRequestBody body) {
        this.body = body;
        return this;
    }
    public CompleteAssetUploadRequestBody getBody() {
        return this.body;
    }

    public static class CompleteAssetUploadRequestBody extends TeaModel {
        /**
         * <p>The uploadId returned by BeginAssetUpload. It must match the current upload session and the current upload target generation of the asset.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>upload-001</p>
         */
        @NameInMap("uploadId")
        public String uploadId;

        public static CompleteAssetUploadRequestBody build(java.util.Map<String, ?> map) throws Exception {
            CompleteAssetUploadRequestBody self = new CompleteAssetUploadRequestBody();
            return TeaModel.build(map, self);
        }

        public CompleteAssetUploadRequestBody setUploadId(String uploadId) {
            this.uploadId = uploadId;
            return this;
        }
        public String getUploadId() {
            return this.uploadId;
        }

    }

}

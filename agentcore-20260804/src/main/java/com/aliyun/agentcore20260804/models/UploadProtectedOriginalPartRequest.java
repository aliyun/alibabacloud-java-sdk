// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UploadProtectedOriginalPartRequest extends TeaModel {
    /**
     * <p>Each part is 4 MiB in size, except for the last part, which can be smaller than 4 MiB. Parts with the same asset ID and file checksum can be uploaded out of order and retried.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public UploadProtectedOriginalPartRequestBody body;

    public static UploadProtectedOriginalPartRequest build(java.util.Map<String, ?> map) throws Exception {
        UploadProtectedOriginalPartRequest self = new UploadProtectedOriginalPartRequest();
        return TeaModel.build(map, self);
    }

    public UploadProtectedOriginalPartRequest setBody(UploadProtectedOriginalPartRequestBody body) {
        this.body = body;
        return this;
    }
    public UploadProtectedOriginalPartRequestBody getBody() {
        return this.body;
    }

    public static class UploadProtectedOriginalPartRequestBody extends TeaModel {
        /**
         * <p>The standard Base64-encoded string of the raw bytes of the current part.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dGVzdA==</p>
         */
        @NameInMap("contentBase64")
        public String contentBase64;

        /**
         * <p>The SHA-256 hash of the raw bytes of the complete file, represented as a 64-character lowercase hexadecimal string.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08</p>
         */
        @NameInMap("fileSha256")
        public String fileSha256;

        /**
         * <p>The total number of bytes after decoding. Valid values: 1 to 52428800.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>4</p>
         */
        @NameInMap("fileSize")
        public Long fileSize;

        /**
         * <p>The sequence number of the part, starting from 1. A maximum of 13 parts are supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("partNumber")
        public Integer partNumber;

        /**
         * <p>The SHA-256 hash of the raw bytes of the current part, represented as a 64-character lowercase hexadecimal string.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08</p>
         */
        @NameInMap("partSha256")
        public String partSha256;

        public static UploadProtectedOriginalPartRequestBody build(java.util.Map<String, ?> map) throws Exception {
            UploadProtectedOriginalPartRequestBody self = new UploadProtectedOriginalPartRequestBody();
            return TeaModel.build(map, self);
        }

        public UploadProtectedOriginalPartRequestBody setContentBase64(String contentBase64) {
            this.contentBase64 = contentBase64;
            return this;
        }
        public String getContentBase64() {
            return this.contentBase64;
        }

        public UploadProtectedOriginalPartRequestBody setFileSha256(String fileSha256) {
            this.fileSha256 = fileSha256;
            return this;
        }
        public String getFileSha256() {
            return this.fileSha256;
        }

        public UploadProtectedOriginalPartRequestBody setFileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }
        public Long getFileSize() {
            return this.fileSize;
        }

        public UploadProtectedOriginalPartRequestBody setPartNumber(Integer partNumber) {
            this.partNumber = partNumber;
            return this;
        }
        public Integer getPartNumber() {
            return this.partNumber;
        }

        public UploadProtectedOriginalPartRequestBody setPartSha256(String partSha256) {
            this.partSha256 = partSha256;
            return this;
        }
        public String getPartSha256() {
            return this.partSha256;
        }

    }

}

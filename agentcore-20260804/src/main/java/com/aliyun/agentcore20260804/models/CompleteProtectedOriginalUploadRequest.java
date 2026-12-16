// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CompleteProtectedOriginalUploadRequest extends TeaModel {
    /**
     * <p>The original document information. You must use the same asset ID, file size, and checksum as those used when uploading the chunks.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public CompleteProtectedOriginalUploadRequestBody body;

    public static CompleteProtectedOriginalUploadRequest build(java.util.Map<String, ?> map) throws Exception {
        CompleteProtectedOriginalUploadRequest self = new CompleteProtectedOriginalUploadRequest();
        return TeaModel.build(map, self);
    }

    public CompleteProtectedOriginalUploadRequest setBody(CompleteProtectedOriginalUploadRequestBody body) {
        this.body = body;
        return this;
    }
    public CompleteProtectedOriginalUploadRequestBody getBody() {
        return this.body;
    }

    public static class CompleteProtectedOriginalUploadRequestBody extends TeaModel {
        /**
         * <p>The name and supported extension of the original document.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>guide.txt</p>
         */
        @NameInMap("fileName")
        public String fileName;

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

        public static CompleteProtectedOriginalUploadRequestBody build(java.util.Map<String, ?> map) throws Exception {
            CompleteProtectedOriginalUploadRequestBody self = new CompleteProtectedOriginalUploadRequestBody();
            return TeaModel.build(map, self);
        }

        public CompleteProtectedOriginalUploadRequestBody setFileName(String fileName) {
            this.fileName = fileName;
            return this;
        }
        public String getFileName() {
            return this.fileName;
        }

        public CompleteProtectedOriginalUploadRequestBody setFileSha256(String fileSha256) {
            this.fileSha256 = fileSha256;
            return this;
        }
        public String getFileSha256() {
            return this.fileSha256;
        }

        public CompleteProtectedOriginalUploadRequestBody setFileSize(Long fileSize) {
            this.fileSize = fileSize;
            return this;
        }
        public Long getFileSize() {
            return this.fileSize;
        }

    }

}

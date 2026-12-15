// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CompleteProtectedOriginalUploadRequest extends TeaModel {
    /**
     * <p>使用上传分片时相同的资产 ID、文件大小和校验值。</p>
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
         * <p>原件名称及受支持的扩展名。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>guide.txt</p>
         */
        @NameInMap("fileName")
        public String fileName;

        /**
         * <p>完整文件原始字节的 SHA-256，64 位小写十六进制。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08</p>
         */
        @NameInMap("fileSha256")
        public String fileSha256;

        /**
         * <p>解码后的总字节数，范围为 1 至 52428800。</p>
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

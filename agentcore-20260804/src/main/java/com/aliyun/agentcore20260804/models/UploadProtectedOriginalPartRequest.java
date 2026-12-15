// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class UploadProtectedOriginalPartRequest extends TeaModel {
    /**
     * <p>每片 4 MiB，末片可小于 4 MiB。同一资产 ID 和文件校验值可以乱序上传和重试。</p>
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
         * <p>当前分片原始字节的标准 Base64 编码。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dGVzdA==</p>
         */
        @NameInMap("contentBase64")
        public String contentBase64;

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

        /**
         * <p>从 1 开始，最多 13 片。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("partNumber")
        public Integer partNumber;

        /**
         * <p>本片原始字节的 SHA-256，64 位小写十六进制。</p>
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

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class CreateKnowledgeFileResponseBody extends TeaModel {
    /**
     * <p>本次操作返回的业务数据，字段含义见下级参数。</p>
     */
    @NameInMap("Data")
    public CreateKnowledgeFileResponseBodyData data;

    /**
     * <p>请求的唯一标识，可用于定位本次调用。</p>
     * 
     * <strong>example:</strong>
     * <p>072a44b4-39bf-52c5-8427-55e9e2636c18</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateKnowledgeFileResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateKnowledgeFileResponseBody self = new CreateKnowledgeFileResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateKnowledgeFileResponseBody setData(CreateKnowledgeFileResponseBodyData data) {
        this.data = data;
        return this;
    }
    public CreateKnowledgeFileResponseBodyData getData() {
        return this.data;
    }

    public CreateKnowledgeFileResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class CreateKnowledgeFileResponseBodyData extends TeaModel {
        /**
         * <p>引用内容的摘要，用于核对所引用的版本。</p>
         * 
         * <strong>example:</strong>
         * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
         */
        @NameInMap("Digest")
        public String digest;

        /**
         * <p>文件 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>e558484f-2726-5c7c-8d7f-917dec4c80eb</p>
         */
        @NameInMap("FileId")
        public String fileId;

        /**
         * <p>知识库 ID。</p>
         * 
         * <strong>example:</strong>
         * <p>bb8ffd40-5fad-5833-872b-13cd89778b3e</p>
         */
        @NameInMap("KnowledgeBaseId")
        public String knowledgeBaseId;

        /**
         * <p>名称。</p>
         * 
         * <strong>example:</strong>
         * <p>登录回归</p>
         */
        @NameInMap("Name")
        public String name;

        /**
         * <p>上传文件解析任务的状态。</p>
         * 
         * <strong>example:</strong>
         * <p>processing</p>
         */
        @NameInMap("ParseStatus")
        public String parseStatus;

        /**
         * <p>相对路径。</p>
         * 
         * <strong>example:</strong>
         * <p>regression/login.md</p>
         */
        @NameInMap("RelativePath")
        public String relativePath;

        /**
         * <p>内容大小，单位为字节。</p>
         * 
         * <strong>example:</strong>
         * <p>128</p>
         */
        @NameInMap("SizeBytes")
        public Long sizeBytes;

        /**
         * <p>当前资源或操作的处理状态。</p>
         * 
         * <strong>example:</strong>
         * <p>RUNNING</p>
         */
        @NameInMap("Status")
        public String status;

        public static CreateKnowledgeFileResponseBodyData build(java.util.Map<String, ?> map) throws Exception {
            CreateKnowledgeFileResponseBodyData self = new CreateKnowledgeFileResponseBodyData();
            return TeaModel.build(map, self);
        }

        public CreateKnowledgeFileResponseBodyData setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public CreateKnowledgeFileResponseBodyData setFileId(String fileId) {
            this.fileId = fileId;
            return this;
        }
        public String getFileId() {
            return this.fileId;
        }

        public CreateKnowledgeFileResponseBodyData setKnowledgeBaseId(String knowledgeBaseId) {
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        public CreateKnowledgeFileResponseBodyData setName(String name) {
            this.name = name;
            return this;
        }
        public String getName() {
            return this.name;
        }

        public CreateKnowledgeFileResponseBodyData setParseStatus(String parseStatus) {
            this.parseStatus = parseStatus;
            return this;
        }
        public String getParseStatus() {
            return this.parseStatus;
        }

        public CreateKnowledgeFileResponseBodyData setRelativePath(String relativePath) {
            this.relativePath = relativePath;
            return this;
        }
        public String getRelativePath() {
            return this.relativePath;
        }

        public CreateKnowledgeFileResponseBodyData setSizeBytes(Long sizeBytes) {
            this.sizeBytes = sizeBytes;
            return this;
        }
        public Long getSizeBytes() {
            return this.sizeBytes;
        }

        public CreateKnowledgeFileResponseBodyData setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

    }

}

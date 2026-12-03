// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class CreateUploadRequest extends TeaModel {
    /**
     * <p>幂等标识，长度为 1 至 128 个字符，禁止 U+0000 至 U+001F 及 U+007F 控制字符，由 ATS 后端在业务执行前校验。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>login-regression-001</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>文件名</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>login.md</p>
     */
    @NameInMap("FileName")
    public String fileName;

    /**
     * <p>上传用途</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>CHAT_ATTACHMENT</p>
     */
    @NameInMap("Purpose")
    public String purpose;

    /**
     * <p>文件 SHA-256 摘要，必须为 64 位十六进制字符串，格式由 ATS 后端在业务执行前校验。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
     */
    @NameInMap("Sha256")
    public String sha256;

    /**
     * <p>文件字节数</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>128</p>
     */
    @NameInMap("SizeBytes")
    public Long sizeBytes;

    /**
     * <p>目标引用。</p>
     */
    @NameInMap("TargetRef")
    public CreateUploadRequestTargetRef targetRef;

    /**
     * <p>UUID 标识</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static CreateUploadRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateUploadRequest self = new CreateUploadRequest();
        return TeaModel.build(map, self);
    }

    public CreateUploadRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateUploadRequest setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }
    public String getFileName() {
        return this.fileName;
    }

    public CreateUploadRequest setPurpose(String purpose) {
        this.purpose = purpose;
        return this;
    }
    public String getPurpose() {
        return this.purpose;
    }

    public CreateUploadRequest setSha256(String sha256) {
        this.sha256 = sha256;
        return this;
    }
    public String getSha256() {
        return this.sha256;
    }

    public CreateUploadRequest setSizeBytes(Long sizeBytes) {
        this.sizeBytes = sizeBytes;
        return this;
    }
    public Long getSizeBytes() {
        return this.sizeBytes;
    }

    public CreateUploadRequest setTargetRef(CreateUploadRequestTargetRef targetRef) {
        this.targetRef = targetRef;
        return this;
    }
    public CreateUploadRequestTargetRef getTargetRef() {
        return this.targetRef;
    }

    public CreateUploadRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static class CreateUploadRequestTargetRef extends TeaModel {
        /**
         * <p>SHA256 十六进制摘要</p>
         * 
         * <strong>example:</strong>
         * <p>b852c87ce9332466257a5514f3955783ab51372e707a6da8026cd14e8c865d9c</p>
         */
        @NameInMap("Digest")
        public String digest;

        /**
         * <p>领域返回的不透明标识</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>124f1851-aa33-5046-9089-7cbf1149338e</p>
         */
        @NameInMap("Id")
        public String id;

        /**
         * <p>对象类型</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>web_app</p>
         */
        @NameInMap("ObjectType")
        public String objectType;

        /**
         * <p>引用来源</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>current_object</p>
         */
        @NameInMap("RefType")
        public String refType;

        /**
         * <p>读取响应给出的当前修订</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        @NameInMap("Revision")
        public Long revision;

        public static CreateUploadRequestTargetRef build(java.util.Map<String, ?> map) throws Exception {
            CreateUploadRequestTargetRef self = new CreateUploadRequestTargetRef();
            return TeaModel.build(map, self);
        }

        public CreateUploadRequestTargetRef setDigest(String digest) {
            this.digest = digest;
            return this;
        }
        public String getDigest() {
            return this.digest;
        }

        public CreateUploadRequestTargetRef setId(String id) {
            this.id = id;
            return this;
        }
        public String getId() {
            return this.id;
        }

        public CreateUploadRequestTargetRef setObjectType(String objectType) {
            this.objectType = objectType;
            return this;
        }
        public String getObjectType() {
            return this.objectType;
        }

        public CreateUploadRequestTargetRef setRefType(String refType) {
            this.refType = refType;
            return this;
        }
        public String getRefType() {
            return this.refType;
        }

        public CreateUploadRequestTargetRef setRevision(Long revision) {
            this.revision = revision;
            return this;
        }
        public Long getRevision() {
            return this.revision;
        }

    }

}

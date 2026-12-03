// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class CreateUploadShrinkRequest extends TeaModel {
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
    public String targetRefShrink;

    /**
     * <p>UUID 标识</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static CreateUploadShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateUploadShrinkRequest self = new CreateUploadShrinkRequest();
        return TeaModel.build(map, self);
    }

    public CreateUploadShrinkRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateUploadShrinkRequest setFileName(String fileName) {
        this.fileName = fileName;
        return this;
    }
    public String getFileName() {
        return this.fileName;
    }

    public CreateUploadShrinkRequest setPurpose(String purpose) {
        this.purpose = purpose;
        return this;
    }
    public String getPurpose() {
        return this.purpose;
    }

    public CreateUploadShrinkRequest setSha256(String sha256) {
        this.sha256 = sha256;
        return this;
    }
    public String getSha256() {
        return this.sha256;
    }

    public CreateUploadShrinkRequest setSizeBytes(Long sizeBytes) {
        this.sizeBytes = sizeBytes;
        return this;
    }
    public Long getSizeBytes() {
        return this.sizeBytes;
    }

    public CreateUploadShrinkRequest setTargetRefShrink(String targetRefShrink) {
        this.targetRefShrink = targetRefShrink;
        return this;
    }
    public String getTargetRefShrink() {
        return this.targetRefShrink;
    }

    public CreateUploadShrinkRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}

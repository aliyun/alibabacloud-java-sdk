// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class CreateKnowledgeFileRequest extends TeaModel {
    /**
     * <p>同一逻辑请求重试保持不变</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>login-regression-001</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>领域返回的不透明标识</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>bb8ffd40-5fad-5833-872b-13cd89778b3e</p>
     */
    @NameInMap("KnowledgeBaseId")
    public String knowledgeBaseId;

    /**
     * <p>库内相对路径</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>regression/login.md</p>
     */
    @NameInMap("RelativePath")
    public String relativePath;

    /**
     * <p>领域返回的不透明标识</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>62911584-31ea-5300-a449-e1d87f2cb843</p>
     */
    @NameInMap("UploadId")
    public String uploadId;

    /**
     * <p>UUID 标识</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static CreateKnowledgeFileRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateKnowledgeFileRequest self = new CreateKnowledgeFileRequest();
        return TeaModel.build(map, self);
    }

    public CreateKnowledgeFileRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public CreateKnowledgeFileRequest setKnowledgeBaseId(String knowledgeBaseId) {
        this.knowledgeBaseId = knowledgeBaseId;
        return this;
    }
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    public CreateKnowledgeFileRequest setRelativePath(String relativePath) {
        this.relativePath = relativePath;
        return this;
    }
    public String getRelativePath() {
        return this.relativePath;
    }

    public CreateKnowledgeFileRequest setUploadId(String uploadId) {
        this.uploadId = uploadId;
        return this;
    }
    public String getUploadId() {
        return this.uploadId;
    }

    public CreateKnowledgeFileRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class GetKnowledgeFileRequest extends TeaModel {
    /**
     * <p>领域返回的不透明标识</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>e558484f-2726-5c7c-8d7f-917dec4c80eb</p>
     */
    @NameInMap("FileId")
    public String fileId;

    /**
     * <p>UUID 标识</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>de608ced-5ecb-5e84-bb6a-ce3147af80f9</p>
     */
    @NameInMap("WorkspaceId")
    public String workspaceId;

    public static GetKnowledgeFileRequest build(java.util.Map<String, ?> map) throws Exception {
        GetKnowledgeFileRequest self = new GetKnowledgeFileRequest();
        return TeaModel.build(map, self);
    }

    public GetKnowledgeFileRequest setFileId(String fileId) {
        this.fileId = fileId;
        return this;
    }
    public String getFileId() {
        return this.fileId;
    }

    public GetKnowledgeFileRequest setWorkspaceId(String workspaceId) {
        this.workspaceId = workspaceId;
        return this;
    }
    public String getWorkspaceId() {
        return this.workspaceId;
    }

}

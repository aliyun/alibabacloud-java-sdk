// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetGitRepositoryLogRequest extends TeaModel {
    /**
     * <p>The Git repository configuration ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("GitRepositoryId")
    public String gitRepositoryId;

    /**
     * <p>The number of bytes to read, up to 256 KB.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Length")
    public Integer length;

    /**
     * <p>The starting byte offset.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("Offset")
    public Long offset;

    /**
     * <p>The workspace ID, used for execution context and permission validation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static GetGitRepositoryLogRequest build(java.util.Map<String, ?> map) throws Exception {
        GetGitRepositoryLogRequest self = new GetGitRepositoryLogRequest();
        return TeaModel.build(map, self);
    }

    public GetGitRepositoryLogRequest setGitRepositoryId(String gitRepositoryId) {
        this.gitRepositoryId = gitRepositoryId;
        return this;
    }
    public String getGitRepositoryId() {
        return this.gitRepositoryId;
    }

    public GetGitRepositoryLogRequest setLength(Integer length) {
        this.length = length;
        return this;
    }
    public Integer getLength() {
        return this.length;
    }

    public GetGitRepositoryLogRequest setOffset(Long offset) {
        this.offset = offset;
        return this;
    }
    public Long getOffset() {
        return this.offset;
    }

    public GetGitRepositoryLogRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}

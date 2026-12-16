// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateGitMergeRequestRequest extends TeaModel {
    /**
     * <p>The code repository configuration identifier.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("GitRepositoryId")
    public String gitRepositoryId;

    /**
     * <p>The workspace identifier used for execution context and permission validation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    /**
     * <p>The source feature branch name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("SourceBranchName")
    public String sourceBranchName;

    public static CreateGitMergeRequestRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateGitMergeRequestRequest self = new CreateGitMergeRequestRequest();
        return TeaModel.build(map, self);
    }

    public CreateGitMergeRequestRequest setGitRepositoryId(String gitRepositoryId) {
        this.gitRepositoryId = gitRepositoryId;
        return this;
    }
    public String getGitRepositoryId() {
        return this.gitRepositoryId;
    }

    public CreateGitMergeRequestRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

    public CreateGitMergeRequestRequest setSourceBranchName(String sourceBranchName) {
        this.sourceBranchName = sourceBranchName;
        return this;
    }
    public String getSourceBranchName() {
        return this.sourceBranchName;
    }

}

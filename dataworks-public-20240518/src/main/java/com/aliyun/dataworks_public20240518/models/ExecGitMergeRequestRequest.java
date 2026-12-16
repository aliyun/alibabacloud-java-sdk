// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ExecGitMergeRequestRequest extends TeaModel {
    /**
     * <p>The repository configuration identifier of the merge request.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>8b723a9e8bd443af920b77e39aeb4f63</p>
     */
    @NameInMap("GitRepositoryId")
    public String gitRepositoryId;

    /**
     * <p>The resource identifier.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The workspace identifier used for execution context and permission validation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static ExecGitMergeRequestRequest build(java.util.Map<String, ?> map) throws Exception {
        ExecGitMergeRequestRequest self = new ExecGitMergeRequestRequest();
        return TeaModel.build(map, self);
    }

    public ExecGitMergeRequestRequest setGitRepositoryId(String gitRepositoryId) {
        this.gitRepositoryId = gitRepositoryId;
        return this;
    }
    public String getGitRepositoryId() {
        return this.gitRepositoryId;
    }

    public ExecGitMergeRequestRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public ExecGitMergeRequestRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}

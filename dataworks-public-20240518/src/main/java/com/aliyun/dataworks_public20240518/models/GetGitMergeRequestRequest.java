// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetGitMergeRequestRequest extends TeaModel {
    /**
     * <p>The configuration ID of the Git repository to which the merge request belongs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>8b723a9e8bd443af920b77e39aeb4f63</p>
     */
    @NameInMap("GitRepositoryId")
    public String gitRepositoryId;

    /**
     * <p>The resource ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The workspace ID used for execution context and permission validation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static GetGitMergeRequestRequest build(java.util.Map<String, ?> map) throws Exception {
        GetGitMergeRequestRequest self = new GetGitMergeRequestRequest();
        return TeaModel.build(map, self);
    }

    public GetGitMergeRequestRequest setGitRepositoryId(String gitRepositoryId) {
        this.gitRepositoryId = gitRepositoryId;
        return this;
    }
    public String getGitRepositoryId() {
        return this.gitRepositoryId;
    }

    public GetGitMergeRequestRequest setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public GetGitMergeRequestRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}

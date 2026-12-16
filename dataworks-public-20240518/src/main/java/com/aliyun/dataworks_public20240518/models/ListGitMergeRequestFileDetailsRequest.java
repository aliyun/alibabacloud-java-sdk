// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListGitMergeRequestFileDetailsRequest extends TeaModel {
    /**
     * <p>The merge request identifier.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("GitMergeRequestId")
    public String gitMergeRequestId;

    /**
     * <p>The configuration identifier of the repository to which the merge request belongs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>8b723a9e8bd443af920b77e39aeb4f63</p>
     */
    @NameInMap("GitRepositoryId")
    public String gitRepositoryId;

    /**
     * <p>The comma-separated logical identifiers of the objects. You can specify up to 50 identifiers at a time.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>example</p>
     */
    @NameInMap("LogicalNames")
    public String logicalNames;

    /**
     * <p>The workspace identifier used for execution context and permission validation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static ListGitMergeRequestFileDetailsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListGitMergeRequestFileDetailsRequest self = new ListGitMergeRequestFileDetailsRequest();
        return TeaModel.build(map, self);
    }

    public ListGitMergeRequestFileDetailsRequest setGitMergeRequestId(String gitMergeRequestId) {
        this.gitMergeRequestId = gitMergeRequestId;
        return this;
    }
    public String getGitMergeRequestId() {
        return this.gitMergeRequestId;
    }

    public ListGitMergeRequestFileDetailsRequest setGitRepositoryId(String gitRepositoryId) {
        this.gitRepositoryId = gitRepositoryId;
        return this;
    }
    public String getGitRepositoryId() {
        return this.gitRepositoryId;
    }

    public ListGitMergeRequestFileDetailsRequest setLogicalNames(String logicalNames) {
        this.logicalNames = logicalNames;
        return this;
    }
    public String getLogicalNames() {
        return this.logicalNames;
    }

    public ListGitMergeRequestFileDetailsRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}

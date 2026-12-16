// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListGitMergeRequestResultsRequest extends TeaModel {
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
     * <p>The repository configuration identifier of the merge request.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>8b723a9e8bd443af920b77e39aeb4f63</p>
     */
    @NameInMap("GitRepositoryId")
    public String gitRepositoryId;

    /**
     * <p>The page number.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Maximum value: 100.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The workspace identifier used for execution context and permission verification.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12345</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static ListGitMergeRequestResultsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListGitMergeRequestResultsRequest self = new ListGitMergeRequestResultsRequest();
        return TeaModel.build(map, self);
    }

    public ListGitMergeRequestResultsRequest setGitMergeRequestId(String gitMergeRequestId) {
        this.gitMergeRequestId = gitMergeRequestId;
        return this;
    }
    public String getGitMergeRequestId() {
        return this.gitMergeRequestId;
    }

    public ListGitMergeRequestResultsRequest setGitRepositoryId(String gitRepositoryId) {
        this.gitRepositoryId = gitRepositoryId;
        return this;
    }
    public String getGitRepositoryId() {
        return this.gitRepositoryId;
    }

    public ListGitMergeRequestResultsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListGitMergeRequestResultsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListGitMergeRequestResultsRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}

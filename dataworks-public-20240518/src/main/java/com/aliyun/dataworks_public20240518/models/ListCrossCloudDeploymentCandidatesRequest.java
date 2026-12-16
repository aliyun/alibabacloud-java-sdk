// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListCrossCloudDeploymentCandidatesRequest extends TeaModel {
    /**
     * <p>The ID of the cross-cloud deployment environment.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>101</p>
     */
    @NameInMap("DeploymentEnvironmentId")
    public Long deploymentEnvironmentId;

    /**
     * <p>The page number. Pages start from 1.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("PageNumber")
    public Integer pageNumber;

    /**
     * <p>The number of entries per page. Valid values: 1 to 100. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("PageSize")
    public Integer pageSize;

    /**
     * <p>The ID of the source workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static ListCrossCloudDeploymentCandidatesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCrossCloudDeploymentCandidatesRequest self = new ListCrossCloudDeploymentCandidatesRequest();
        return TeaModel.build(map, self);
    }

    public ListCrossCloudDeploymentCandidatesRequest setDeploymentEnvironmentId(Long deploymentEnvironmentId) {
        this.deploymentEnvironmentId = deploymentEnvironmentId;
        return this;
    }
    public Long getDeploymentEnvironmentId() {
        return this.deploymentEnvironmentId;
    }

    public ListCrossCloudDeploymentCandidatesRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListCrossCloudDeploymentCandidatesRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListCrossCloudDeploymentCandidatesRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}

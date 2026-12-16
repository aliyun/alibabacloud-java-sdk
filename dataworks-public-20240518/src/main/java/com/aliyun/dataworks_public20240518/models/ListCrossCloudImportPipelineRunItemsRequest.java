// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListCrossCloudImportPipelineRunItemsRequest extends TeaModel {
    /**
     * <p>The ID of the import pipeline run in the destination workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>d4ac6c7f-bd3a-42a9-8ed1-c17efa3ef656</p>
     */
    @NameInMap("ImportPipelineRunId")
    public String importPipelineRunId;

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
     * <p>The ID of the destination workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20000</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static ListCrossCloudImportPipelineRunItemsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCrossCloudImportPipelineRunItemsRequest self = new ListCrossCloudImportPipelineRunItemsRequest();
        return TeaModel.build(map, self);
    }

    public ListCrossCloudImportPipelineRunItemsRequest setImportPipelineRunId(String importPipelineRunId) {
        this.importPipelineRunId = importPipelineRunId;
        return this;
    }
    public String getImportPipelineRunId() {
        return this.importPipelineRunId;
    }

    public ListCrossCloudImportPipelineRunItemsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListCrossCloudImportPipelineRunItemsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListCrossCloudImportPipelineRunItemsRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}

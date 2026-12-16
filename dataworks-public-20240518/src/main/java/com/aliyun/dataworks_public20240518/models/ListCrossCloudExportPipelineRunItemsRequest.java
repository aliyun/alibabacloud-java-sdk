// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ListCrossCloudExportPipelineRunItemsRequest extends TeaModel {
    /**
     * <p>The ID of the export pipeline in the source workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>91bcd889-589a-4b97-94d0-5ec2c204b47c</p>
     */
    @NameInMap("ExportPipelineRunId")
    public String exportPipelineRunId;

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

    public static ListCrossCloudExportPipelineRunItemsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListCrossCloudExportPipelineRunItemsRequest self = new ListCrossCloudExportPipelineRunItemsRequest();
        return TeaModel.build(map, self);
    }

    public ListCrossCloudExportPipelineRunItemsRequest setExportPipelineRunId(String exportPipelineRunId) {
        this.exportPipelineRunId = exportPipelineRunId;
        return this;
    }
    public String getExportPipelineRunId() {
        return this.exportPipelineRunId;
    }

    public ListCrossCloudExportPipelineRunItemsRequest setPageNumber(Integer pageNumber) {
        this.pageNumber = pageNumber;
        return this;
    }
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    public ListCrossCloudExportPipelineRunItemsRequest setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
        return this;
    }
    public Integer getPageSize() {
        return this.pageSize;
    }

    public ListCrossCloudExportPipelineRunItemsRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}

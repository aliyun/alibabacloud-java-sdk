// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetCrossCloudExportPipelineRunRequest extends TeaModel {
    /**
     * <p>The ID of the export run in the source workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>91bcd889-589a-4b97-94d0-5ec2c204b47c</p>
     */
    @NameInMap("ExportPipelineRunId")
    public String exportPipelineRunId;

    /**
     * <p>The ID of the source workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>10000</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static GetCrossCloudExportPipelineRunRequest build(java.util.Map<String, ?> map) throws Exception {
        GetCrossCloudExportPipelineRunRequest self = new GetCrossCloudExportPipelineRunRequest();
        return TeaModel.build(map, self);
    }

    public GetCrossCloudExportPipelineRunRequest setExportPipelineRunId(String exportPipelineRunId) {
        this.exportPipelineRunId = exportPipelineRunId;
        return this;
    }
    public String getExportPipelineRunId() {
        return this.exportPipelineRunId;
    }

    public GetCrossCloudExportPipelineRunRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}

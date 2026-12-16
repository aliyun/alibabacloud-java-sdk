// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetCrossCloudImportPipelineRunRequest extends TeaModel {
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
     * <p>The ID of the destination workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20000</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static GetCrossCloudImportPipelineRunRequest build(java.util.Map<String, ?> map) throws Exception {
        GetCrossCloudImportPipelineRunRequest self = new GetCrossCloudImportPipelineRunRequest();
        return TeaModel.build(map, self);
    }

    public GetCrossCloudImportPipelineRunRequest setImportPipelineRunId(String importPipelineRunId) {
        this.importPipelineRunId = importPipelineRunId;
        return this;
    }
    public String getImportPipelineRunId() {
        return this.importPipelineRunId;
    }

    public GetCrossCloudImportPipelineRunRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}

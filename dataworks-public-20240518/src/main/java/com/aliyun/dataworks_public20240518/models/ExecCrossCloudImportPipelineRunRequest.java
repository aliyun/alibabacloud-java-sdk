// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ExecCrossCloudImportPipelineRunRequest extends TeaModel {
    /**
     * <p>The ID of the import pipeline run in the target workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>d4ac6c7f-bd3a-42a9-8ed1-c17efa3ef656</p>
     */
    @NameInMap("ImportPipelineRunId")
    public String importPipelineRunId;

    /**
     * <p>The ID of the target workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20000</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static ExecCrossCloudImportPipelineRunRequest build(java.util.Map<String, ?> map) throws Exception {
        ExecCrossCloudImportPipelineRunRequest self = new ExecCrossCloudImportPipelineRunRequest();
        return TeaModel.build(map, self);
    }

    public ExecCrossCloudImportPipelineRunRequest setImportPipelineRunId(String importPipelineRunId) {
        this.importPipelineRunId = importPipelineRunId;
        return this;
    }
    public String getImportPipelineRunId() {
        return this.importPipelineRunId;
    }

    public ExecCrossCloudImportPipelineRunRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}

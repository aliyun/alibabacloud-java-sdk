// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class GetSemanticJobDetailRequest extends TeaModel {
    /**
     * <p>The executor job ID. Use the Data.ExecutorJobId from the RunSemanticJob response or the ExecutorJobId from the ListSemanticJobRuns records.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>exec-job-demo</p>
     */
    @NameInMap("ExecutorJobId")
    public String executorJobId;

    /**
     * <p>The ID of the DataWorks workspace to which the job belongs. Use the ProjectId from the CreateSemanticJob response or the ListSemanticJobs list items.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>100</p>
     */
    @NameInMap("ProjectId")
    public Long projectId;

    public static GetSemanticJobDetailRequest build(java.util.Map<String, ?> map) throws Exception {
        GetSemanticJobDetailRequest self = new GetSemanticJobDetailRequest();
        return TeaModel.build(map, self);
    }

    public GetSemanticJobDetailRequest setExecutorJobId(String executorJobId) {
        this.executorJobId = executorJobId;
        return this;
    }
    public String getExecutorJobId() {
        return this.executorJobId;
    }

    public GetSemanticJobDetailRequest setProjectId(Long projectId) {
        this.projectId = projectId;
        return this;
    }
    public Long getProjectId() {
        return this.projectId;
    }

}

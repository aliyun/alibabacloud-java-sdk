// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class SubmitAiGenerationWithSuperResolutionJobResponseBody extends TeaModel {
    /**
     * <p>The ID of the accepted job, which is used to query the progress and results.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>agsr_548b051341e04d39833554ff55f0fceb</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The unique identifier of the request.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>6D3E1B7C-E307-5C00-A184-DFD5BC0EA564</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. To view the execution result of the job, check the job status.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static SubmitAiGenerationWithSuperResolutionJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitAiGenerationWithSuperResolutionJobResponseBody self = new SubmitAiGenerationWithSuperResolutionJobResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitAiGenerationWithSuperResolutionJobResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public SubmitAiGenerationWithSuperResolutionJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SubmitAiGenerationWithSuperResolutionJobResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}

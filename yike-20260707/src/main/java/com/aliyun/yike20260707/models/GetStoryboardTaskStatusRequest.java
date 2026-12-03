// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class GetStoryboardTaskStatusRequest extends TeaModel {
    /**
     * <p>The job ID.</p>
     * 
     * <strong>example:</strong>
     * <p>68ca759e798b40b4903b255*******</p>
     */
    @NameInMap("JobId")
    public String jobId;

    public static GetStoryboardTaskStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        GetStoryboardTaskStatusRequest self = new GetStoryboardTaskStatusRequest();
        return TeaModel.build(map, self);
    }

    public GetStoryboardTaskStatusRequest setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

}

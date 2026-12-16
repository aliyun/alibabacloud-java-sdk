// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class GetVideoEnhanceJobRequest extends TeaModel {
    /**
     * <p>The job ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>68ca759e798b40b4903b255*******</p>
     */
    @NameInMap("JobId")
    public String jobId;

    public static GetVideoEnhanceJobRequest build(java.util.Map<String, ?> map) throws Exception {
        GetVideoEnhanceJobRequest self = new GetVideoEnhanceJobRequest();
        return TeaModel.build(map, self);
    }

    public GetVideoEnhanceJobRequest setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

}

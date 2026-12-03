// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class GetVideoRemakeRenderJobRequest extends TeaModel {
    /**
     * <p>Required. The job ID returned by SubmitVideoRemakeRenderJob.</p>
     * 
     * <strong>example:</strong>
     * <p>0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("JobId")
    public String jobId;

    public static GetVideoRemakeRenderJobRequest build(java.util.Map<String, ?> map) throws Exception {
        GetVideoRemakeRenderJobRequest self = new GetVideoRemakeRenderJobRequest();
        return TeaModel.build(map, self);
    }

    public GetVideoRemakeRenderJobRequest setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

}

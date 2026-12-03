// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitVideoRemakeRenderJobResponseBody extends TeaModel {
    /**
     * <p>The ID of the unified video remake task. You can use GetVideoRemakeRenderJob to query the progress and obtain the final video.</p>
     * 
     * <strong>example:</strong>
     * <p>0123456789abcdef0123456789abcdef</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The tracking identifier for this submission request.</p>
     * 
     * <strong>example:</strong>
     * <p>12345678-1234-4321-ABCD-123456789012</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SubmitVideoRemakeRenderJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitVideoRemakeRenderJobResponseBody self = new SubmitVideoRemakeRenderJobResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitVideoRemakeRenderJobResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public SubmitVideoRemakeRenderJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

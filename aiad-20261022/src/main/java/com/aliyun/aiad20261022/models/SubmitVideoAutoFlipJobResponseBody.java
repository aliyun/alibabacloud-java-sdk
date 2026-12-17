// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class SubmitVideoAutoFlipJobResponseBody extends TeaModel {
    /**
     * <p>The ID of the accepted job. A returned ID does not indicate that processing is complete. Query the result by using the Get or List operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vaf_1e513a549c2e45d1abfd1c1493f524a0</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The ID of the request.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>88DA9D85-2BEE-57D2-896D-3D201B4F34DC</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. The value is true if the request is successful.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static SubmitVideoAutoFlipJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitVideoAutoFlipJobResponseBody self = new SubmitVideoAutoFlipJobResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitVideoAutoFlipJobResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public SubmitVideoAutoFlipJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SubmitVideoAutoFlipJobResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}

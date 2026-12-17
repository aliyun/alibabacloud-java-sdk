// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class SubmitVideoSuperResolutionJobResponseBody extends TeaModel {
    /**
     * <p>The ID of the accepted task. You can use this ID to call GetVideoSuperResolutionJob to query the processing result.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vsr_6219895b81ce472a93d28a7466ffa24e</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The ID of the request.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2DD31858-D49A-5BBE-ABE6-D220ADF7B36C</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful. The value is true if the request is successful.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("Success")
    public Boolean success;

    public static SubmitVideoSuperResolutionJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitVideoSuperResolutionJobResponseBody self = new SubmitVideoSuperResolutionJobResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitVideoSuperResolutionJobResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public SubmitVideoSuperResolutionJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SubmitVideoSuperResolutionJobResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class SubmitMontageJobResponseBody extends TeaModel {
    /**
     * <p>The ID of the remix parent task.</p>
     * 
     * <strong>example:</strong>
     * <p>montage_7a91****b5c6</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The editing project ID.</p>
     * 
     * <strong>example:</strong>
     * <p>6f2d****42aa</p>
     */
    @NameInMap("ProjectId")
    public String projectId;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>E4C3****52F3</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The status of the remix task.</p>
     * 
     * <strong>example:</strong>
     * <p>Queued</p>
     */
    @NameInMap("Status")
    public String status;

    public static SubmitMontageJobResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SubmitMontageJobResponseBody self = new SubmitMontageJobResponseBody();
        return TeaModel.build(map, self);
    }

    public SubmitMontageJobResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public SubmitMontageJobResponseBody setProjectId(String projectId) {
        this.projectId = projectId;
        return this;
    }
    public String getProjectId() {
        return this.projectId;
    }

    public SubmitMontageJobResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SubmitMontageJobResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}

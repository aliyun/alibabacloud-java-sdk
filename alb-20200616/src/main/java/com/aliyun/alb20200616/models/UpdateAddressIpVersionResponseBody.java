// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.alb20200616.models;

import com.aliyun.tea.*;

public class UpdateAddressIpVersionResponseBody extends TeaModel {
    /**
     * <p>The ID of the asynchronous change task. This parameter is returned after an actual change is submitted and can be used to query the task status. If the target version is the same as the current version, no asynchronous task ID is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>2829a2c0-47e3-4b52-bed7-ae41c0******</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>473469C7-AA6F-4DC5-B3DB-A3DC0D******</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdateAddressIpVersionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateAddressIpVersionResponseBody self = new UpdateAddressIpVersionResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateAddressIpVersionResponseBody setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public UpdateAddressIpVersionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

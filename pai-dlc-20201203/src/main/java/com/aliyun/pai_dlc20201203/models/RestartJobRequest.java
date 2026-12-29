// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pai_dlc20201203.models;

import com.aliyun.tea.*;

public class RestartJobRequest extends TeaModel {
    /**
     * <p>The job ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dlc-20210126170216-mtl37ge7gkvdz</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The reason for the restart.</p>
     * 
     * <strong>example:</strong>
     * <p>Suspected node failure, manual restart</p>
     */
    @NameInMap("Reason")
    public String reason;

    public static RestartJobRequest build(java.util.Map<String, ?> map) throws Exception {
        RestartJobRequest self = new RestartJobRequest();
        return TeaModel.build(map, self);
    }

    public RestartJobRequest setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public RestartJobRequest setReason(String reason) {
        this.reason = reason;
        return this;
    }
    public String getReason() {
        return this.reason;
    }

}

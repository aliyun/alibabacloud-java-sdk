// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class GetVideoSuperResolutionJobRequest extends TeaModel {
    /**
     * <p>The job ID returned by calling SubmitVideoSuperResolutionJob. The value must be 1 to 64 characters in length and cannot be empty or contain control characters.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vsr_6219895b81ce472a93d28a7466ffa24e</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The ID of the team to which the query scope belongs. Only the default team of the current account is supported. If this parameter is not specified, the default team is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456_default</p>
     */
    @NameInMap("TeamId")
    public String teamId;

    /**
     * <p>The optional language for displaying error messages, such as zh-CN and en-US. This parameter only affects the displayed text and does not change the error code or job status.</p>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("YikeLang")
    public String yikeLang;

    public static GetVideoSuperResolutionJobRequest build(java.util.Map<String, ?> map) throws Exception {
        GetVideoSuperResolutionJobRequest self = new GetVideoSuperResolutionJobRequest();
        return TeaModel.build(map, self);
    }

    public GetVideoSuperResolutionJobRequest setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public GetVideoSuperResolutionJobRequest setTeamId(String teamId) {
        this.teamId = teamId;
        return this;
    }
    public String getTeamId() {
        return this.teamId;
    }

    public GetVideoSuperResolutionJobRequest setYikeLang(String yikeLang) {
        this.yikeLang = yikeLang;
        return this;
    }
    public String getYikeLang() {
        return this.yikeLang;
    }

}

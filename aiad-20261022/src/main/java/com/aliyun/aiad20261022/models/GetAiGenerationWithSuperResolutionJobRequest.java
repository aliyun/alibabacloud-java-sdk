// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class GetAiGenerationWithSuperResolutionJobRequest extends TeaModel {
    /**
     * <p>The ID of the task returned by calling SubmitAiGenerationWithSuperResolutionJob. The ID must be 1 to 64 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>agsr_548b051341e04d39833554ff55f0fceb</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The ID of the team to which the query scope belongs. Only teams under the current account are supported. If this parameter is omitted, the default team is used.</p>
     * 
     * <strong>example:</strong>
     * <p>1234567890123456_default</p>
     */
    @NameInMap("TeamId")
    public String teamId;

    /**
     * <p>The prompt language used when a request error occurs. Valid values: zh-CN (Simplified Chinese) and en-US (English). Default value: zh-CN. The ErrorMessage returned when a task fails is in English.</p>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("YikeLang")
    public String yikeLang;

    public static GetAiGenerationWithSuperResolutionJobRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAiGenerationWithSuperResolutionJobRequest self = new GetAiGenerationWithSuperResolutionJobRequest();
        return TeaModel.build(map, self);
    }

    public GetAiGenerationWithSuperResolutionJobRequest setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public GetAiGenerationWithSuperResolutionJobRequest setTeamId(String teamId) {
        this.teamId = teamId;
        return this;
    }
    public String getTeamId() {
        return this.teamId;
    }

    public GetAiGenerationWithSuperResolutionJobRequest setYikeLang(String yikeLang) {
        this.yikeLang = yikeLang;
        return this;
    }
    public String getYikeLang() {
        return this.yikeLang;
    }

}

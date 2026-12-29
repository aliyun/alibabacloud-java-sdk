// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.yike20260707.models;

import com.aliyun.tea.*;

public class GetMontageJobRequest extends TeaModel {
    /**
     * <p>The ID of the parent montage task returned by SubmitMontageJob.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>montage_7a91****b5c6</p>
     */
    @NameInMap("JobId")
    public String jobId;

    public static GetMontageJobRequest build(java.util.Map<String, ?> map) throws Exception {
        GetMontageJobRequest self = new GetMontageJobRequest();
        return TeaModel.build(map, self);
    }

    public GetMontageJobRequest setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

}

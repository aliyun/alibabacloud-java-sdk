// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class GetVideoAutoFlipJobRequest extends TeaModel {
    /**
     * <p>The task ID returned by the Submit operation. The ID cannot be empty or contain control characters. It must be 1 to 64 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vaf_1e513a549c2e45d1abfd1c1493f524a0</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>The optional language for displaying error messages, such as zh-CN or en-US. This parameter only affects the displayed text and does not change the error code or task status.</p>
     * 
     * <strong>example:</strong>
     * <p>zh-CN</p>
     */
    @NameInMap("YikeLang")
    public String yikeLang;

    public static GetVideoAutoFlipJobRequest build(java.util.Map<String, ?> map) throws Exception {
        GetVideoAutoFlipJobRequest self = new GetVideoAutoFlipJobRequest();
        return TeaModel.build(map, self);
    }

    public GetVideoAutoFlipJobRequest setJobId(String jobId) {
        this.jobId = jobId;
        return this;
    }
    public String getJobId() {
        return this.jobId;
    }

    public GetVideoAutoFlipJobRequest setYikeLang(String yikeLang) {
        this.yikeLang = yikeLang;
        return this;
    }
    public String getYikeLang() {
        return this.yikeLang;
    }

}

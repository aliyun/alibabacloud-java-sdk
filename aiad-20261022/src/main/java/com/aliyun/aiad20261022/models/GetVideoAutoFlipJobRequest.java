// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class GetVideoAutoFlipJobRequest extends TeaModel {
    /**
     * <p>Submit 返回的任务 ID，不能为空白或含控制字符。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vaf_4e1aa349c07c417fa307a8d0792ea6ee</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>可选的展示错误语言，例如 zh-CN、en-US；只影响展示文案，不改变错误码或任务状态。</p>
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

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.aiad20261022.models;

import com.aliyun.tea.*;

public class SubmitVideoAutoFlipJobResponseBody extends TeaModel {
    /**
     * <p>已受理的任务 ID。返回 ID 不代表处理完成，请通过 Get/List 查询结果。</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>vaf_4e1aa349c07c417fa307a8d0792ea6ee</p>
     */
    @NameInMap("JobId")
    public String jobId;

    /**
     * <p>本次请求 ID，由平台生成并由后端回填。</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>成功响应固定为 true</p>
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

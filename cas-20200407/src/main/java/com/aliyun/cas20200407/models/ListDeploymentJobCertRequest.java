// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cas20200407.models;

import com.aliyun.tea.*;

public class ListDeploymentJobCertRequest extends TeaModel {
    /**
     * <p>The ID of the deployment task. The ID is the task <strong>ID</strong> returned by <a href="https://help.aliyun.com/document_detail/2712234.html">CreateDeploymentJob</a>. You can also obtain the ID by calling the <a href="https://help.aliyun.com/document_detail/2712223.html">ListDeploymentJob</a> operation.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>8888</p>
     */
    @NameInMap("JobId")
    public Long jobId;

    public static ListDeploymentJobCertRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDeploymentJobCertRequest self = new ListDeploymentJobCertRequest();
        return TeaModel.build(map, self);
    }

    public ListDeploymentJobCertRequest setJobId(Long jobId) {
        this.jobId = jobId;
        return this;
    }
    public Long getJobId() {
        return this.jobId;
    }

}

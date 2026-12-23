// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class UpdateOptimizationProjectResponseBody extends TeaModel {
    /**
     * <p>The details of the optimization project.</p>
     * 
     * <strong>example:</strong>
     * <p>{&quot;projectName&quot;:&quot;dingtalk-qa&quot;,&quot;status&quot;:&quot;Active&quot;}</p>
     */
    @NameInMap("project")
    public OptimizationProject project;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9ACFB10A-1B2C-3D4E-5F6A-7B8C9D0E1F2A</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateOptimizationProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateOptimizationProjectResponseBody self = new UpdateOptimizationProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateOptimizationProjectResponseBody setProject(OptimizationProject project) {
        this.project = project;
        return this;
    }
    public OptimizationProject getProject() {
        return this.project;
    }

    public UpdateOptimizationProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

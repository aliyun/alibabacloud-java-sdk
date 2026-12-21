// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetEntityPortraitRequest extends TeaModel {
    /**
     * <p>The comma-separated IDs of cognitive dimensions. If you do not specify this parameter, all dimensions are returned. Valid values: user_input (user input and user-provided facts, serving as the foundation for other dimensions), infrastructure (infrastructure and runtime foundation), compute (computing power supply and elasticity), workload (applications and workloads), delivery (CI/CD and changes), dependency (external dependencies), security (security, identity, and compliance), resilience (resilience, backup and recovery), and observability (observability overwrite and diagnostics capabilities). acs.ack.cluster and k8s.cluster currently use the same set of dimensions.</p>
     * 
     * <strong>example:</strong>
     * <p>infrastructure,workload</p>
     */
    @NameInMap("dims")
    public String dims;

    public static GetEntityPortraitRequest build(java.util.Map<String, ?> map) throws Exception {
        GetEntityPortraitRequest self = new GetEntityPortraitRequest();
        return TeaModel.build(map, self);
    }

    public GetEntityPortraitRequest setDims(String dims) {
        this.dims = dims;
        return this;
    }
    public String getDims() {
        return this.dims;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetEntityPortraitRequest extends TeaModel {
    /**
     * <p>The comma-separated cognitive dimension identifiers. If you do not specify this parameter, all dimensions are returned. Valid values:</p>
     * <ul>
     * <li>user_input: User input. Facts provided by the user, which serve as the foundation for other dimensions.</li>
     * <li>infrastructure: Infrastructure and runtime foundation.</li>
     * <li>compute: Computing power supply and elasticity.</li>
     * <li>workload: Applications and workloads.</li>
     * <li>delivery: CI/CD and changes.</li>
     * <li>dependency: External dependencies.</li>
     * <li>security: Security, identity, and compliance.</li>
     * <li>resilience: Resilience, backup and recovery.</li>
     * <li>observability: Observability overwrite and diagnostics capabilities.
     * acs.ack.cluster and k8s.cluster currently use the same set of dimensions.</li>
     * </ul>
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

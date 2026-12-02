// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetEntityPortraitRequest extends TeaModel {
    /**
     * <p>The comma-separated cognitive dimension identifiers. If you do not specify this parameter, all dimensions are returned. Valid values:</p>
     * <ul>
     * <li>user_input: user input, facts provided by the user that serve as the foundation for other dimensions</li>
     * <li>infrastructure: infrastructure and runtime foundation</li>
     * <li>compute: computing power supply and elasticity</li>
     * <li>workload: applications and workloads</li>
     * <li>delivery: CI/CD and changes</li>
     * <li>dependency: external dependencies</li>
     * <li>security: security, identity, and compliance</li>
     * <li>resilience: resilience, backup and recovery</li>
     * <li>observability: observability overwrite and diagnostics capabilities
     * Currently, acs.ack.cluster and k8s.cluster use the same set of dimensions.</li>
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

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class RebuildSandboxRequest extends TeaModel {
    /**
     * <p>The ID of the service registration endpoint. This parameter is optional. If specified, the operation targets the runtime instance corresponding to the service registration endpoint under the agent. If omitted, the default latest runtime identity is used. Pass the service registration endpoint ID, not the service registration endpoint name. Keep this parameter consistent when querying instances, committing rebuilds, and querying nodes.</p>
     * 
     * <strong>example:</strong>
     * <p>se-7f3a92c1</p>
     */
    @NameInMap("serviceEndpointId")
    public String serviceEndpointId;

    public static RebuildSandboxRequest build(java.util.Map<String, ?> map) throws Exception {
        RebuildSandboxRequest self = new RebuildSandboxRequest();
        return TeaModel.build(map, self);
    }

    public RebuildSandboxRequest setServiceEndpointId(String serviceEndpointId) {
        this.serviceEndpointId = serviceEndpointId;
        return this;
    }
    public String getServiceEndpointId() {
        return this.serviceEndpointId;
    }

}

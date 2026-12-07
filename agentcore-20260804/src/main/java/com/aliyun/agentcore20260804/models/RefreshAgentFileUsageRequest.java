// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class RefreshAgentFileUsageRequest extends TeaModel {
    /**
     * <p>The optional service endpoint ID. If you omit this parameter, the workspace of the current agent is selected. If you specify this parameter, the file space of the endpoint is selected. The refresh results are queried in the same space.</p>
     * 
     * <strong>example:</strong>
     * <p>se-example</p>
     */
    @NameInMap("serviceEndpointId")
    public String serviceEndpointId;

    public static RefreshAgentFileUsageRequest build(java.util.Map<String, ?> map) throws Exception {
        RefreshAgentFileUsageRequest self = new RefreshAgentFileUsageRequest();
        return TeaModel.build(map, self);
    }

    public RefreshAgentFileUsageRequest setServiceEndpointId(String serviceEndpointId) {
        this.serviceEndpointId = serviceEndpointId;
        return this;
    }
    public String getServiceEndpointId() {
        return this.serviceEndpointId;
    }

}

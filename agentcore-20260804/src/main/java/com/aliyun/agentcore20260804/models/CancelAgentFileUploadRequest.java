// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class CancelAgentFileUploadRequest extends TeaModel {
    /**
     * <p>The optional service endpoint ID. If omitted, the workspace of the current agent is selected. If provided, the file space of the specified endpoint is selected. When stopping the session, the space used during the creation of the upload session is retained.</p>
     * 
     * <strong>example:</strong>
     * <p>se-example</p>
     */
    @NameInMap("serviceEndpointId")
    public String serviceEndpointId;

    public static CancelAgentFileUploadRequest build(java.util.Map<String, ?> map) throws Exception {
        CancelAgentFileUploadRequest self = new CancelAgentFileUploadRequest();
        return TeaModel.build(map, self);
    }

    public CancelAgentFileUploadRequest setServiceEndpointId(String serviceEndpointId) {
        this.serviceEndpointId = serviceEndpointId;
        return this;
    }
    public String getServiceEndpointId() {
        return this.serviceEndpointId;
    }

}

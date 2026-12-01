// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ice20201109.models;

import com.aliyun.tea.*;

public class GetMediaConnectFlowInputRequest extends TeaModel {
    /**
     * <p>The instance ID of the flow.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>34900dc6-90ec-4968-af3c-fcd87f231a5f</p>
     */
    @NameInMap("FlowId")
    public String flowId;

    /**
     * <p>Specifies whether to return the internal IP address for stream pushing. This parameter is valid only when cloud access is established through an Express Connect circuit.</p>
     * 
     * <strong>example:</strong>
     * <p>on</p>
     */
    @NameInMap("WithInternalVip")
    public String withInternalVip;

    public static GetMediaConnectFlowInputRequest build(java.util.Map<String, ?> map) throws Exception {
        GetMediaConnectFlowInputRequest self = new GetMediaConnectFlowInputRequest();
        return TeaModel.build(map, self);
    }

    public GetMediaConnectFlowInputRequest setFlowId(String flowId) {
        this.flowId = flowId;
        return this;
    }
    public String getFlowId() {
        return this.flowId;
    }

    public GetMediaConnectFlowInputRequest setWithInternalVip(String withInternalVip) {
        this.withInternalVip = withInternalVip;
        return this;
    }
    public String getWithInternalVip() {
        return this.withInternalVip;
    }

}

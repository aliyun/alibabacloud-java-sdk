// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class DeleteAgentFilesShrinkRequest extends TeaModel {
    /**
     * <p>The request parameters for deleting an agent file or directory.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("body")
    public String bodyShrink;

    /**
     * <p>The optional service endpoint ID. If omitted, the workspace of the current agent is selected. If specified, the file space of the endpoint is selected.</p>
     * 
     * <strong>example:</strong>
     * <p>se-example</p>
     */
    @NameInMap("serviceEndpointId")
    public String serviceEndpointId;

    public static DeleteAgentFilesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteAgentFilesShrinkRequest self = new DeleteAgentFilesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public DeleteAgentFilesShrinkRequest setBodyShrink(String bodyShrink) {
        this.bodyShrink = bodyShrink;
        return this;
    }
    public String getBodyShrink() {
        return this.bodyShrink;
    }

    public DeleteAgentFilesShrinkRequest setServiceEndpointId(String serviceEndpointId) {
        this.serviceEndpointId = serviceEndpointId;
        return this;
    }
    public String getServiceEndpointId() {
        return this.serviceEndpointId;
    }

}

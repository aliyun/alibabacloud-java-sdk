// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class BatchDeleteAgentFilesShrinkRequest extends TeaModel {
    /**
     * <p>The request parameters for deleting agent files or directories.</p>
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

    public static BatchDeleteAgentFilesShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        BatchDeleteAgentFilesShrinkRequest self = new BatchDeleteAgentFilesShrinkRequest();
        return TeaModel.build(map, self);
    }

    public BatchDeleteAgentFilesShrinkRequest setBodyShrink(String bodyShrink) {
        this.bodyShrink = bodyShrink;
        return this;
    }
    public String getBodyShrink() {
        return this.bodyShrink;
    }

    public BatchDeleteAgentFilesShrinkRequest setServiceEndpointId(String serviceEndpointId) {
        this.serviceEndpointId = serviceEndpointId;
        return this;
    }
    public String getServiceEndpointId() {
        return this.serviceEndpointId;
    }

}

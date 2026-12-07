// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetAgentFilePreviewRequest extends TeaModel {
    /**
     * <p>The path of the entry in the selected file space. A directory path ends with a forward slash (/).</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>/data/notes.txt</p>
     */
    @NameInMap("path")
    public String path;

    /**
     * <p>The optional service endpoint ID. If omitted, the workspace of the current agent is selected. If specified, the file space of the endpoint is selected.</p>
     * 
     * <strong>example:</strong>
     * <p>se-example</p>
     */
    @NameInMap("serviceEndpointId")
    public String serviceEndpointId;

    public static GetAgentFilePreviewRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAgentFilePreviewRequest self = new GetAgentFilePreviewRequest();
        return TeaModel.build(map, self);
    }

    public GetAgentFilePreviewRequest setPath(String path) {
        this.path = path;
        return this;
    }
    public String getPath() {
        return this.path;
    }

    public GetAgentFilePreviewRequest setServiceEndpointId(String serviceEndpointId) {
        this.serviceEndpointId = serviceEndpointId;
        return this;
    }
    public String getServiceEndpointId() {
        return this.serviceEndpointId;
    }

}

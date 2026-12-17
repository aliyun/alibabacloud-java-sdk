// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pvtz20180101.models;

import com.aliyun.tea.*;

public class AddInboundEndpointResponseBody extends TeaModel {
    /**
     * <p>The endpoint ID.</p>
     * 
     * <strong>example:</strong>
     * <p>872630462376975360</p>
     */
    @NameInMap("EndpointId")
    public String endpointId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>46973D4C-E3E4-4ABA-9190-9A9DE406C7E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static AddInboundEndpointResponseBody build(java.util.Map<String, ?> map) throws Exception {
        AddInboundEndpointResponseBody self = new AddInboundEndpointResponseBody();
        return TeaModel.build(map, self);
    }

    public AddInboundEndpointResponseBody setEndpointId(String endpointId) {
        this.endpointId = endpointId;
        return this;
    }
    public String getEndpointId() {
        return this.endpointId;
    }

    public AddInboundEndpointResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

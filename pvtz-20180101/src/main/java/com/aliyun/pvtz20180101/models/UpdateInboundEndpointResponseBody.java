// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pvtz20180101.models;

import com.aliyun.tea.*;

public class UpdateInboundEndpointResponseBody extends TeaModel {
    /**
     * <p>The unique request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0B7AD377-7E86-44A8-B9A8-53E8666E72FE</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdateInboundEndpointResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateInboundEndpointResponseBody self = new UpdateInboundEndpointResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateInboundEndpointResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

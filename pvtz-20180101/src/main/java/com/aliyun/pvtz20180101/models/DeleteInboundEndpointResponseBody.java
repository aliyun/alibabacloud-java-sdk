// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.pvtz20180101.models;

import com.aliyun.tea.*;

public class DeleteInboundEndpointResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>39CB16E5-4180-49F2-A060-23C0ECEB80D9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DeleteInboundEndpointResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteInboundEndpointResponseBody self = new DeleteInboundEndpointResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteInboundEndpointResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

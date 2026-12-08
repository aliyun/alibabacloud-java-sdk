// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class InterruptAgentSessionResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>700683DE-***-7DF9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static InterruptAgentSessionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        InterruptAgentSessionResponseBody self = new InterruptAgentSessionResponseBody();
        return TeaModel.build(map, self);
    }

    public InterruptAgentSessionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

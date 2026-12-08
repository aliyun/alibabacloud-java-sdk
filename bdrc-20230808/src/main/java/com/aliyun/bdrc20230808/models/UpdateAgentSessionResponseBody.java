// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class UpdateAgentSessionResponseBody extends TeaModel {
    /**
     * <p>The unique ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>700683DE-***-7DF9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdateAgentSessionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateAgentSessionResponseBody self = new UpdateAgentSessionResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateAgentSessionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class DeleteAgentSessionResponseBody extends TeaModel {
    /**
     * <p>The unique ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>700683DE-***-7DF9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DeleteAgentSessionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteAgentSessionResponseBody self = new DeleteAgentSessionResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteAgentSessionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

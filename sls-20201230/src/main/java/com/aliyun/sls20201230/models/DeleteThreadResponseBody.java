// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class DeleteThreadResponseBody extends TeaModel {
    /**
     * <p>The ID of the request, which is used to locate the call during troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>5B0A6B60BB6EE39764D458B5</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static DeleteThreadResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteThreadResponseBody self = new DeleteThreadResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteThreadResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class DeleteVpcConnectionResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>04F0F334-1335-436C-A1D7-6C044FE7****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DeleteVpcConnectionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteVpcConnectionResponseBody self = new DeleteVpcConnectionResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteVpcConnectionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

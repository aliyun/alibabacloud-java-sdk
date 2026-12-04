// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class DedicatedIpPoolDeleteResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>01A17B26-BE4F-59BA-BBDC-55ED3C2D9612</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DedicatedIpPoolDeleteResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DedicatedIpPoolDeleteResponseBody self = new DedicatedIpPoolDeleteResponseBody();
        return TeaModel.build(map, self);
    }

    public DedicatedIpPoolDeleteResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

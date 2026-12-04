// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class DedicatedIpPoolCreateResponseBody extends TeaModel {
    /**
     * <p>The ID of the IP address pool.</p>
     * 
     * <strong>example:</strong>
     * <p>b4f9e2a1-6c30-4d85-a072-1e9c5f407b63</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>10A1AD70-E48E-476D-98D9-39BD92193837</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DedicatedIpPoolCreateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DedicatedIpPoolCreateResponseBody self = new DedicatedIpPoolCreateResponseBody();
        return TeaModel.build(map, self);
    }

    public DedicatedIpPoolCreateResponseBody setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public DedicatedIpPoolCreateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

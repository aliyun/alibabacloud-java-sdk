// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class DedicatedIpPoolUpdateResponseBody extends TeaModel {
    /**
     * <p>The ID of the IP address pool.</p>
     * 
     * <strong>example:</strong>
     * <p>55xxxcff-ff22-4c00-854b-8997xxxxxx3a</p>
     */
    @NameInMap("Id")
    public String id;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A9724682-1A02-5B00-9644-E13F5FE95556</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DedicatedIpPoolUpdateResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DedicatedIpPoolUpdateResponseBody self = new DedicatedIpPoolUpdateResponseBody();
        return TeaModel.build(map, self);
    }

    public DedicatedIpPoolUpdateResponseBody setId(String id) {
        this.id = id;
        return this;
    }
    public String getId() {
        return this.id;
    }

    public DedicatedIpPoolUpdateResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

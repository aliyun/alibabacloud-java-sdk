// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dm20151123.models;

import com.aliyun.tea.*;

public class DedicatedIpChangeWarmupTypeResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>265120FF-FA90-51D8-9C75-9F2498941A9E</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DedicatedIpChangeWarmupTypeResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DedicatedIpChangeWarmupTypeResponseBody self = new DedicatedIpChangeWarmupTypeResponseBody();
        return TeaModel.build(map, self);
    }

    public DedicatedIpChangeWarmupTypeResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

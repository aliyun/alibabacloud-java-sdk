// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class UpdateDiskPoolResponseBody extends TeaModel {
    /**
     * <p>The order ID.</p>
     * 
     * <strong>example:</strong>
     * <p>50155660025****</p>
     */
    @NameInMap("OrderId")
    public Long orderId;

    /**
     * <p>The request ID. A request ID is returned regardless of whether the API call is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>C123F94F-4E38-19AE-942A-A8D6F44F****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdateDiskPoolResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateDiskPoolResponseBody self = new UpdateDiskPoolResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateDiskPoolResponseBody setOrderId(Long orderId) {
        this.orderId = orderId;
        return this;
    }
    public Long getOrderId() {
        return this.orderId;
    }

    public UpdateDiskPoolResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

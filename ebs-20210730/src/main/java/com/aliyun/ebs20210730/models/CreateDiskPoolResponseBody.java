// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ebs20210730.models;

import com.aliyun.tea.*;

public class CreateDiskPoolResponseBody extends TeaModel {
    /**
     * <p>The ID of the disk pool instance.</p>
     * 
     * <strong>example:</strong>
     * <p>dp-xdsssafsda</p>
     */
    @NameInMap("DiskPoolId")
    public String diskPoolId;

    /**
     * <p>The order ID.</p>
     * 
     * <strong>example:</strong>
     * <p>50155660025****</p>
     */
    @NameInMap("OrderId")
    public Long orderId;

    /**
     * <p>The request ID. This parameter is returned regardless of whether the call is successful.</p>
     * 
     * <strong>example:</strong>
     * <p>17EE62D8-064E-5404-8B0D-72122478****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static CreateDiskPoolResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateDiskPoolResponseBody self = new CreateDiskPoolResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateDiskPoolResponseBody setDiskPoolId(String diskPoolId) {
        this.diskPoolId = diskPoolId;
        return this;
    }
    public String getDiskPoolId() {
        return this.diskPoolId;
    }

    public CreateDiskPoolResponseBody setOrderId(Long orderId) {
        this.orderId = orderId;
        return this;
    }
    public Long getOrderId() {
        return this.orderId;
    }

    public CreateDiskPoolResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

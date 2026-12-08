// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class CreateModelOperatorServiceResponseBody extends TeaModel {
    /**
     * <p>The ID of the sales order generated when the model creation operator sub-service is created.</p>
     * 
     * <strong>example:</strong>
     * <p>123456789012345</p>
     */
    @NameInMap("OrderId")
    public String orderId;

    /**
     * <p>The ID of the request. You can use the ID to locate and troubleshoot the request.</p>
     * 
     * <strong>example:</strong>
     * <p>ABB39CC3-4488-4857-905D-2E4A051D0521</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The ID of the model operator service that corresponds to the sales order. The return of this ID does not indicate that the service has been activated. You can call ListModelOperatorServices to query the subsequent status.</p>
     * 
     * <strong>example:</strong>
     * <p>adbpg-mo-123456789abc</p>
     */
    @NameInMap("ServiceId")
    public String serviceId;

    public static CreateModelOperatorServiceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateModelOperatorServiceResponseBody self = new CreateModelOperatorServiceResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateModelOperatorServiceResponseBody setOrderId(String orderId) {
        this.orderId = orderId;
        return this;
    }
    public String getOrderId() {
        return this.orderId;
    }

    public CreateModelOperatorServiceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateModelOperatorServiceResponseBody setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }
    public String getServiceId() {
        return this.serviceId;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.gpdb20160503.models;

import com.aliyun.tea.*;

public class DeleteModelOperatorServiceResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>ABB39CC3-4488-4857-905D-2E4A051D0521</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The ID of the model operator service accepted for release. The return of this field does not indicate that the cleanup of underlying resources is complete.</p>
     * 
     * <strong>example:</strong>
     * <p>adbpg-mo-123456789abc</p>
     */
    @NameInMap("ServiceId")
    public String serviceId;

    public static DeleteModelOperatorServiceResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteModelOperatorServiceResponseBody self = new DeleteModelOperatorServiceResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteModelOperatorServiceResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DeleteModelOperatorServiceResponseBody setServiceId(String serviceId) {
        this.serviceId = serviceId;
        return this;
    }
    public String getServiceId() {
        return this.serviceId;
    }

}

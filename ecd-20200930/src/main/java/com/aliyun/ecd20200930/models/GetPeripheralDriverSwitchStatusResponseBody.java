// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class GetPeripheralDriverSwitchStatusResponseBody extends TeaModel {
    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>A87DBB05-653A-5E4B-B72B-5F4A1E07****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The enabling status of the peripheral driver for the queried ownership type.</p>
     * 
     * <strong>example:</strong>
     * <p>ENABLED</p>
     */
    @NameInMap("Status")
    public String status;

    public static GetPeripheralDriverSwitchStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetPeripheralDriverSwitchStatusResponseBody self = new GetPeripheralDriverSwitchStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public GetPeripheralDriverSwitchStatusResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetPeripheralDriverSwitchStatusResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class UpdatePeripheralDriverSwitchStatusResponseBody extends TeaModel {
    /**
     * <p>The unique identifier of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>A87DBB05-653A-5E4B-B72B-5F4A1E07****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdatePeripheralDriverSwitchStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdatePeripheralDriverSwitchStatusResponseBody self = new UpdatePeripheralDriverSwitchStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdatePeripheralDriverSwitchStatusResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

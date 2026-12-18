// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class DeleteDashboardResponseBody extends TeaModel {
    /**
     * <p>The unique identity of the request, used for Tracing Analysis and troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DeleteDashboardResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteDashboardResponseBody self = new DeleteDashboardResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteDashboardResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

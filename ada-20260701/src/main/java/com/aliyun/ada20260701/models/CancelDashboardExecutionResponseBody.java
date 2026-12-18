// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class CancelDashboardExecutionResponseBody extends TeaModel {
    /**
     * <p>The unique identity of the request. You can use this ID for Tracing Analysis and troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The acceptance status of the cancellation request. Valid values: <code>CANCELLED</code> (the job is still in the queue and has been directly marked as canceled locally), <code>CANCELLING</code> (the cancellation request has been accepted but termination is not yet confirmed, which includes cases where the cancellation command has been sent to the upstream data source, the job is in the result writing phase, or the queue status is undergoing concurrent transitions), and <code>ALREADY_FINISHED</code> (the job has already finished).</p>
     * 
     * <strong>example:</strong>
     * <p>CANCELLING</p>
     */
    @NameInMap("Status")
    public String status;

    public static CancelDashboardExecutionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CancelDashboardExecutionResponseBody self = new CancelDashboardExecutionResponseBody();
        return TeaModel.build(map, self);
    }

    public CancelDashboardExecutionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CancelDashboardExecutionResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

}

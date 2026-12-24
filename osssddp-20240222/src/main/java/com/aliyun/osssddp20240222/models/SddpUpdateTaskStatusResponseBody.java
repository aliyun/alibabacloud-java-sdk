// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpUpdateTaskStatusResponseBody extends TeaModel {
    /**
     * <p>The unique identifier of the request. You can use the ID to query call records.</p>
     * 
     * <strong>example:</strong>
     * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>Indicates whether the task status has been updated. A value of true indicates that the request was successfully processed.</p>
     */
    @NameInMap("Updated")
    public Boolean updated;

    public static SddpUpdateTaskStatusResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpUpdateTaskStatusResponseBody self = new SddpUpdateTaskStatusResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpUpdateTaskStatusResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public SddpUpdateTaskStatusResponseBody setUpdated(Boolean updated) {
        this.updated = updated;
        return this;
    }
    public Boolean getUpdated() {
        return this.updated;
    }

}

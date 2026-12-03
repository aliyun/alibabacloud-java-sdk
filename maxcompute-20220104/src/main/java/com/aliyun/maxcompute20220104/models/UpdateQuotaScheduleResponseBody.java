// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class UpdateQuotaScheduleResponseBody extends TeaModel {
    /**
     * <p>Returns success if the operation succeeds.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("data")
    public String data;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>0a06dfe516691014920015940e1c9d</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateQuotaScheduleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateQuotaScheduleResponseBody self = new UpdateQuotaScheduleResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateQuotaScheduleResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public UpdateQuotaScheduleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

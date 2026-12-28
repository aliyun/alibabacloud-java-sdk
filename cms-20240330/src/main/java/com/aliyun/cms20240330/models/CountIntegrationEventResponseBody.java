// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CountIntegrationEventResponseBody extends TeaModel {
    /**
     * <p>The number of access event records for the specified integration access policy over the last 24 hours. The value is <code>0</code> if no matching records are found or if the event count query fails.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("data")
    public Integer data;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>12AB34CD-56EF-4789-9ABC-0123456789AB</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static CountIntegrationEventResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CountIntegrationEventResponseBody self = new CountIntegrationEventResponseBody();
        return TeaModel.build(map, self);
    }

    public CountIntegrationEventResponseBody setData(Integer data) {
        this.data = data;
        return this;
    }
    public Integer getData() {
        return this.data;
    }

    public CountIntegrationEventResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

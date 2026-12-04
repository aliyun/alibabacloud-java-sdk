// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class RemoveQuotaRoutingRuleResponseBody extends TeaModel {
    /**
     * <p>The result returned after the routing rule is successfully deleted.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("data")
    public String data;

    /**
     * <p>The ID of the request. You can use the request ID to query request logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static RemoveQuotaRoutingRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        RemoveQuotaRoutingRuleResponseBody self = new RemoveQuotaRoutingRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public RemoveQuotaRoutingRuleResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public RemoveQuotaRoutingRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

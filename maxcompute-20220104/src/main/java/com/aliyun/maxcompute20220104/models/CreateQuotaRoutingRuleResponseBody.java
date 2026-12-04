// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CreateQuotaRoutingRuleResponseBody extends TeaModel {
    /**
     * <p>The result returned after the routing rule is successfully created.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("data")
    public String data;

    /**
     * <p>The request ID of the call, which can be used to query request logs and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>A9E5C7F4-42AC-4FFA-9019-B6B2B57983EF</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static CreateQuotaRoutingRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateQuotaRoutingRuleResponseBody self = new CreateQuotaRoutingRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateQuotaRoutingRuleResponseBody setData(String data) {
        this.data = data;
        return this;
    }
    public String getData() {
        return this.data;
    }

    public CreateQuotaRoutingRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class ApplyArchiveRuleResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>29DC0726-CDA5-5D68-9723-5F3A044CB8ED</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ApplyArchiveRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ApplyArchiveRuleResponseBody self = new ApplyArchiveRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public ApplyArchiveRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

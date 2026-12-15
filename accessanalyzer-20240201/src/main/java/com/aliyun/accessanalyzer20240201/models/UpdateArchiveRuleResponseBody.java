// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class UpdateArchiveRuleResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-E5F6-7890-ABCD-EF1234567890</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdateArchiveRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateArchiveRuleResponseBody self = new UpdateArchiveRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateArchiveRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

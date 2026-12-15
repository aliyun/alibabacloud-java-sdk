// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class DeleteArchiveRuleResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>A0D8EF11-AB34-5CD6-B7B0-2F1A0DB9C123</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DeleteArchiveRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteArchiveRuleResponseBody self = new DeleteArchiveRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteArchiveRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

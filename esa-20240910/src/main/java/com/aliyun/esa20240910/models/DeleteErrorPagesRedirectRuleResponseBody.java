// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class DeleteErrorPagesRedirectRuleResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>39572251-FB3A-5A40-A6E1-38A7AF7E2D5B</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DeleteErrorPagesRedirectRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteErrorPagesRedirectRuleResponseBody self = new DeleteErrorPagesRedirectRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteErrorPagesRedirectRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

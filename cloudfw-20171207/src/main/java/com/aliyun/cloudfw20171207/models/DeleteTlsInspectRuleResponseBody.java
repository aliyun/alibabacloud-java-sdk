// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudfw20171207.models;

import com.aliyun.tea.*;

public class DeleteTlsInspectRuleResponseBody extends TeaModel {
    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>3F2BED13-F3D0-5984-80D6-******FEA88</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static DeleteTlsInspectRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteTlsInspectRuleResponseBody self = new DeleteTlsInspectRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteTlsInspectRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

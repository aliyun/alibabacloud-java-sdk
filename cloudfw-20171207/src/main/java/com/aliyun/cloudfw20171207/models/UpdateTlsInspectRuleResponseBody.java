// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudfw20171207.models;

import com.aliyun.tea.*;

public class UpdateTlsInspectRuleResponseBody extends TeaModel {
    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>B5EE02F9<strong><strong>AA49</strong></strong>F9F8D69483C1</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdateTlsInspectRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateTlsInspectRuleResponseBody self = new UpdateTlsInspectRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateTlsInspectRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

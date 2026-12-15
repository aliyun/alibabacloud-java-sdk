// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudfw20171207.models;

import com.aliyun.tea.*;

public class CreateTlsInspectRuleResponseBody extends TeaModel {
    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>0DC783F1-B3A7-578D-8A63-*****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The ID of the TLS inspection policy.</p>
     * 
     * <strong>example:</strong>
     * <p>tir-ed0db721f9*****ab262</p>
     */
    @NameInMap("TlsInspectRuleId")
    public String tlsInspectRuleId;

    public static CreateTlsInspectRuleResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateTlsInspectRuleResponseBody self = new CreateTlsInspectRuleResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateTlsInspectRuleResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateTlsInspectRuleResponseBody setTlsInspectRuleId(String tlsInspectRuleId) {
        this.tlsInspectRuleId = tlsInspectRuleId;
        return this;
    }
    public String getTlsInspectRuleId() {
        return this.tlsInspectRuleId;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetEscalationPolicyResponseBody extends TeaModel {
    @NameInMap("escalationPolicy")
    public IncidentEscalationPolicyForView escalationPolicy;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>01A1D000-2A3B-1C4D-8E5F-0123456789AB</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetEscalationPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetEscalationPolicyResponseBody self = new GetEscalationPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public GetEscalationPolicyResponseBody setEscalationPolicy(IncidentEscalationPolicyForView escalationPolicy) {
        this.escalationPolicy = escalationPolicy;
        return this;
    }
    public IncidentEscalationPolicyForView getEscalationPolicy() {
        return this.escalationPolicy;
    }

    public GetEscalationPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

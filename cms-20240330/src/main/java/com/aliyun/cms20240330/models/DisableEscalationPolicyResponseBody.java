// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DisableEscalationPolicyResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>01A2BC34-56DE-4789-ABCD-EF0123456789</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The ID of the successfully disabled upgrade policy, which is the same as the <code>uuid</code> in the request path.</p>
     * 
     * <strong>example:</strong>
     * <p>7c4f2a19b6e84d50a3f18c2790d5e6ba</p>
     */
    @NameInMap("uuid")
    public String uuid;

    public static DisableEscalationPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DisableEscalationPolicyResponseBody self = new DisableEscalationPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public DisableEscalationPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DisableEscalationPolicyResponseBody setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}

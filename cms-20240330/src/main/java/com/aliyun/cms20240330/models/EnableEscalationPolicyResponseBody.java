// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnableEscalationPolicyResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>7C3A12F0-2B56-4C81-9E43-11D9B234568A</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The ID of the enabled upgrade policy, which is the same as the <code>uuid</code> in the request path.</p>
     * 
     * <strong>example:</strong>
     * <p>3f0a78b27c2d4e93a6f1d0c5b8e24719</p>
     */
    @NameInMap("uuid")
    public String uuid;

    public static EnableEscalationPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        EnableEscalationPolicyResponseBody self = new EnableEscalationPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public EnableEscalationPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public EnableEscalationPolicyResponseBody setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}

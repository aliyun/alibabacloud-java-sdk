// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateEscalationPolicyResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>65bc0aeb-26e8-41c0-aaa2-a29ed69eb445</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The unique identifier of the newly created event escalation policy.</p>
     * 
     * <strong>example:</strong>
     * <p>a3726fb9a9a84c7ebf09c5a034d12e86</p>
     */
    @NameInMap("uuid")
    public String uuid;

    public static CreateEscalationPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateEscalationPolicyResponseBody self = new CreateEscalationPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateEscalationPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateEscalationPolicyResponseBody setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}

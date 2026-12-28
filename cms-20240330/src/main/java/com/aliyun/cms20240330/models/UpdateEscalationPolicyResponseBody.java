// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateEscalationPolicyResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>4D7A5C31-8E26-4B60-9F35-0AC172BD4E98</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The ID of the updated incident escalation policy. The value is the same as the <code>uuid</code> in the request path.</p>
     * 
     * <strong>example:</strong>
     * <p>7db18a2c4e59473ea15c9b678203df40</p>
     */
    @NameInMap("uuid")
    public String uuid;

    public static UpdateEscalationPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateEscalationPolicyResponseBody self = new UpdateEscalationPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateEscalationPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateEscalationPolicyResponseBody setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}

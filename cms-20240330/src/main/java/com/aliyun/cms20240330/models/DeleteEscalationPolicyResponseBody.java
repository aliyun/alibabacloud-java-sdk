// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteEscalationPolicyResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>6D9E4B18-C2A7-41F0-88B5-4E3D6CC1A280</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The ID of the deleted escalation policy, which is the same as the <code>uuid</code> in the request.</p>
     * 
     * <strong>example:</strong>
     * <p>e317cd2170444fb187523ae50a9a690c</p>
     */
    @NameInMap("uuid")
    public String uuid;

    public static DeleteEscalationPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteEscalationPolicyResponseBody self = new DeleteEscalationPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteEscalationPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public DeleteEscalationPolicyResponseBody setUuid(String uuid) {
        this.uuid = uuid;
        return this;
    }
    public String getUuid() {
        return this.uuid;
    }

}

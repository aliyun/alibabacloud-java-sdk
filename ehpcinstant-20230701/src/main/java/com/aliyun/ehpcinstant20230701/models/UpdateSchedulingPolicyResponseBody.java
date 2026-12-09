// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ehpcinstant20230701.models;

import com.aliyun.tea.*;

public class UpdateSchedulingPolicyResponseBody extends TeaModel {
    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>896D338C-E4F4-41EC-A154-D605E5DE****</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static UpdateSchedulingPolicyResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateSchedulingPolicyResponseBody self = new UpdateSchedulingPolicyResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateSchedulingPolicyResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

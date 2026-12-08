// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class ArchiveAgentSessionResponseBody extends TeaModel {
    /**
     * <p>The unique ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>700683DE-***-7DF9</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ArchiveAgentSessionResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ArchiveAgentSessionResponseBody self = new ArchiveAgentSessionResponseBody();
        return TeaModel.build(map, self);
    }

    public ArchiveAgentSessionResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

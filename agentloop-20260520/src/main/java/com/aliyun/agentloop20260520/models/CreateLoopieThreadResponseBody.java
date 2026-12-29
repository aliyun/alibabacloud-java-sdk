// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class CreateLoopieThreadResponseBody extends TeaModel {
    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>A1B2C3D4-1234-5678-90AB-CDEF12345678</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The ID of the new session. Pass this value when you call CreateChat to send a message.</p>
     * 
     * <strong>example:</strong>
     * <p>thread-abc123</p>
     */
    @NameInMap("threadId")
    public String threadId;

    public static CreateLoopieThreadResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateLoopieThreadResponseBody self = new CreateLoopieThreadResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateLoopieThreadResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateLoopieThreadResponseBody setThreadId(String threadId) {
        this.threadId = threadId;
        return this;
    }
    public String getThreadId() {
        return this.threadId;
    }

}

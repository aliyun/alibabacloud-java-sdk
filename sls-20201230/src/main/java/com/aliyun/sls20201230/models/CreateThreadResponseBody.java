// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateThreadResponseBody extends TeaModel {
    /**
     * <p>The ID of the request, which is used to locate the call during troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>5B0A6B60BB6EE39764D458B5</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>The ID of the newly created thread. It is used when you initiate a conversation by calling CreateChat, or when you query, modify, or delete the thread.</p>
     * 
     * <strong>example:</strong>
     * <p>thread-tiirv9-irwdoal8t4rm</p>
     */
    @NameInMap("threadId")
    public String threadId;

    public static CreateThreadResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateThreadResponseBody self = new CreateThreadResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateThreadResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public CreateThreadResponseBody setThreadId(String threadId) {
        this.threadId = threadId;
        return this;
    }
    public String getThreadId() {
        return this.threadId;
    }

}

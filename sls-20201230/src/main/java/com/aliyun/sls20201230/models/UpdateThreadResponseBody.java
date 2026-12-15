// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class UpdateThreadResponseBody extends TeaModel {
    /**
     * <p>The ID of the request. You can use this ID to locate the call for troubleshooting.</p>
     * 
     * <strong>example:</strong>
     * <p>5B0A6B60BB6EE39764D458B5</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>thread-tiirv9-irwdoal8t4rm</p>
     */
    @NameInMap("threadId")
    public String threadId;

    /**
     * <p>The version number of the thread after the update.</p>
     * 
     * <strong>example:</strong>
     * <p>4</p>
     */
    @NameInMap("version")
    public Long version;

    public static UpdateThreadResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateThreadResponseBody self = new UpdateThreadResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateThreadResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public UpdateThreadResponseBody setThreadId(String threadId) {
        this.threadId = threadId;
        return this;
    }
    public String getThreadId() {
        return this.threadId;
    }

    public UpdateThreadResponseBody setVersion(Long version) {
        this.version = version;
        return this;
    }
    public Long getVersion() {
        return this.version;
    }

}

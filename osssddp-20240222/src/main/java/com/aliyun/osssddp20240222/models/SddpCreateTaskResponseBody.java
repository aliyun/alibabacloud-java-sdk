// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpCreateTaskResponseBody extends TeaModel {
    /**
     * <p>The ID of the detection task returned after the task is created. If the task already exists, the ID of the existing task is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>452801</p>
     */
    @NameInMap("Content")
    public Long content;

    /**
     * <p>The unique identifier of the request. You can use this ID to query the call history.</p>
     * 
     * <strong>example:</strong>
     * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SddpCreateTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpCreateTaskResponseBody self = new SddpCreateTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpCreateTaskResponseBody setContent(Long content) {
        this.content = content;
        return this;
    }
    public Long getContent() {
        return this.content;
    }

    public SddpCreateTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

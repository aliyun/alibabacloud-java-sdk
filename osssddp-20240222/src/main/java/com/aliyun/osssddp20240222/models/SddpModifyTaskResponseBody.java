// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpModifyTaskResponseBody extends TeaModel {
    /**
     * <p>The ID of the successfully modified identification task.</p>
     * 
     * <strong>example:</strong>
     * <p>452801</p>
     */
    @NameInMap("Content")
    public Long content;

    /**
     * <p>The unique identifier of the request. You can use this ID to query call records.</p>
     * 
     * <strong>example:</strong>
     * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SddpModifyTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpModifyTaskResponseBody self = new SddpModifyTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpModifyTaskResponseBody setContent(Long content) {
        this.content = content;
        return this;
    }
    public Long getContent() {
        return this.content;
    }

    public SddpModifyTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

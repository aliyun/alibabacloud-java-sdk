// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.osssddp20240222.models;

import com.aliyun.tea.*;

public class SddpDeleteTaskResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the deletion request is processed. A value of true indicates that the corresponding task is deleted or did not exist.</p>
     */
    @NameInMap("Deleted")
    public Boolean deleted;

    /**
     * <p>The unique ID of the request. You can use this ID to query call records.</p>
     * 
     * <strong>example:</strong>
     * <p>7C1D2A98-8B6C-4213-9139-861EDF84EE39</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static SddpDeleteTaskResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SddpDeleteTaskResponseBody self = new SddpDeleteTaskResponseBody();
        return TeaModel.build(map, self);
    }

    public SddpDeleteTaskResponseBody setDeleted(Boolean deleted) {
        this.deleted = deleted;
        return this;
    }
    public Boolean getDeleted() {
        return this.deleted;
    }

    public SddpDeleteTaskResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

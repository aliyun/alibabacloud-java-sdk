// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class DeletePipelineDraftResponseBody extends TeaModel {
    /**
     * <p>Indicates whether a record was actually deleted. A value of true indicates that the record was deleted. A value of false indicates that the draft did not originally exist.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("deleted")
    public Boolean deleted;

    /**
     * <p>The request ID used to trace the call.</p>
     * 
     * <strong>example:</strong>
     * <p>9ACFB10A-1B2C-4D4E-8F60-0123456789AB</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static DeletePipelineDraftResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeletePipelineDraftResponseBody self = new DeletePipelineDraftResponseBody();
        return TeaModel.build(map, self);
    }

    public DeletePipelineDraftResponseBody setDeleted(Boolean deleted) {
        this.deleted = deleted;
        return this;
    }
    public Boolean getDeleted() {
        return this.deleted;
    }

    public DeletePipelineDraftResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

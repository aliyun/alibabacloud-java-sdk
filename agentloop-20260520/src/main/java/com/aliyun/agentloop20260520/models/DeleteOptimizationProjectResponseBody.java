// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class DeleteOptimizationProjectResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the deletion operation is completed.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("deleted")
    public Boolean deleted;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9ACFB10A-1B2C-3D4E-5F6A-7B8C9D0E1F2A</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static DeleteOptimizationProjectResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteOptimizationProjectResponseBody self = new DeleteOptimizationProjectResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteOptimizationProjectResponseBody setDeleted(Boolean deleted) {
        this.deleted = deleted;
        return this;
    }
    public Boolean getDeleted() {
        return this.deleted;
    }

    public DeleteOptimizationProjectResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

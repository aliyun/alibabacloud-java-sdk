// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class DeleteGymResponseBody extends TeaModel {
    /**
     * <p>Indicates whether the deletion was successful or the target no longer exists. A value of true is returned in both cases.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("deleted")
    public Boolean deleted;

    /**
     * <p>The ID of the deleted gym.</p>
     * 
     * <strong>example:</strong>
     * <p>550e8400-e29b-41d4-a716-446655440001</p>
     */
    @NameInMap("gymId")
    public String gymId;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9ACFB10A-1B2C-4D4E-8F6A-7B8C9D0E1F2A</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static DeleteGymResponseBody build(java.util.Map<String, ?> map) throws Exception {
        DeleteGymResponseBody self = new DeleteGymResponseBody();
        return TeaModel.build(map, self);
    }

    public DeleteGymResponseBody setDeleted(Boolean deleted) {
        this.deleted = deleted;
        return this;
    }
    public Boolean getDeleted() {
        return this.deleted;
    }

    public DeleteGymResponseBody setGymId(String gymId) {
        this.gymId = gymId;
        return this;
    }
    public String getGymId() {
        return this.gymId;
    }

    public DeleteGymResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

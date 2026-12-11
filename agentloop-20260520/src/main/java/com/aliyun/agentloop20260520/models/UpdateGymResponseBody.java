// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class UpdateGymResponseBody extends TeaModel {
    /**
     * <p>The updated gym resource. The assets are omitted.</p>
     */
    @NameInMap("gym")
    public Gym gym;

    /**
     * <p>The ID of the request.</p>
     * 
     * <strong>example:</strong>
     * <p>9ACFB10A-1B2C-4D4E-8F6A-7B8C9D0E1F2A</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static UpdateGymResponseBody build(java.util.Map<String, ?> map) throws Exception {
        UpdateGymResponseBody self = new UpdateGymResponseBody();
        return TeaModel.build(map, self);
    }

    public UpdateGymResponseBody setGym(Gym gym) {
        this.gym = gym;
        return this;
    }
    public Gym getGym() {
        return this.gym;
    }

    public UpdateGymResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

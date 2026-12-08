// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class CreateGymResponseBody extends TeaModel {
    /**
     * <p>The pre-built gym resource.</p>
     */
    @NameInMap("gym")
    public Gym gym;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>9ACFB10A-1B2C-4D4E-8F6A-7B8C9D0E1F2A</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static CreateGymResponseBody build(java.util.Map<String, ?> map) throws Exception {
        CreateGymResponseBody self = new CreateGymResponseBody();
        return TeaModel.build(map, self);
    }

    public CreateGymResponseBody setGym(Gym gym) {
        this.gym = gym;
        return this;
    }
    public Gym getGym() {
        return this.gym;
    }

    public CreateGymResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

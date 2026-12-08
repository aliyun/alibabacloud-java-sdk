// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GetGymResponseBody extends TeaModel {
    /**
     * <p>The gym details. The asset snapshot content is returned based on the value of the includeAssets parameter.</p>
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

    public static GetGymResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetGymResponseBody self = new GetGymResponseBody();
        return TeaModel.build(map, self);
    }

    public GetGymResponseBody setGym(Gym gym) {
        this.gym = gym;
        return this;
    }
    public Gym getGym() {
        return this.gym;
    }

    public GetGymResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

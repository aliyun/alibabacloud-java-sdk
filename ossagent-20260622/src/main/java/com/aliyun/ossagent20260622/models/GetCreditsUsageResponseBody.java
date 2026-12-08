// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ossagent20260622.models;

import com.aliyun.tea.*;

public class GetCreditsUsageResponseBody extends TeaModel {
    /**
     * <p>The monthly cumulative credits usage.</p>
     * 
     * <strong>example:</strong>
     * <p>13721.15</p>
     */
    @NameInMap("credits")
    public Double credits;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>UUID</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static GetCreditsUsageResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCreditsUsageResponseBody self = new GetCreditsUsageResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCreditsUsageResponseBody setCredits(Double credits) {
        this.credits = credits;
        return this;
    }
    public Double getCredits() {
        return this.credits;
    }

    public GetCreditsUsageResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

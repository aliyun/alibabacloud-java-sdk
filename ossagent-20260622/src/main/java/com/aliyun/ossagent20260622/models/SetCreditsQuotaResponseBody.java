// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ossagent20260622.models;

import com.aliyun.tea.*;

public class SetCreditsQuotaResponseBody extends TeaModel {
    /**
     * <p>The monthly OSS Agent Credits usage quota configuration for the Alibaba Cloud account.</p>
     * 
     * <strong>example:</strong>
     * <p>1500</p>
     */
    @NameInMap("quota")
    public Long quota;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>UUID</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static SetCreditsQuotaResponseBody build(java.util.Map<String, ?> map) throws Exception {
        SetCreditsQuotaResponseBody self = new SetCreditsQuotaResponseBody();
        return TeaModel.build(map, self);
    }

    public SetCreditsQuotaResponseBody setQuota(Long quota) {
        this.quota = quota;
        return this;
    }
    public Long getQuota() {
        return this.quota;
    }

    public SetCreditsQuotaResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

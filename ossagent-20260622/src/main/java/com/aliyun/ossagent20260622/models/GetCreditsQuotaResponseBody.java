// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ossagent20260622.models;

import com.aliyun.tea.*;

public class GetCreditsQuotaResponseBody extends TeaModel {
    /**
     * <p>The monthly Credits usage quota configuration for the OSS Agent Alibaba Cloud account.</p>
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

    public static GetCreditsQuotaResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetCreditsQuotaResponseBody self = new GetCreditsQuotaResponseBody();
        return TeaModel.build(map, self);
    }

    public GetCreditsQuotaResponseBody setQuota(Long quota) {
        this.quota = quota;
        return this;
    }
    public Long getQuota() {
        return this.quota;
    }

    public GetCreditsQuotaResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

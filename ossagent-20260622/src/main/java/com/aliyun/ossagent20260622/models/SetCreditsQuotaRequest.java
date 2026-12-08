// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ossagent20260622.models;

import com.aliyun.tea.*;

public class SetCreditsQuotaRequest extends TeaModel {
    /**
     * <p>The monthly OSS Agent Credits usage quota configuration for the Alibaba Cloud account.</p>
     * 
     * <strong>example:</strong>
     * <p>1500</p>
     */
    @NameInMap("quota")
    public Long quota;

    public static SetCreditsQuotaRequest build(java.util.Map<String, ?> map) throws Exception {
        SetCreditsQuotaRequest self = new SetCreditsQuotaRequest();
        return TeaModel.build(map, self);
    }

    public SetCreditsQuotaRequest setQuota(Long quota) {
        this.quota = quota;
        return this;
    }
    public Long getQuota() {
        return this.quota;
    }

}

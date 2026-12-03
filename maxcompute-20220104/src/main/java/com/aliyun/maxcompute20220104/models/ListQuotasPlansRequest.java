// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListQuotasPlansRequest extends TeaModel {
    /**
     * <p>The destination region ID. If Settings are not specified, the contextual region of the current invoke is used.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-beijing</p>
     */
    @NameInMap("region")
    public String region;

    /**
     * <p>The tenant ID. If Settings are not specified, the contextual tenant of the current invoke is used.</p>
     * 
     * <strong>example:</strong>
     * <p>478403690625249</p>
     */
    @NameInMap("tenantId")
    public String tenantId;

    public static ListQuotasPlansRequest build(java.util.Map<String, ?> map) throws Exception {
        ListQuotasPlansRequest self = new ListQuotasPlansRequest();
        return TeaModel.build(map, self);
    }

    public ListQuotasPlansRequest setRegion(String region) {
        this.region = region;
        return this;
    }
    public String getRegion() {
        return this.region;
    }

    public ListQuotasPlansRequest setTenantId(String tenantId) {
        this.tenantId = tenantId;
        return this;
    }
    public String getTenantId() {
        return this.tenantId;
    }

}

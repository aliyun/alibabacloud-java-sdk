// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class LeadsDetailRequest extends TeaModel {
    /**
     * <p>The lead ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12321</p>
     */
    @NameInMap("LeadsId")
    public Long leadsId;

    public static LeadsDetailRequest build(java.util.Map<String, ?> map) throws Exception {
        LeadsDetailRequest self = new LeadsDetailRequest();
        return TeaModel.build(map, self);
    }

    public LeadsDetailRequest setLeadsId(Long leadsId) {
        this.leadsId = leadsId;
        return this;
    }
    public Long getLeadsId() {
        return this.leadsId;
    }

}

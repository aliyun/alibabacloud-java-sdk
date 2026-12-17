// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agency20250227.models;

import com.aliyun.tea.*;

public class LeadsProcessRecordsRequest extends TeaModel {
    /**
     * <p>The ID of the lead. This parameter is required.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12321</p>
     */
    @NameInMap("LeadsId")
    public Long leadsId;

    public static LeadsProcessRecordsRequest build(java.util.Map<String, ?> map) throws Exception {
        LeadsProcessRecordsRequest self = new LeadsProcessRecordsRequest();
        return TeaModel.build(map, self);
    }

    public LeadsProcessRecordsRequest setLeadsId(Long leadsId) {
        this.leadsId = leadsId;
        return this;
    }
    public Long getLeadsId() {
        return this.leadsId;
    }

}

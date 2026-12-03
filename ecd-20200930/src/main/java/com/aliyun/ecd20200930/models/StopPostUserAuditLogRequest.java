// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class StopPostUserAuditLogRequest extends TeaModel {
    /**
     * <p>The region ID of Simple Log Service (SLS) used for user audit log delivery.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("SlsRegionId")
    public String slsRegionId;

    public static StopPostUserAuditLogRequest build(java.util.Map<String, ?> map) throws Exception {
        StopPostUserAuditLogRequest self = new StopPostUserAuditLogRequest();
        return TeaModel.build(map, self);
    }

    public StopPostUserAuditLogRequest setSlsRegionId(String slsRegionId) {
        this.slsRegionId = slsRegionId;
        return this;
    }
    public String getSlsRegionId() {
        return this.slsRegionId;
    }

}

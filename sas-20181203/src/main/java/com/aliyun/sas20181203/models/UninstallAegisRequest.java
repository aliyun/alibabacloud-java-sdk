// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UninstallAegisRequest extends TeaModel {
    /**
     * <p>The reason for performing the current operation.</p>
     * 
     * <strong>example:</strong>
     * <p>already config in another way</p>
     */
    @NameInMap("Reason")
    public String reason;

    /**
     * <p>The list of UUIDs of the client machines to uninstall. Separate multiple UUIDs with commas.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>f56406cb-916d-42db-b6f7-2ff79e34****</p>
     */
    @NameInMap("Uuids")
    public String uuids;

    public static UninstallAegisRequest build(java.util.Map<String, ?> map) throws Exception {
        UninstallAegisRequest self = new UninstallAegisRequest();
        return TeaModel.build(map, self);
    }

    public UninstallAegisRequest setReason(String reason) {
        this.reason = reason;
        return this;
    }
    public String getReason() {
        return this.reason;
    }

    public UninstallAegisRequest setUuids(String uuids) {
        this.uuids = uuids;
        return this;
    }
    public String getUuids() {
        return this.uuids;
    }

}

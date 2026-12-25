// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListAegisForLingjunStatusRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The list of UUIDs that uniquely identify Lingjun bare metal instances.</p>
     * <p>This parameter is required. If this parameter is not provided, the service returns an HTTP 400 fault with the error message &quot;illegal parameter, param is uuids&quot;.</p>
     */
    @NameInMap("Uuids")
    public java.util.List<String> uuids;

    public static ListAegisForLingjunStatusRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAegisForLingjunStatusRequest self = new ListAegisForLingjunStatusRequest();
        return TeaModel.build(map, self);
    }

    public ListAegisForLingjunStatusRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ListAegisForLingjunStatusRequest setUuids(java.util.List<String> uuids) {
        this.uuids = uuids;
        return this;
    }
    public java.util.List<String> getUuids() {
        return this.uuids;
    }

}

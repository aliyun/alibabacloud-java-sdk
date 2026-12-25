// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListAegisForLingjunStatusShrinkRequest extends TeaModel {
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The list of UUIDs that uniquely identify Lingjun bare metal instances.</p>
     * <p>This parameter is required. If this parameter is not provided, the service returns an HTTP 400 fault with the error message &quot;illegal parameter, param is uuids&quot;.</p>
     */
    @NameInMap("Uuids")
    public String uuidsShrink;

    public static ListAegisForLingjunStatusShrinkRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAegisForLingjunStatusShrinkRequest self = new ListAegisForLingjunStatusShrinkRequest();
        return TeaModel.build(map, self);
    }

    public ListAegisForLingjunStatusShrinkRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    public ListAegisForLingjunStatusShrinkRequest setUuidsShrink(String uuidsShrink) {
        this.uuidsShrink = uuidsShrink;
        return this;
    }
    public String getUuidsShrink() {
        return this.uuidsShrink;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListAegisForLingjunStatusShrinkRequest extends TeaModel {
    /**
     * <p>The ID of the member accounts (Alibaba Cloud account) in the resource folder. You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    /**
     * <p>The list of universally unique identifiers (UUIDs) of Lingjun bare metal instances. This parameter is required. If this parameter is not specified, the service returns HTTP 400 with the error message: illegal parameter, param is uuids.</p>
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

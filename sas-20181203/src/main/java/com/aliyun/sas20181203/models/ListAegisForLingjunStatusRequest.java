// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListAegisForLingjunStatusRequest extends TeaModel {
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

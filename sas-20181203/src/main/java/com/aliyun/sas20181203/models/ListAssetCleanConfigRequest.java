// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListAssetCleanConfigRequest extends TeaModel {
    /**
     * <p>The ID of the member accounts in the resource folder. The member accounts are Alibaba Cloud accounts. You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to query the value of this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static ListAssetCleanConfigRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAssetCleanConfigRequest self = new ListAssetCleanConfigRequest();
        return TeaModel.build(map, self);
    }

    public ListAssetCleanConfigRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}

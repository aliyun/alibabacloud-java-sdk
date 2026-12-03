// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeWebLockTotalFileChangeCountRequest extends TeaModel {
    /**
     * <p>The ID of the member accounts in the resource folder. The member accounts are Alibaba Cloud accounts. You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to query this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeWebLockTotalFileChangeCountRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeWebLockTotalFileChangeCountRequest self = new DescribeWebLockTotalFileChangeCountRequest();
        return TeaModel.build(map, self);
    }

    public DescribeWebLockTotalFileChangeCountRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}

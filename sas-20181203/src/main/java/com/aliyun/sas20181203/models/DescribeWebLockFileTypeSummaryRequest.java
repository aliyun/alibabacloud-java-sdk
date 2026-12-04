// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeWebLockFileTypeSummaryRequest extends TeaModel {
    /**
     * <p>The ID of the member account in the resource directory (Alibaba Cloud account).
     * You can call the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeWebLockFileTypeSummaryRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeWebLockFileTypeSummaryRequest self = new DescribeWebLockFileTypeSummaryRequest();
        return TeaModel.build(map, self);
    }

    public DescribeWebLockFileTypeSummaryRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}

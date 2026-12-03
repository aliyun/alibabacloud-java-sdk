// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DescribeUserBackupMachinesRequest extends TeaModel {
    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>Invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DescribeUserBackupMachinesRequest build(java.util.Map<String, ?> map) throws Exception {
        DescribeUserBackupMachinesRequest self = new DescribeUserBackupMachinesRequest();
        return TeaModel.build(map, self);
    }

    public DescribeUserBackupMachinesRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}

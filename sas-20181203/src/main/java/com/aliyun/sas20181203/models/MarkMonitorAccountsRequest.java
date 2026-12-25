// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class MarkMonitorAccountsRequest extends TeaModel {
    /**
     * <p>The IDs of the member accounts.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>131331822340XXXX,140649175187XXXX</p>
     */
    @NameInMap("AccountIds")
    public String accountIds;

    /**
     * <p>The ID of the member accounts (Alibaba Cloud account) in the resource folder.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static MarkMonitorAccountsRequest build(java.util.Map<String, ?> map) throws Exception {
        MarkMonitorAccountsRequest self = new MarkMonitorAccountsRequest();
        return TeaModel.build(map, self);
    }

    public MarkMonitorAccountsRequest setAccountIds(String accountIds) {
        this.accountIds = accountIds;
        return this;
    }
    public String getAccountIds() {
        return this.accountIds;
    }

    public MarkMonitorAccountsRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}

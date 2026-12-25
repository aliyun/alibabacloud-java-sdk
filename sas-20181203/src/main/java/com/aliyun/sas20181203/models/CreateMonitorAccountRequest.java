// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class CreateMonitorAccountRequest extends TeaModel {
    /**
     * <p>The list of member account IDs in the resource directory.</p>
     * <blockquote>
     * <p>You can call the <a href="~~ListAccountsInResourceDirectory~~">ListAccountsInResourceDirectory</a> operation to obtain member account IDs. Separate multiple member account IDs with commas (,). The list of member accounts is fully replaced based on the specified list. If you do not specify this parameter, the existing list of member accounts is cleared.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>1026780160******,1457515594******</p>
     */
    @NameInMap("AccountIds")
    public String accountIds;

    /**
     * <p>The ID of the member accounts (Alibaba Cloud account) in the resource folder.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain the value of this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static CreateMonitorAccountRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateMonitorAccountRequest self = new CreateMonitorAccountRequest();
        return TeaModel.build(map, self);
    }

    public CreateMonitorAccountRequest setAccountIds(String accountIds) {
        this.accountIds = accountIds;
        return this;
    }
    public String getAccountIds() {
        return this.accountIds;
    }

    public CreateMonitorAccountRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}

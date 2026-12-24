// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteMonitorAccountRequest extends TeaModel {
    /**
     * <p>The ID of the member account that you want to delete from the Security Center monitoring account list.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain the list of member accounts IDs that are managed by Security Center.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1840517068******</p>
     */
    @NameInMap("AccountId")
    public String accountId;

    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DeleteMonitorAccountRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteMonitorAccountRequest self = new DeleteMonitorAccountRequest();
        return TeaModel.build(map, self);
    }

    public DeleteMonitorAccountRequest setAccountId(String accountId) {
        this.accountId = accountId;
        return this;
    }
    public String getAccountId() {
        return this.accountId;
    }

    public DeleteMonitorAccountRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}

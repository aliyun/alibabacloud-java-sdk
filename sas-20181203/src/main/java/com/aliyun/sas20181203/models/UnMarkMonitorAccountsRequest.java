// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class UnMarkMonitorAccountsRequest extends TeaModel {
    /**
     * <p>The IDs of the member accounts.</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~ListAccountsInResourceDirectory~~">ListAccountsInResourceDirectory</a> operation to obtain the IDs of the member accounts.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>125267953644XXXX,125807832682XXXX</p>
     */
    @NameInMap("AccountIds")
    public String accountIds;

    public static UnMarkMonitorAccountsRequest build(java.util.Map<String, ?> map) throws Exception {
        UnMarkMonitorAccountsRequest self = new UnMarkMonitorAccountsRequest();
        return TeaModel.build(map, self);
    }

    public UnMarkMonitorAccountsRequest setAccountIds(String accountIds) {
        this.accountIds = accountIds;
        return this;
    }
    public String getAccountIds() {
        return this.accountIds;
    }

}

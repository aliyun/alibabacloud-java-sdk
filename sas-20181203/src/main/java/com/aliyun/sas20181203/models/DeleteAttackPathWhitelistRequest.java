// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class DeleteAttackPathWhitelistRequest extends TeaModel {
    /**
     * <p>The ID of the attack path whitelist.</p>
     * <blockquote>
     * <p>You can call the <a href="~~ListAttackPathWhitelist~~">ListAttackPathWhitelist</a> operation to query the attack path whitelist ID.</p>
     * </blockquote>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>apwl-b33dec0acf9b42aabde032d656c0****</p>
     */
    @NameInMap("AttackPathWhitelistId")
    public String attackPathWhitelistId;

    /**
     * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
     * <blockquote>
     * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
     * </blockquote>
     * 
     * <strong>example:</strong>
     * <p>127608589417****</p>
     */
    @NameInMap("ResourceDirectoryAccountId")
    public Long resourceDirectoryAccountId;

    public static DeleteAttackPathWhitelistRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteAttackPathWhitelistRequest self = new DeleteAttackPathWhitelistRequest();
        return TeaModel.build(map, self);
    }

    public DeleteAttackPathWhitelistRequest setAttackPathWhitelistId(String attackPathWhitelistId) {
        this.attackPathWhitelistId = attackPathWhitelistId;
        return this;
    }
    public String getAttackPathWhitelistId() {
        return this.attackPathWhitelistId;
    }

    public DeleteAttackPathWhitelistRequest setResourceDirectoryAccountId(Long resourceDirectoryAccountId) {
        this.resourceDirectoryAccountId = resourceDirectoryAccountId;
        return this;
    }
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

}

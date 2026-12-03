// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class GetAttackPathWhitelistRequest extends TeaModel {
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

    public static GetAttackPathWhitelistRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAttackPathWhitelistRequest self = new GetAttackPathWhitelistRequest();
        return TeaModel.build(map, self);
    }

    public GetAttackPathWhitelistRequest setAttackPathWhitelistId(String attackPathWhitelistId) {
        this.attackPathWhitelistId = attackPathWhitelistId;
        return this;
    }
    public String getAttackPathWhitelistId() {
        return this.attackPathWhitelistId;
    }

}

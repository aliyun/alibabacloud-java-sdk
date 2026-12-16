// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ModifyMonitorAccountsModeRequest extends TeaModel {
    /**
     * <p>The list of IDs of member accounts (Alibaba Cloud account UIDs) for which to modify the policy pattern. Separate multiple IDs with commas. This parameter is required. If this parameter is empty, IllegalAccountIds is returned. The accounts must be managed. Otherwise, AccountIdNotInResourceDirectory is returned. You can call the ListAccountsInResourceDirectory operation to obtain the IDs of member accounts.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1026780160******,1457515594******</p>
     */
    @NameInMap("AccountIds")
    public String accountIds;

    /**
     * <p>The policy mode. This parameter is required. Valid values:</p>
     * <ul>
     * <li><strong>0</strong>: CUSTOM (custom mode).</li>
     * <li><strong>1</strong>: INHERITED (inherited mode).
     * If you specify other values, IllegalAccountMode is returned. The default value for newly managed accounts is 0 (custom). The mode values are saved in batches by account and returned by query operations.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>0</p>
     */
    @NameInMap("Mode")
    public Integer mode;

    public static ModifyMonitorAccountsModeRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyMonitorAccountsModeRequest self = new ModifyMonitorAccountsModeRequest();
        return TeaModel.build(map, self);
    }

    public ModifyMonitorAccountsModeRequest setAccountIds(String accountIds) {
        this.accountIds = accountIds;
        return this;
    }
    public String getAccountIds() {
        return this.accountIds;
    }

    public ModifyMonitorAccountsModeRequest setMode(Integer mode) {
        this.mode = mode;
        return this;
    }
    public Integer getMode() {
        return this.mode;
    }

}

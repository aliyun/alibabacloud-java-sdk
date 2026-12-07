// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eds_user20210308.models;

import com.aliyun.tea.*;

public class ModifyUserLoginPolicyOrderRequest extends TeaModel {
    /**
     * <p>The business channel.</p>
     * 
     * <strong>example:</strong>
     * <p>ENTERPRISE</p>
     */
    @NameInMap("BusinessChannel")
    public String businessChannel;

    /**
     * <p>The list of logon policy IDs arranged in the target order.</p>
     */
    @NameInMap("PolicyIds")
    public java.util.List<String> policyIds;

    public static ModifyUserLoginPolicyOrderRequest build(java.util.Map<String, ?> map) throws Exception {
        ModifyUserLoginPolicyOrderRequest self = new ModifyUserLoginPolicyOrderRequest();
        return TeaModel.build(map, self);
    }

    public ModifyUserLoginPolicyOrderRequest setBusinessChannel(String businessChannel) {
        this.businessChannel = businessChannel;
        return this;
    }
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    public ModifyUserLoginPolicyOrderRequest setPolicyIds(java.util.List<String> policyIds) {
        this.policyIds = policyIds;
        return this;
    }
    public java.util.List<String> getPolicyIds() {
        return this.policyIds;
    }

}

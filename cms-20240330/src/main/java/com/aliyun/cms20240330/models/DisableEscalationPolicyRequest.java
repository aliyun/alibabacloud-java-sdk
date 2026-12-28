// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DisableEscalationPolicyRequest extends TeaModel {
    /**
     * <p>The name of the workspace where the upgrade policy is located.</p>
     * 
     * <strong>example:</strong>
     * <p>default-cms-1234567890123456-cn-hangzhou</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static DisableEscalationPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        DisableEscalationPolicyRequest self = new DisableEscalationPolicyRequest();
        return TeaModel.build(map, self);
    }

    public DisableEscalationPolicyRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnableEscalationPolicyRequest extends TeaModel {
    /**
     * <p>The ID of the workspace to which the upgrade policy to be enabled belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>default-cms-1234567890123456-cn-hangzhou</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static EnableEscalationPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        EnableEscalationPolicyRequest self = new EnableEscalationPolicyRequest();
        return TeaModel.build(map, self);
    }

    public EnableEscalationPolicyRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}

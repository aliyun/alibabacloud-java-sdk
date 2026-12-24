// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetEscalationPolicyRequest extends TeaModel {
    /**
     * <p>The name of the workspace to which the upgrade policy belongs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>default-cms-1234567890123456-cn-hangzhou</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static GetEscalationPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        GetEscalationPolicyRequest self = new GetEscalationPolicyRequest();
        return TeaModel.build(map, self);
    }

    public GetEscalationPolicyRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}

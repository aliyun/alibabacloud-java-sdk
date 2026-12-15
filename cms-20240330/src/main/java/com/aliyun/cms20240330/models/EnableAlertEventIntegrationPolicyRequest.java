// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class EnableAlertEventIntegrationPolicyRequest extends TeaModel {
    /**
     * <p>The name of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace-test</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static EnableAlertEventIntegrationPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        EnableAlertEventIntegrationPolicyRequest self = new EnableAlertEventIntegrationPolicyRequest();
        return TeaModel.build(map, self);
    }

    public EnableAlertEventIntegrationPolicyRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}

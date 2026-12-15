// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class GetAlertEventIntegrationPolicyRequest extends TeaModel {
    /**
     * <p>The name of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace-test</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static GetAlertEventIntegrationPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        GetAlertEventIntegrationPolicyRequest self = new GetAlertEventIntegrationPolicyRequest();
        return TeaModel.build(map, self);
    }

    public GetAlertEventIntegrationPolicyRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}

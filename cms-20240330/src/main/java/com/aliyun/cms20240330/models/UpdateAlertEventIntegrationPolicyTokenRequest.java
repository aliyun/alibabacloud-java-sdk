// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateAlertEventIntegrationPolicyTokenRequest extends TeaModel {
    /**
     * <p>The workspace name.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace-test</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static UpdateAlertEventIntegrationPolicyTokenRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAlertEventIntegrationPolicyTokenRequest self = new UpdateAlertEventIntegrationPolicyTokenRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAlertEventIntegrationPolicyTokenRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}

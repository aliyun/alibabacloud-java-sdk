// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateAlertEventIntegrationPolicyRequest extends TeaModel {
    /**
     * <p>The request body.</p>
     */
    @NameInMap("body")
    public AlertEventIntegrationPolicyForModify body;

    /**
     * <p>The name of the workspace.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace-test</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static UpdateAlertEventIntegrationPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateAlertEventIntegrationPolicyRequest self = new UpdateAlertEventIntegrationPolicyRequest();
        return TeaModel.build(map, self);
    }

    public UpdateAlertEventIntegrationPolicyRequest setBody(AlertEventIntegrationPolicyForModify body) {
        this.body = body;
        return this;
    }
    public AlertEventIntegrationPolicyForModify getBody() {
        return this.body;
    }

    public UpdateAlertEventIntegrationPolicyRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}

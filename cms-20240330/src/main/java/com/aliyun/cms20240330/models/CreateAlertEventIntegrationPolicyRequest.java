// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateAlertEventIntegrationPolicyRequest extends TeaModel {
    /**
     * <p>The request body.</p>
     */
    @NameInMap("body")
    public AlertEventIntegrationPolicyForModify body;

    /**
     * <p>The name of the workspace.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace-test</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static CreateAlertEventIntegrationPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateAlertEventIntegrationPolicyRequest self = new CreateAlertEventIntegrationPolicyRequest();
        return TeaModel.build(map, self);
    }

    public CreateAlertEventIntegrationPolicyRequest setBody(AlertEventIntegrationPolicyForModify body) {
        this.body = body;
        return this;
    }
    public AlertEventIntegrationPolicyForModify getBody() {
        return this.body;
    }

    public CreateAlertEventIntegrationPolicyRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}

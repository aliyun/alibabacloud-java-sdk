// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateEscalationPolicyRequest extends TeaModel {
    /**
     * <p>The configuration of the escalation policy, passed as a JSON object that contains the policy name and a list of escalation stages.</p>
     */
    @NameInMap("body")
    public IncidentEscalationPolicyForModify body;

    /**
     * <p>The name of the CloudMonitor workspace where the escalation policy is to be created. The workspace must belong to the current account.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>default-cms-1234567890123456-cn-hangzhou</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static CreateEscalationPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        CreateEscalationPolicyRequest self = new CreateEscalationPolicyRequest();
        return TeaModel.build(map, self);
    }

    public CreateEscalationPolicyRequest setBody(IncidentEscalationPolicyForModify body) {
        this.body = body;
        return this;
    }
    public IncidentEscalationPolicyForModify getBody() {
        return this.body;
    }

    public CreateEscalationPolicyRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateEscalationPolicyRequest extends TeaModel {
    /**
     * <p>The update configuration for the incident escalation policy. For field definitions, see <code>IncidentEscalationPolicyForModify</code>.</p>
     */
    @NameInMap("body")
    public IncidentEscalationPolicyForModify body;

    /**
     * <p>The name of the workspace to which the incident escalation policy to be updated belongs.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>default-cms-1234567890123456-cn-hangzhou</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static UpdateEscalationPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        UpdateEscalationPolicyRequest self = new UpdateEscalationPolicyRequest();
        return TeaModel.build(map, self);
    }

    public UpdateEscalationPolicyRequest setBody(IncidentEscalationPolicyForModify body) {
        this.body = body;
        return this;
    }
    public IncidentEscalationPolicyForModify getBody() {
        return this.body;
    }

    public UpdateEscalationPolicyRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}

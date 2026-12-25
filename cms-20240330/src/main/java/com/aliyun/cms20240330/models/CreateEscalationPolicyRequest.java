// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateEscalationPolicyRequest extends TeaModel {
    @NameInMap("body")
    public IncidentEscalationPolicyForModify body;

    /**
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

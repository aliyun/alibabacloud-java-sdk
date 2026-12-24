// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteEscalationPolicyRequest extends TeaModel {
    /**
     * <p>The name of the workspace that contains the escalation policy to delete.</p>
     * 
     * <strong>example:</strong>
     * <p>workspace</p>
     */
    @NameInMap("workspace")
    public String workspace;

    public static DeleteEscalationPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteEscalationPolicyRequest self = new DeleteEscalationPolicyRequest();
        return TeaModel.build(map, self);
    }

    public DeleteEscalationPolicyRequest setWorkspace(String workspace) {
        this.workspace = workspace;
        return this;
    }
    public String getWorkspace() {
        return this.workspace;
    }

}

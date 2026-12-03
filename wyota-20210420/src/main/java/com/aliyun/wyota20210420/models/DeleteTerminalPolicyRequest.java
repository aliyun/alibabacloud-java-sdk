// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.wyota20210420.models;

import com.aliyun.tea.*;

public class DeleteTerminalPolicyRequest extends TeaModel {
    /**
     * <p>The ID of the endpoint policy to delete.</p>
     * 
     * <strong>example:</strong>
     * <p>tp-********************</p>
     */
    @NameInMap("TerminalPolicyId")
    public String terminalPolicyId;

    public static DeleteTerminalPolicyRequest build(java.util.Map<String, ?> map) throws Exception {
        DeleteTerminalPolicyRequest self = new DeleteTerminalPolicyRequest();
        return TeaModel.build(map, self);
    }

    public DeleteTerminalPolicyRequest setTerminalPolicyId(String terminalPolicyId) {
        this.terminalPolicyId = terminalPolicyId;
        return this;
    }
    public String getTerminalPolicyId() {
        return this.terminalPolicyId;
    }

}

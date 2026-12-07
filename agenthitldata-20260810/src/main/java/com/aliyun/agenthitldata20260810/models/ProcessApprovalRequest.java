// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agenthitldata20260810.models;

import com.aliyun.tea.*;

public class ProcessApprovalRequest extends TeaModel {
    /**
     * <p>The ID of the approval request. The value can be up to 128 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>APR-cn-hangzhou-00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("ApprovalReqId")
    public String approvalReqId;

    /**
     * <p>The action to perform on the approval request. Valid values:</p>
     * <ul>
     * <li>Approve: Approves the request. Only designated approvers can approve the request.</li>
     * <li>Reject: Rejects the request. Only designated approvers can reject the request.</li>
     * <li>Recall: Recalls the request. Only the initiator can recall the request.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Approve</p>
     */
    @NameInMap("Decision")
    public String decision;

    public static ProcessApprovalRequest build(java.util.Map<String, ?> map) throws Exception {
        ProcessApprovalRequest self = new ProcessApprovalRequest();
        return TeaModel.build(map, self);
    }

    public ProcessApprovalRequest setApprovalReqId(String approvalReqId) {
        this.approvalReqId = approvalReqId;
        return this;
    }
    public String getApprovalReqId() {
        return this.approvalReqId;
    }

    public ProcessApprovalRequest setDecision(String decision) {
        this.decision = decision;
        return this;
    }
    public String getDecision() {
        return this.decision;
    }

}

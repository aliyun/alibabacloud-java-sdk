// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agenthitldata20260810.models;

import com.aliyun.tea.*;

public class ProcessApprovalRequest extends TeaModel {
    /**
     * <p>The ID of the approval ticket. The value can be up to 128 characters in length.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>APR-cn-hangzhou-00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("ApprovalReqId")
    public String approvalReqId;

    /**
     * <p>The action to perform on the approval ticket. Valid values:</p>
     * <ul>
     * <li>Approve: Approves the ticket. Only designated approvers can approve the ticket.</li>
     * <li>Reject: Rejects the ticket. Only designated approvers can reject the ticket.</li>
     * <li>Recall: Recalls the ticket. Only the initiator can recall the ticket.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Approve</p>
     */
    @NameInMap("Decision")
    public String decision;

    /**
     * <p>The execution mode after the approval ticket is approved.</p>
     * 
     * <strong>example:</strong>
     * <p>AutoExecute</p>
     */
    @NameInMap("PostApprovalExecutionMode")
    public String postApprovalExecutionMode;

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

    public ProcessApprovalRequest setPostApprovalExecutionMode(String postApprovalExecutionMode) {
        this.postApprovalExecutionMode = postApprovalExecutionMode;
        return this;
    }
    public String getPostApprovalExecutionMode() {
        return this.postApprovalExecutionMode;
    }

}

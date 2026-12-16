// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class ApproveProcessInstanceRequest extends TeaModel {
    /**
     * <p>The approval action. Valid values:</p>
     * <ul>
     * <li><p>Agree: Approves the request.</p>
     * </li>
     * <li><p>Deny: Rejects the request.</p>
     * </li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Agree</p>
     */
    @NameInMap("ApprovalAction")
    public String approvalAction;

    /**
     * <p>The approval comment.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>Approve authorization</p>
     */
    @NameInMap("ApprovalComment")
    public String approvalComment;

    /**
     * <p>The idempotency token. A UUID is recommended.</p>
     * 
     * <strong>example:</strong>
     * <p>1AFAE64E-D1BE-432B-A9*****</p>
     */
    @NameInMap("ClientToken")
    public String clientToken;

    /**
     * <p>The new expiration time of the authorization. The value is a timestamp in milliseconds.</p>
     * 
     * <strong>example:</strong>
     * <p>1782541464000</p>
     */
    @NameInMap("NewExpiration")
    public Long newExpiration;

    /**
     * <p>The process instance ID. Approval tickets from both the new and legacy Security Center are supported.</p>
     * <p>Call the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListPendingApprovals">ListPendingApprovals</a> operation with the same caller identity and filter the results by the <code>DefSchema</code> and <code>ResourceType</code> of the application ticket, such as <code>DefSchema=MaxCompute</code> and <code>ResourceType=[&quot;table&quot;]</code>. Obtain the value from <code>Data.Data[].ProcessInstanceId</code> of the target record. When you call the <a href="https://api.aliyun.com/document/dataworks-public/2024-05-18/ListMyRelatedApprovals">ListMyRelatedApprovals</a> operation, you can also specify <code>Statuses=[&quot;WaitApproval&quot;]</code> to filter pending approval records. The return path for the process instance ID is the same.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>332066440109224007</p>
     */
    @NameInMap("ProcessInstanceId")
    public String processInstanceId;

    public static ApproveProcessInstanceRequest build(java.util.Map<String, ?> map) throws Exception {
        ApproveProcessInstanceRequest self = new ApproveProcessInstanceRequest();
        return TeaModel.build(map, self);
    }

    public ApproveProcessInstanceRequest setApprovalAction(String approvalAction) {
        this.approvalAction = approvalAction;
        return this;
    }
    public String getApprovalAction() {
        return this.approvalAction;
    }

    public ApproveProcessInstanceRequest setApprovalComment(String approvalComment) {
        this.approvalComment = approvalComment;
        return this;
    }
    public String getApprovalComment() {
        return this.approvalComment;
    }

    public ApproveProcessInstanceRequest setClientToken(String clientToken) {
        this.clientToken = clientToken;
        return this;
    }
    public String getClientToken() {
        return this.clientToken;
    }

    public ApproveProcessInstanceRequest setNewExpiration(Long newExpiration) {
        this.newExpiration = newExpiration;
        return this;
    }
    public Long getNewExpiration() {
        return this.newExpiration;
    }

    public ApproveProcessInstanceRequest setProcessInstanceId(String processInstanceId) {
        this.processInstanceId = processInstanceId;
        return this;
    }
    public String getProcessInstanceId() {
        return this.processInstanceId;
    }

}

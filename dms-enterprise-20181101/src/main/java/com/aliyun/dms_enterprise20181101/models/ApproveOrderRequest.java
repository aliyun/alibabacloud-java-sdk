// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dms_enterprise20181101.models;

import com.aliyun.tea.*;

public class ApproveOrderRequest extends TeaModel {
    /**
     * <p>The ID of the approval node to be added. The node must be a custom approval node. This parameter is required when the ApprovalType parameter is set to ADD_APPROVAL_NODE.</p>
     * 
     * <strong>example:</strong>
     * <p>1</p>
     */
    @NameInMap("ApprovalNodeId")
    public Long approvalNodeId;

    /**
     * <p>The position where the approval node is added. This parameter is required when the ApprovalType parameter is set to ADD_APPROVAL_NODE. Valid values:</p>
     * <ul>
     * <li><strong>PRE_ADD_APPROVAL_NODE</strong>: add the approval node before the current node</li>
     * <li><strong>POST_ADD_APPROVAL_NODE</strong>: add the approval node after the current node</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>POST_ADD_APPROVAL_NODE</p>
     */
    @NameInMap("ApprovalNodePos")
    public String approvalNodePos;

    /**
     * <p>The approval action. Valid values:</p>
     * <ul>
     * <li><strong>AGREE</strong>: agree</li>
     * <li><strong>CANCEL</strong>: cancel</li>
     * <li><strong>REJECT</strong>: reject</li>
     * <li><strong>TRANSFER</strong>: transfer</li>
     * <li><strong>ADD_APPROVAL_NODE</strong>: add an approval node</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>AGREE</p>
     */
    @NameInMap("ApprovalType")
    public String approvalType;

    /**
     * <p>The comment.</p>
     * 
     * <strong>example:</strong>
     * <p>test</p>
     */
    @NameInMap("Comment")
    public String comment;

    /**
     * <p>The ID of the user to whom the ticket is transferred. This parameter is required when the ApprovalType parameter is set to TRANSFER.</p>
     * 
     * <strong>example:</strong>
     * <p>12***</p>
     */
    @NameInMap("NewApprover")
    public Long newApprover;

    /**
     * <blockquote>
     * <p>Specify this parameter or the NewApprover parameter when the ApprovalType parameter is set to TRANSFER.</p>
     * </blockquote>
     * <p>The list of IDs of the users to whom the ticket is transferred. Separate multiple user IDs with commas (,).</p>
     * 
     * <strong>example:</strong>
     * <p>154***,155***,156***</p>
     */
    @NameInMap("NewApproverList")
    public String newApproverList;

    /**
     * <p>The ID of the user who transfers the ticket. Default value: the ID of the current user. If the current user is an administrator or a database administrator (DBA), you can specify the ID of another relevant user.</p>
     * 
     * <strong>example:</strong>
     * <p>23***</p>
     */
    @NameInMap("OldApprover")
    public Long oldApprover;

    /**
     * <p>The Alibaba Cloud account UID of the user who actually calls the API operation. &lt;props=&quot;china&quot;&gt;For more information, see <a href="https://help.aliyun.com/document_detail/2835451.html">Specify the API caller</a>.</p>
     * 
     * <strong>example:</strong>
     * <p>21400447956867****</p>
     */
    @NameInMap("RealLoginUserUid")
    public String realLoginUserUid;

    /**
     * <p>The tenant ID. You can call the <a href="https://help.aliyun.com/document_detail/198073.html">GetUserActiveTenant</a> operation to obtain the value of this parameter.</p>
     * 
     * <strong>example:</strong>
     * <p>3***</p>
     */
    @NameInMap("Tid")
    public Long tid;

    /**
     * <p>The workflow instance ID. You can call the <a href="https://help.aliyun.com/document_detail/144642.html">GetOrderBaseInfo</a> operation to obtain the value of this parameter.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>1234</p>
     */
    @NameInMap("WorkflowInstanceId")
    public Long workflowInstanceId;

    public static ApproveOrderRequest build(java.util.Map<String, ?> map) throws Exception {
        ApproveOrderRequest self = new ApproveOrderRequest();
        return TeaModel.build(map, self);
    }

    public ApproveOrderRequest setApprovalNodeId(Long approvalNodeId) {
        this.approvalNodeId = approvalNodeId;
        return this;
    }
    public Long getApprovalNodeId() {
        return this.approvalNodeId;
    }

    public ApproveOrderRequest setApprovalNodePos(String approvalNodePos) {
        this.approvalNodePos = approvalNodePos;
        return this;
    }
    public String getApprovalNodePos() {
        return this.approvalNodePos;
    }

    public ApproveOrderRequest setApprovalType(String approvalType) {
        this.approvalType = approvalType;
        return this;
    }
    public String getApprovalType() {
        return this.approvalType;
    }

    public ApproveOrderRequest setComment(String comment) {
        this.comment = comment;
        return this;
    }
    public String getComment() {
        return this.comment;
    }

    public ApproveOrderRequest setNewApprover(Long newApprover) {
        this.newApprover = newApprover;
        return this;
    }
    public Long getNewApprover() {
        return this.newApprover;
    }

    public ApproveOrderRequest setNewApproverList(String newApproverList) {
        this.newApproverList = newApproverList;
        return this;
    }
    public String getNewApproverList() {
        return this.newApproverList;
    }

    public ApproveOrderRequest setOldApprover(Long oldApprover) {
        this.oldApprover = oldApprover;
        return this;
    }
    public Long getOldApprover() {
        return this.oldApprover;
    }

    public ApproveOrderRequest setRealLoginUserUid(String realLoginUserUid) {
        this.realLoginUserUid = realLoginUserUid;
        return this;
    }
    public String getRealLoginUserUid() {
        return this.realLoginUserUid;
    }

    public ApproveOrderRequest setTid(Long tid) {
        this.tid = tid;
        return this;
    }
    public Long getTid() {
        return this.tid;
    }

    public ApproveOrderRequest setWorkflowInstanceId(Long workflowInstanceId) {
        this.workflowInstanceId = workflowInstanceId;
        return this;
    }
    public Long getWorkflowInstanceId() {
        return this.workflowInstanceId;
    }

}

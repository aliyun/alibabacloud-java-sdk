// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agenthitldata20260810.models;

import com.aliyun.tea.*;

public class GetApprovalResponseBody extends TeaModel {
    /**
     * <p>The action plan submitted for approval, which lists the actions to be executed.</p>
     * 
     * <strong>example:</strong>
     * <p>Actions requiring approval (1 item)</p>
     * <p>ECS API calls (1 item)</p>
     * <ul>
     * <li>Call DeleteInstance 1 time (version: 2014-05-26)</li>
     * </ul>
     */
    @NameInMap("ActionPlan")
    public String actionPlan;

    /**
     * <p>The execution scenario of the agent.</p>
     * <ul>
     * <li>Chat</li>
     * <li>ScheduledTask</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>Chat</p>
     */
    @NameInMap("AgentScene")
    public String agentScene;

    /**
     * <p>The ID of the approval ticket. You can use this ID to query the details of the approval ticket or process the approval ticket.</p>
     * 
     * <strong>example:</strong>
     * <p>APR-cn-hangzhou-00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("ApprovalReqId")
    public String approvalReqId;

    /**
     * <p>The time when the approval ticket was actually processed. This field may have a value when the ticket is approved, rejected, or recalled. Approval tickets created in a region use UTC time. The Z in the example indicates UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-09-09T11:50:00Z</p>
     */
    @NameInMap("ApprovedAt")
    public String approvedAt;

    /**
     * <p>The identifier of the principal that actually performed the approve, reject, or recall operation.</p>
     * 
     * <strong>example:</strong>
     * <p>20000001****</p>
     */
    @NameInMap("ApproverPrincipalId")
    public String approverPrincipalId;

    /**
     * <p>The RAM username of the user who actually processed the approval ticket. This field is returned only when the username can be queried.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-approver</p>
     */
    @NameInMap("ApproverPrincipalName")
    public String approverPrincipalName;

    /**
     * <p>The type of the principal that actually processed the approval ticket. This type and ApproverPrincipalId together identify the actual processor.</p>
     * 
     * <strong>example:</strong>
     * <p>sub</p>
     */
    @NameInMap("ApproverPrincipalType")
    public String approverPrincipalType;

    /**
     * <p>The information about the assigned approvers configured for the approval ticket.</p>
     */
    @NameInMap("AssignedApproverInfo")
    public GetApprovalResponseBodyAssignedApproverInfo assignedApproverInfo;

    /**
     * <p>The name of the client agent that initiated the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-client-agent</p>
     */
    @NameInMap("ClientAgentName")
    public String clientAgentName;

    /**
     * <p>The creation time of the approval ticket. Approval tickets created in a region use UTC time. The Z in the example indicates UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-09-09T11:45:00Z</p>
     */
    @NameInMap("CreatedAt")
    public String createdAt;

    /**
     * <p>The description of the action plan provided by the initiator when submitting the approval ticket.</p>
     * 
     * <strong>example:</strong>
     * <p>Clean up temporary ECS instances after testing is complete</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The expiration time of the approval ticket. Approval tickets created in a region use UTC time. The Z in the example indicates UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-09-09T12:00:00Z</p>
     */
    @NameInMap("ExpiredAt")
    public String expiredAt;

    /**
     * <p>The ID of the Alibaba Cloud region to which the approval ticket belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the request. You can use the ID to associate requests and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000002</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The identifier of the principal that initiated the approval ticket. This ID and RequesterPrincipalType together identify the initiator.</p>
     * 
     * <strong>example:</strong>
     * <p>20000000****</p>
     */
    @NameInMap("RequesterPrincipalId")
    public String requesterPrincipalId;

    /**
     * <p>The RAM username of the user who initiated the approval. This field is returned only when the username can be queried.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-requester</p>
     */
    @NameInMap("RequesterPrincipalName")
    public String requesterPrincipalName;

    /**
     * <p>The type of the principal that initiated the approval ticket. Valid values:</p>
     * <ul>
     * <li>sub: RAM user.</li>
     * <li>customer: Alibaba Cloud account.</li>
     * <li>AssumedRoleUser: session principal that assumes a RAM role.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>sub</p>
     */
    @NameInMap("RequesterPrincipalType")
    public String requesterPrincipalType;

    /**
     * <p>The risk summary of the action plan, which summarizes the actions in the plan and the actions that require approval.</p>
     * 
     * <strong>example:</strong>
     * <p>A total of 1 action, all of which require approval: 1 ECS API call</p>
     */
    @NameInMap("RiskSummary")
    public String riskSummary;

    /**
     * <p>The name of the server agent involved in the operation.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-server-agent</p>
     */
    @NameInMap("ServerAgentName")
    public String serverAgentName;

    /**
     * <p>The current status of the approval ticket. Valid values:</p>
     * <ul>
     * <li>PENDING: Pending.</li>
     * <li>APPROVED: Approved.</li>
     * <li>REJECTED: Rejected.</li>
     * <li>RECALLED: Recalled.</li>
     * <li>EXPIRED: Expired.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>APPROVED</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The title of the approval ticket, which summarizes the action plan submitted for approval.</p>
     * 
     * <strong>example:</strong>
     * <p>Clean up ECS instances in the test environment</p>
     */
    @NameInMap("Title")
    public String title;

    public static GetApprovalResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GetApprovalResponseBody self = new GetApprovalResponseBody();
        return TeaModel.build(map, self);
    }

    public GetApprovalResponseBody setActionPlan(String actionPlan) {
        this.actionPlan = actionPlan;
        return this;
    }
    public String getActionPlan() {
        return this.actionPlan;
    }

    public GetApprovalResponseBody setAgentScene(String agentScene) {
        this.agentScene = agentScene;
        return this;
    }
    public String getAgentScene() {
        return this.agentScene;
    }

    public GetApprovalResponseBody setApprovalReqId(String approvalReqId) {
        this.approvalReqId = approvalReqId;
        return this;
    }
    public String getApprovalReqId() {
        return this.approvalReqId;
    }

    public GetApprovalResponseBody setApprovedAt(String approvedAt) {
        this.approvedAt = approvedAt;
        return this;
    }
    public String getApprovedAt() {
        return this.approvedAt;
    }

    public GetApprovalResponseBody setApproverPrincipalId(String approverPrincipalId) {
        this.approverPrincipalId = approverPrincipalId;
        return this;
    }
    public String getApproverPrincipalId() {
        return this.approverPrincipalId;
    }

    public GetApprovalResponseBody setApproverPrincipalName(String approverPrincipalName) {
        this.approverPrincipalName = approverPrincipalName;
        return this;
    }
    public String getApproverPrincipalName() {
        return this.approverPrincipalName;
    }

    public GetApprovalResponseBody setApproverPrincipalType(String approverPrincipalType) {
        this.approverPrincipalType = approverPrincipalType;
        return this;
    }
    public String getApproverPrincipalType() {
        return this.approverPrincipalType;
    }

    public GetApprovalResponseBody setAssignedApproverInfo(GetApprovalResponseBodyAssignedApproverInfo assignedApproverInfo) {
        this.assignedApproverInfo = assignedApproverInfo;
        return this;
    }
    public GetApprovalResponseBodyAssignedApproverInfo getAssignedApproverInfo() {
        return this.assignedApproverInfo;
    }

    public GetApprovalResponseBody setClientAgentName(String clientAgentName) {
        this.clientAgentName = clientAgentName;
        return this;
    }
    public String getClientAgentName() {
        return this.clientAgentName;
    }

    public GetApprovalResponseBody setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
        return this;
    }
    public String getCreatedAt() {
        return this.createdAt;
    }

    public GetApprovalResponseBody setDescription(String description) {
        this.description = description;
        return this;
    }
    public String getDescription() {
        return this.description;
    }

    public GetApprovalResponseBody setExpiredAt(String expiredAt) {
        this.expiredAt = expiredAt;
        return this;
    }
    public String getExpiredAt() {
        return this.expiredAt;
    }

    public GetApprovalResponseBody setRegionId(String regionId) {
        this.regionId = regionId;
        return this;
    }
    public String getRegionId() {
        return this.regionId;
    }

    public GetApprovalResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public GetApprovalResponseBody setRequesterPrincipalId(String requesterPrincipalId) {
        this.requesterPrincipalId = requesterPrincipalId;
        return this;
    }
    public String getRequesterPrincipalId() {
        return this.requesterPrincipalId;
    }

    public GetApprovalResponseBody setRequesterPrincipalName(String requesterPrincipalName) {
        this.requesterPrincipalName = requesterPrincipalName;
        return this;
    }
    public String getRequesterPrincipalName() {
        return this.requesterPrincipalName;
    }

    public GetApprovalResponseBody setRequesterPrincipalType(String requesterPrincipalType) {
        this.requesterPrincipalType = requesterPrincipalType;
        return this;
    }
    public String getRequesterPrincipalType() {
        return this.requesterPrincipalType;
    }

    public GetApprovalResponseBody setRiskSummary(String riskSummary) {
        this.riskSummary = riskSummary;
        return this;
    }
    public String getRiskSummary() {
        return this.riskSummary;
    }

    public GetApprovalResponseBody setServerAgentName(String serverAgentName) {
        this.serverAgentName = serverAgentName;
        return this;
    }
    public String getServerAgentName() {
        return this.serverAgentName;
    }

    public GetApprovalResponseBody setStatus(String status) {
        this.status = status;
        return this;
    }
    public String getStatus() {
        return this.status;
    }

    public GetApprovalResponseBody setTitle(String title) {
        this.title = title;
        return this;
    }
    public String getTitle() {
        return this.title;
    }

    public static class GetApprovalResponseBodyAssignedApproverInfoApprovers extends TeaModel {
        /**
         * <p>The principal identifier of the assigned approver.</p>
         * 
         * <strong>example:</strong>
         * <p>20000001****</p>
         */
        @NameInMap("ApproverPrincipalId")
        public String approverPrincipalId;

        /**
         * <p>The RAM username of the assigned approver. This field is returned only when the username can be queried.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-approver</p>
         */
        @NameInMap("ApproverPrincipalName")
        public String approverPrincipalName;

        /**
         * <p>The principal type of the assigned approver.</p>
         * 
         * <strong>example:</strong>
         * <p>sub</p>
         */
        @NameInMap("ApproverPrincipalType")
        public String approverPrincipalType;

        public static GetApprovalResponseBodyAssignedApproverInfoApprovers build(java.util.Map<String, ?> map) throws Exception {
            GetApprovalResponseBodyAssignedApproverInfoApprovers self = new GetApprovalResponseBodyAssignedApproverInfoApprovers();
            return TeaModel.build(map, self);
        }

        public GetApprovalResponseBodyAssignedApproverInfoApprovers setApproverPrincipalId(String approverPrincipalId) {
            this.approverPrincipalId = approverPrincipalId;
            return this;
        }
        public String getApproverPrincipalId() {
            return this.approverPrincipalId;
        }

        public GetApprovalResponseBodyAssignedApproverInfoApprovers setApproverPrincipalName(String approverPrincipalName) {
            this.approverPrincipalName = approverPrincipalName;
            return this;
        }
        public String getApproverPrincipalName() {
            return this.approverPrincipalName;
        }

        public GetApprovalResponseBodyAssignedApproverInfoApprovers setApproverPrincipalType(String approverPrincipalType) {
            this.approverPrincipalType = approverPrincipalType;
            return this;
        }
        public String getApproverPrincipalType() {
            return this.approverPrincipalType;
        }

    }

    public static class GetApprovalResponseBodyAssignedApproverInfo extends TeaModel {
        /**
         * <p>The list of assigned approvers. Each item describes a principal assigned to process the approval ticket.</p>
         */
        @NameInMap("Approvers")
        public java.util.List<GetApprovalResponseBodyAssignedApproverInfoApprovers> approvers;

        public static GetApprovalResponseBodyAssignedApproverInfo build(java.util.Map<String, ?> map) throws Exception {
            GetApprovalResponseBodyAssignedApproverInfo self = new GetApprovalResponseBodyAssignedApproverInfo();
            return TeaModel.build(map, self);
        }

        public GetApprovalResponseBodyAssignedApproverInfo setApprovers(java.util.List<GetApprovalResponseBodyAssignedApproverInfoApprovers> approvers) {
            this.approvers = approvers;
            return this;
        }
        public java.util.List<GetApprovalResponseBodyAssignedApproverInfoApprovers> getApprovers() {
            return this.approvers;
        }

    }

}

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
     * <p>The execution scenario of the agent. Valid values:</p>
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
     * <p>The ID of the approval request. You can use this ID to query the details of the approval request or process the approval request.</p>
     * 
     * <strong>example:</strong>
     * <p>APR-cn-hangzhou-00000000-0000-4000-8000-000000000001</p>
     */
    @NameInMap("ApprovalReqId")
    public String approvalReqId;

    /**
     * <p>The time when the approval request was actually processed. This field may have a value when the request is approved, rejected, or recalled. Approval requests created in a region use UTC time. The Z in the example indicates UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-09-09T11:50:00Z</p>
     */
    @NameInMap("ApprovedAt")
    public String approvedAt;

    /**
     * <p>The ID of the principal that actually approved, rejected, or recalled the request.</p>
     * 
     * <strong>example:</strong>
     * <p>20000001****</p>
     */
    @NameInMap("ApproverPrincipalId")
    public String approverPrincipalId;

    /**
     * <p>The name of the RAM user who actually processed the approval request. This field is returned only when the username can be queried.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-approver</p>
     */
    @NameInMap("ApproverPrincipalName")
    public String approverPrincipalName;

    /**
     * <p>The type of the principal that actually processed the approval request. This type is used together with ApproverPrincipalId to identify the actual processor.</p>
     * 
     * <strong>example:</strong>
     * <p>sub</p>
     */
    @NameInMap("ApproverPrincipalType")
    public String approverPrincipalType;

    /**
     * <p>The information about the assigned approvers configured for the approval request.</p>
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
     * <p>The time when the approval request was created. Approval requests created in a region use UTC time. The Z in the example indicates UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-09-09T11:45:00Z</p>
     */
    @NameInMap("CreatedAt")
    public String createdAt;

    /**
     * <p>The description of the action plan provided by the initiator when submitting the approval request.</p>
     * 
     * <strong>example:</strong>
     * <p>Clean up temporary ECS instances after testing is complete</p>
     */
    @NameInMap("Description")
    public String description;

    /**
     * <p>The expiration time of the approval request. Approval requests created in a region use UTC time. The Z in the example indicates UTC.</p>
     * 
     * <strong>example:</strong>
     * <p>2026-09-09T12:00:00Z</p>
     */
    @NameInMap("ExpiredAt")
    public String expiredAt;

    /**
     * <p>The information about the post-approval execution policy, including the supported execution modes, the default execution mode, and the selected execution mode after approval. This field is returned only when a post-approval execution policy is configured during the creation of the approval request.</p>
     */
    @NameInMap("PostApprovalExecution")
    public GetApprovalResponseBodyPostApprovalExecution postApprovalExecution;

    /**
     * <p>The ID of the Alibaba Cloud region to which the approval request belongs.</p>
     * 
     * <strong>example:</strong>
     * <p>cn-hangzhou</p>
     */
    @NameInMap("RegionId")
    public String regionId;

    /**
     * <p>The ID of the request. You can use the ID to correlate requests and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000002</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    /**
     * <p>The ID of the principal that initiated the approval request. This ID is used together with RequesterPrincipalType to identify the initiator.</p>
     * 
     * <strong>example:</strong>
     * <p>20000000****</p>
     */
    @NameInMap("RequesterPrincipalId")
    public String requesterPrincipalId;

    /**
     * <p>The name of the RAM user who initiated the approval request. This field is returned only when the username can be queried.</p>
     * 
     * <strong>example:</strong>
     * <p>demo-requester</p>
     */
    @NameInMap("RequesterPrincipalName")
    public String requesterPrincipalName;

    /**
     * <p>The type of the principal that initiated the approval request. Valid values:</p>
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
     * <p>The current status of the approval request. Valid values:</p>
     * <ul>
     * <li>PENDING: The request is pending.</li>
     * <li>APPROVED: The request is approved.</li>
     * <li>REJECTED: The request is rejected.</li>
     * <li>RECALLED: The request is recalled.</li>
     * <li>EXPIRED: The request has expired.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>APPROVED</p>
     */
    @NameInMap("Status")
    public String status;

    /**
     * <p>The title of the approval request, which summarizes the action plan submitted for approval.</p>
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

    public GetApprovalResponseBody setPostApprovalExecution(GetApprovalResponseBodyPostApprovalExecution postApprovalExecution) {
        this.postApprovalExecution = postApprovalExecution;
        return this;
    }
    public GetApprovalResponseBodyPostApprovalExecution getPostApprovalExecution() {
        return this.postApprovalExecution;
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
         * <p>The ID of the assigned approver.</p>
         * 
         * <strong>example:</strong>
         * <p>20000001****</p>
         */
        @NameInMap("ApproverPrincipalId")
        public String approverPrincipalId;

        /**
         * <p>The name of the RAM user who is the assigned approver. This field is returned only when the username can be queried.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-approver</p>
         */
        @NameInMap("ApproverPrincipalName")
        public String approverPrincipalName;

        /**
         * <p>The type of the assigned approver.</p>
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
         * <p>The list of assigned approvers. Each item describes a principal assigned to process the request.</p>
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

    public static class GetApprovalResponseBodyPostApprovalExecution extends TeaModel {
        /**
         * <p>The default post-approval execution mode for the approval request. This default value is used when you call ProcessApproval to approve the request without specifying an execution mode. Valid values:</p>
         * <ul>
         * <li>RequireConfirm: Secondary confirmation is required before execution after the request is approved.</li>
         * <li>AutoExecute: The request is automatically executed after approval without secondary confirmation.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>RequireConfirm</p>
         */
        @NameInMap("DefaultMode")
        public String defaultMode;

        /**
         * <p>The actual post-approval execution mode selected when the request is approved. This field is returned only when the status of the approval request is APPROVED and the execution mode is recorded. Valid values:</p>
         * <ul>
         * <li>RequireConfirm: Secondary confirmation is required before execution after the request is approved.</li>
         * <li>AutoExecute: The request is automatically executed after approval without secondary confirmation.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AutoExecute</p>
         */
        @NameInMap("SelectedMode")
        public String selectedMode;

        /**
         * <p>The list of post-approval execution modes supported by the approval request.</p>
         */
        @NameInMap("SupportedModes")
        public java.util.List<String> supportedModes;

        public static GetApprovalResponseBodyPostApprovalExecution build(java.util.Map<String, ?> map) throws Exception {
            GetApprovalResponseBodyPostApprovalExecution self = new GetApprovalResponseBodyPostApprovalExecution();
            return TeaModel.build(map, self);
        }

        public GetApprovalResponseBodyPostApprovalExecution setDefaultMode(String defaultMode) {
            this.defaultMode = defaultMode;
            return this;
        }
        public String getDefaultMode() {
            return this.defaultMode;
        }

        public GetApprovalResponseBodyPostApprovalExecution setSelectedMode(String selectedMode) {
            this.selectedMode = selectedMode;
            return this;
        }
        public String getSelectedMode() {
            return this.selectedMode;
        }

        public GetApprovalResponseBodyPostApprovalExecution setSupportedModes(java.util.List<String> supportedModes) {
            this.supportedModes = supportedModes;
            return this;
        }
        public java.util.List<String> getSupportedModes() {
            return this.supportedModes;
        }

    }

}

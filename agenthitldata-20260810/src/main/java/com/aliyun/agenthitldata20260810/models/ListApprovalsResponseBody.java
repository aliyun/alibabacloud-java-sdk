// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agenthitldata20260810.models;

import com.aliyun.tea.*;

public class ListApprovalsResponseBody extends TeaModel {
    /**
     * <p>The list of approval summaries on the current page.</p>
     */
    @NameInMap("Approvals")
    public java.util.List<ListApprovalsResponseBodyApprovals> approvals;

    /**
     * <p>Indicates whether there is a next page. Valid values:</p>
     * <ul>
     * <li>true: There is a next page. You can use the returned NextToken to continue the query.</li>
     * <li>false: The last page is reached.</li>
     * </ul>
     */
    @NameInMap("IsTruncated")
    public Boolean isTruncated;

    /**
     * <p>The maximum number of approvals returned per page in the current query.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token for the next page. If IsTruncated is true, pass this value as is in the next ListApprovals request. The last page does not have a pagination token. The example is desensitized.</p>
     * 
     * <strong>example:</strong>
     * <p>QVJDLnsiYmVmb3Jl****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The ID of the API request, which is used to correlate requests and troubleshoot issues.</p>
     * 
     * <strong>example:</strong>
     * <p>00000000-0000-4000-8000-000000000002</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static ListApprovalsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListApprovalsResponseBody self = new ListApprovalsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListApprovalsResponseBody setApprovals(java.util.List<ListApprovalsResponseBodyApprovals> approvals) {
        this.approvals = approvals;
        return this;
    }
    public java.util.List<ListApprovalsResponseBodyApprovals> getApprovals() {
        return this.approvals;
    }

    public ListApprovalsResponseBody setIsTruncated(Boolean isTruncated) {
        this.isTruncated = isTruncated;
        return this;
    }
    public Boolean getIsTruncated() {
        return this.isTruncated;
    }

    public ListApprovalsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListApprovalsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListApprovalsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public static class ListApprovalsResponseBodyApprovals extends TeaModel {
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
         * <p>The approval ID. Use this ID to query approval details or process the approval.</p>
         * 
         * <strong>example:</strong>
         * <p>APR-cn-hangzhou-00000000-0000-4000-8000-000000000001</p>
         */
        @NameInMap("ApprovalReqId")
        public String approvalReqId;

        /**
         * <p>The name of the client agent that initiated the operation.</p>
         * 
         * <strong>example:</strong>
         * <p>demo-client-agent</p>
         */
        @NameInMap("ClientAgentName")
        public String clientAgentName;

        /**
         * <p>The creation time of the approval. Approvals created in a region use UTC time. The Z in the example indicates UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T11:45:00Z</p>
         */
        @NameInMap("CreatedAt")
        public String createdAt;

        /**
         * <p>The expiration time of the approval. Approvals created in a region use UTC time. The Z in the example indicates UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-09-09T12:00:00Z</p>
         */
        @NameInMap("ExpiredAt")
        public String expiredAt;

        /**
         * <p>The ID of the Alibaba Cloud region to which the approval belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        @NameInMap("RegionId")
        public String regionId;

        /**
         * <p>The identifier of the principal that initiated the approval. This identifier is used together with RequesterPrincipalType to identify the initiator.</p>
         * 
         * <strong>example:</strong>
         * <p>20000000****</p>
         */
        @NameInMap("RequesterPrincipalId")
        public String requesterPrincipalId;

        /**
         * <p>The type of the principal that initiated the approval. Valid values:</p>
         * <ul>
         * <li>sub: A RAM user.</li>
         * <li>customer: An Alibaba Cloud account.</li>
         * <li>AssumedRoleUser: A session principal that assumes a RAM role.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>sub</p>
         */
        @NameInMap("RequesterPrincipalType")
        public String requesterPrincipalType;

        /**
         * <p>The risk summary of the operation plan, which outlines the actions in the plan and the actions that require approval.</p>
         * 
         * <strong>example:</strong>
         * <p>A total of 1 action is included, all of which require approval: 1 ECS API call</p>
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
         * <p>The current status of the approval. Valid values:</p>
         * <ul>
         * <li>PENDING: The approval is pending.</li>
         * <li>APPROVED: The approval has been approved.</li>
         * <li>REJECTED: The approval has been rejected.</li>
         * <li>RECALLED: The approval has been recalled.</li>
         * <li>EXPIRED: The approval has expired.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>APPROVED</p>
         */
        @NameInMap("Status")
        public String status;

        /**
         * <p>The title of the approval, which summarizes the operation plan submitted for approval.</p>
         * 
         * <strong>example:</strong>
         * <p>Clean up ECS instances in the test environment</p>
         */
        @NameInMap("Title")
        public String title;

        public static ListApprovalsResponseBodyApprovals build(java.util.Map<String, ?> map) throws Exception {
            ListApprovalsResponseBodyApprovals self = new ListApprovalsResponseBodyApprovals();
            return TeaModel.build(map, self);
        }

        public ListApprovalsResponseBodyApprovals setAgentScene(String agentScene) {
            this.agentScene = agentScene;
            return this;
        }
        public String getAgentScene() {
            return this.agentScene;
        }

        public ListApprovalsResponseBodyApprovals setApprovalReqId(String approvalReqId) {
            this.approvalReqId = approvalReqId;
            return this;
        }
        public String getApprovalReqId() {
            return this.approvalReqId;
        }

        public ListApprovalsResponseBodyApprovals setClientAgentName(String clientAgentName) {
            this.clientAgentName = clientAgentName;
            return this;
        }
        public String getClientAgentName() {
            return this.clientAgentName;
        }

        public ListApprovalsResponseBodyApprovals setCreatedAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }
        public String getCreatedAt() {
            return this.createdAt;
        }

        public ListApprovalsResponseBodyApprovals setExpiredAt(String expiredAt) {
            this.expiredAt = expiredAt;
            return this;
        }
        public String getExpiredAt() {
            return this.expiredAt;
        }

        public ListApprovalsResponseBodyApprovals setRegionId(String regionId) {
            this.regionId = regionId;
            return this;
        }
        public String getRegionId() {
            return this.regionId;
        }

        public ListApprovalsResponseBodyApprovals setRequesterPrincipalId(String requesterPrincipalId) {
            this.requesterPrincipalId = requesterPrincipalId;
            return this;
        }
        public String getRequesterPrincipalId() {
            return this.requesterPrincipalId;
        }

        public ListApprovalsResponseBodyApprovals setRequesterPrincipalType(String requesterPrincipalType) {
            this.requesterPrincipalType = requesterPrincipalType;
            return this;
        }
        public String getRequesterPrincipalType() {
            return this.requesterPrincipalType;
        }

        public ListApprovalsResponseBodyApprovals setRiskSummary(String riskSummary) {
            this.riskSummary = riskSummary;
            return this;
        }
        public String getRiskSummary() {
            return this.riskSummary;
        }

        public ListApprovalsResponseBodyApprovals setServerAgentName(String serverAgentName) {
            this.serverAgentName = serverAgentName;
            return this;
        }
        public String getServerAgentName() {
            return this.serverAgentName;
        }

        public ListApprovalsResponseBodyApprovals setStatus(String status) {
            this.status = status;
            return this;
        }
        public String getStatus() {
            return this.status;
        }

        public ListApprovalsResponseBodyApprovals setTitle(String title) {
            this.title = title;
            return this;
        }
        public String getTitle() {
            return this.title;
        }

    }

}

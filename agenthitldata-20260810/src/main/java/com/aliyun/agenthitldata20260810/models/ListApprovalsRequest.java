// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agenthitldata20260810.models;

import com.aliyun.tea.*;

public class ListApprovalsRequest extends TeaModel {
    /**
     * <p>The maximum number of approvals to return per page. Valid values: 1 to 100. Default value: 10.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Omit this parameter for the first query. For subsequent queries, pass the NextToken value returned from the previous page as is. If you change the region, account, caller principal, query view, or status filter, restart the query from the first page. The example is desensitized.</p>
     * 
     * <strong>example:</strong>
     * <p>QVJDLnsiYmVmb3Jl****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The status filter for approvals. If you omit this parameter, approvals of all statuses are queried. Valid values:</p>
     * <ul>
     * <li>PENDING: The approval is pending.</li>
     * <li>APPROVED: The approval has been approved.</li>
     * <li>REJECTED: The approval has been rejected.</li>
     * <li>RECALLED: The approval has been recalled.</li>
     * <li>EXPIRED: The approval has expired.</li>
     * </ul>
     * 
     * <strong>example:</strong>
     * <p>PENDING</p>
     */
    @NameInMap("StatusFilter")
    public String statusFilter;

    /**
     * <p>The query view. Valid values:</p>
     * <ul>
     * <li>MyApprovals: Queries approvals initiated by the current principal.</li>
     * <li>MyAssignedApprovals: Queries approvals assigned to the current principal.</li>
     * <li>AllApprovals: Queries all approvals of the current tenant. Requires appropriate permissions.</li>
     * </ul>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>MyApprovals</p>
     */
    @NameInMap("ViewType")
    public String viewType;

    public static ListApprovalsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListApprovalsRequest self = new ListApprovalsRequest();
        return TeaModel.build(map, self);
    }

    public ListApprovalsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListApprovalsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListApprovalsRequest setStatusFilter(String statusFilter) {
        this.statusFilter = statusFilter;
        return this;
    }
    public String getStatusFilter() {
        return this.statusFilter;
    }

    public ListApprovalsRequest setViewType(String viewType) {
        this.viewType = viewType;
        return this;
    }
    public String getViewType() {
        return this.viewType;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListEscalationPoliciesResponseBody extends TeaModel {
    /**
     * <p>The list of alert escalation policies returned on the current page.</p>
     */
    @NameInMap("escalationPolicyList")
    public java.util.List<IncidentEscalationPolicyForView> escalationPolicyList;

    /**
     * <p>The maximum number of entries returned in the current request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token used to retrieve the next page. To retrieve the next page, pass this value to the nextToken request parameter. Pagination ends when the token is empty. Even if the number of entries on the current page reaches the value of maxResults, the next page may still be empty.</p>
     * 
     * <strong>example:</strong>
     * <p>ZXhhbXBsZS1jdXJzb3ItMQ==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>Id of the request</p>
     * 
     * <strong>example:</strong>
     * <p>cms_7c4b26d4eb314f7b829ae2fe78965103</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListEscalationPoliciesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListEscalationPoliciesResponseBody self = new ListEscalationPoliciesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListEscalationPoliciesResponseBody setEscalationPolicyList(java.util.List<IncidentEscalationPolicyForView> escalationPolicyList) {
        this.escalationPolicyList = escalationPolicyList;
        return this;
    }
    public java.util.List<IncidentEscalationPolicyForView> getEscalationPolicyList() {
        return this.escalationPolicyList;
    }

    public ListEscalationPoliciesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListEscalationPoliciesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListEscalationPoliciesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

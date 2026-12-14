// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class ListAlertEventIntegrationPoliciesResponseBody extends TeaModel {
    /**
     * <p>The list of integrations.</p>
     */
    @NameInMap("alertEventIntegrationPolicyList")
    public java.util.List<AlertEventIntegrationPolicyForView> alertEventIntegrationPolicyList;

    /**
     * <p>The maximum number of results returned.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>OCAQV0pBqldexv7EidbIZw==</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>264C3E89-BE6E-5F82-A484-CE9C2196C7DC</p>
     */
    @NameInMap("requestId")
    public String requestId;

    public static ListAlertEventIntegrationPoliciesResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListAlertEventIntegrationPoliciesResponseBody self = new ListAlertEventIntegrationPoliciesResponseBody();
        return TeaModel.build(map, self);
    }

    public ListAlertEventIntegrationPoliciesResponseBody setAlertEventIntegrationPolicyList(java.util.List<AlertEventIntegrationPolicyForView> alertEventIntegrationPolicyList) {
        this.alertEventIntegrationPolicyList = alertEventIntegrationPolicyList;
        return this;
    }
    public java.util.List<AlertEventIntegrationPolicyForView> getAlertEventIntegrationPolicyList() {
        return this.alertEventIntegrationPolicyList;
    }

    public ListAlertEventIntegrationPoliciesResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAlertEventIntegrationPoliciesResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAlertEventIntegrationPoliciesResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

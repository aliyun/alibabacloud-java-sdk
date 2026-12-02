// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListWorkspaceCrossAccountAcrConfigAgentsResponseBody extends TeaModel {
    /**
     * <p>The business status code.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>SUCCESS</p>
     */
    @NameInMap("code")
    public String code;

    /**
     * <p>The current pull role from the same snapshot as the confirmation credential.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>acs:ram::1234567890123456:role/acr-pull</p>
     */
    @NameInMap("currentPullRoleArn")
    public String currentPullRoleArn;

    /**
     * <p>The HTTP status code.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The impact confirmation credential issued by the server. The credential is bound to the tenant, workspace, instance, current role revision, and the complete set of associated agent IDs. A credential is also issued for an empty list.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-confirmation</p>
     */
    @NameInMap("impactToken")
    public String impactToken;

    /**
     * <p>The associated agents on the current page.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("items")
    public java.util.List<ListWorkspaceCrossAccountAcrConfigAgentsResponseBodyItems> items;

    /**
     * <p>If maxResults is omitted or set to 0 in the request, the default page size of 20 is returned.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The response message.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>success</p>
     */
    @NameInMap("message")
    public String message;

    /**
     * <p>The cursor for the next page. This parameter is empty for the last page.</p>
     * 
     * <strong>example:</strong>
     * <p>opaque-cursor</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The request ID.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>12345678-1234-1234-1234-123456789012</p>
     */
    @NameInMap("requestId")
    public String requestId;

    /**
     * <p>Indicates whether the request is successful.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>true</p>
     */
    @NameInMap("success")
    public Boolean success;

    /**
     * <p>The total number of deduplicated agents in the current snapshot.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("totalCount")
    public Long totalCount;

    public static ListWorkspaceCrossAccountAcrConfigAgentsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListWorkspaceCrossAccountAcrConfigAgentsResponseBody self = new ListWorkspaceCrossAccountAcrConfigAgentsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListWorkspaceCrossAccountAcrConfigAgentsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListWorkspaceCrossAccountAcrConfigAgentsResponseBody setCurrentPullRoleArn(String currentPullRoleArn) {
        this.currentPullRoleArn = currentPullRoleArn;
        return this;
    }
    public String getCurrentPullRoleArn() {
        return this.currentPullRoleArn;
    }

    public ListWorkspaceCrossAccountAcrConfigAgentsResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListWorkspaceCrossAccountAcrConfigAgentsResponseBody setImpactToken(String impactToken) {
        this.impactToken = impactToken;
        return this;
    }
    public String getImpactToken() {
        return this.impactToken;
    }

    public ListWorkspaceCrossAccountAcrConfigAgentsResponseBody setItems(java.util.List<ListWorkspaceCrossAccountAcrConfigAgentsResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListWorkspaceCrossAccountAcrConfigAgentsResponseBodyItems> getItems() {
        return this.items;
    }

    public ListWorkspaceCrossAccountAcrConfigAgentsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListWorkspaceCrossAccountAcrConfigAgentsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListWorkspaceCrossAccountAcrConfigAgentsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListWorkspaceCrossAccountAcrConfigAgentsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListWorkspaceCrossAccountAcrConfigAgentsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ListWorkspaceCrossAccountAcrConfigAgentsResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListWorkspaceCrossAccountAcrConfigAgentsResponseBodyItems extends TeaModel {
        /**
         * <p>The stable identifier of the associated agent.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>agent-orders</p>
         */
        @NameInMap("agentId")
        public String agentId;

        /**
         * <p>The display name of the associated agent.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Order Assistant</p>
         */
        @NameInMap("agentName")
        public String agentName;

        public static ListWorkspaceCrossAccountAcrConfigAgentsResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspaceCrossAccountAcrConfigAgentsResponseBodyItems self = new ListWorkspaceCrossAccountAcrConfigAgentsResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListWorkspaceCrossAccountAcrConfigAgentsResponseBodyItems setAgentId(String agentId) {
            this.agentId = agentId;
            return this;
        }
        public String getAgentId() {
            return this.agentId;
        }

        public ListWorkspaceCrossAccountAcrConfigAgentsResponseBodyItems setAgentName(String agentName) {
            this.agentName = agentName;
            return this;
        }
        public String getAgentName() {
            return this.agentName;
        }

    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListWorkspaceCrossAccountAcrConfigsResponseBody extends TeaModel {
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
     * <p>The HTTP status code.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>200</p>
     */
    @NameInMap("httpStatusCode")
    public Integer httpStatusCode;

    /**
     * <p>The instance configurations on the current page.</p>
     * <p>This parameter is required.</p>
     */
    @NameInMap("items")
    public java.util.List<ListWorkspaceCrossAccountAcrConfigsResponseBodyItems> items;

    /**
     * <p>The actual number of items per page. If maxResults is omitted or set to 0 in the request, the default page size of 20 is returned.</p>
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
     * <p>The cursor for the next page. Empty for the last page.</p>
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
     * <p>The total number of configurations matched under the current query conditions.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>2</p>
     */
    @NameInMap("totalCount")
    public Long totalCount;

    public static ListWorkspaceCrossAccountAcrConfigsResponseBody build(java.util.Map<String, ?> map) throws Exception {
        ListWorkspaceCrossAccountAcrConfigsResponseBody self = new ListWorkspaceCrossAccountAcrConfigsResponseBody();
        return TeaModel.build(map, self);
    }

    public ListWorkspaceCrossAccountAcrConfigsResponseBody setCode(String code) {
        this.code = code;
        return this;
    }
    public String getCode() {
        return this.code;
    }

    public ListWorkspaceCrossAccountAcrConfigsResponseBody setHttpStatusCode(Integer httpStatusCode) {
        this.httpStatusCode = httpStatusCode;
        return this;
    }
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    public ListWorkspaceCrossAccountAcrConfigsResponseBody setItems(java.util.List<ListWorkspaceCrossAccountAcrConfigsResponseBodyItems> items) {
        this.items = items;
        return this;
    }
    public java.util.List<ListWorkspaceCrossAccountAcrConfigsResponseBodyItems> getItems() {
        return this.items;
    }

    public ListWorkspaceCrossAccountAcrConfigsResponseBody setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListWorkspaceCrossAccountAcrConfigsResponseBody setMessage(String message) {
        this.message = message;
        return this;
    }
    public String getMessage() {
        return this.message;
    }

    public ListWorkspaceCrossAccountAcrConfigsResponseBody setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListWorkspaceCrossAccountAcrConfigsResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

    public ListWorkspaceCrossAccountAcrConfigsResponseBody setSuccess(Boolean success) {
        this.success = success;
        return this;
    }
    public Boolean getSuccess() {
        return this.success;
    }

    public ListWorkspaceCrossAccountAcrConfigsResponseBody setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static class ListWorkspaceCrossAccountAcrConfigsResponseBodyItems extends TeaModel {
        /**
         * <p>The ACR Enterprise instance ID of the account to which the image belongs. The instance is in the same region as the current workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cri-example</p>
         */
        @NameInMap("instanceId")
        public String instanceId;

        /**
         * <p>The ACR instance name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Production image instance</p>
         */
        @NameInMap("instanceName")
        public String instanceName;

        /**
         * <p>The RAM pull role ARN of the account to which the image belongs. The role trusts agentcore.aliyuncs.com and can query the instance.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:role/acr-pull</p>
         */
        @NameInMap("pullRoleArn")
        public String pullRoleArn;

        /**
         * <p>The number of agents that use this instance in at least one running version within the current workspace. The count is deduplicated by agentId and includes agents with direct pull and cache enabled.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        @NameInMap("relatedAgentCount")
        public Long relatedAgentCount;

        public static ListWorkspaceCrossAccountAcrConfigsResponseBodyItems build(java.util.Map<String, ?> map) throws Exception {
            ListWorkspaceCrossAccountAcrConfigsResponseBodyItems self = new ListWorkspaceCrossAccountAcrConfigsResponseBodyItems();
            return TeaModel.build(map, self);
        }

        public ListWorkspaceCrossAccountAcrConfigsResponseBodyItems setInstanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }
        public String getInstanceId() {
            return this.instanceId;
        }

        public ListWorkspaceCrossAccountAcrConfigsResponseBodyItems setInstanceName(String instanceName) {
            this.instanceName = instanceName;
            return this;
        }
        public String getInstanceName() {
            return this.instanceName;
        }

        public ListWorkspaceCrossAccountAcrConfigsResponseBodyItems setPullRoleArn(String pullRoleArn) {
            this.pullRoleArn = pullRoleArn;
            return this;
        }
        public String getPullRoleArn() {
            return this.pullRoleArn;
        }

        public ListWorkspaceCrossAccountAcrConfigsResponseBodyItems setRelatedAgentCount(Long relatedAgentCount) {
            this.relatedAgentCount = relatedAgentCount;
            return this;
        }
        public Long getRelatedAgentCount() {
            return this.relatedAgentCount;
        }

    }

}

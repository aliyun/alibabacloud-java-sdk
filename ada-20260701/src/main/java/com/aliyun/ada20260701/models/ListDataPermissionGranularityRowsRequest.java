// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ada20260701.models;

import com.aliyun.tea.*;

public class ListDataPermissionGranularityRowsRequest extends TeaModel {
    /**
     * <p>Optional. The business system user ID used to exactly filter authorization data.</p>
     * 
     * <strong>example:</strong>
     * <p>emp_001</p>
     */
    @NameInMap("CustomerUserId")
    public String customerUserId;

    /**
     * <p>Required. The ID of the destination permission granularity.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>dpgran_01j8example001</p>
     */
    @NameInMap("GranularityId")
    public String granularityId;

    /**
     * <p>Optional. The keyword used to perform a fuzzy search by business system user ID, permission dimension value, or remark.</p>
     * 
     * <strong>example:</strong>
     * <p>East China</p>
     */
    @NameInMap("Keyword")
    public String keyword;

    /**
     * <p>The minimum value is 1, and the default value is 100. If the value exceeds 100, it is processed as 100. Explicitly passing 0 returns a parameter error.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>Do not pass this parameter for the first request. When paginating, pass the value returned from the previous page and keep the filter conditions consistent. An empty string indicates the last page.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJvZmZzZXQiOjIwfQ</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    public static ListDataPermissionGranularityRowsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDataPermissionGranularityRowsRequest self = new ListDataPermissionGranularityRowsRequest();
        return TeaModel.build(map, self);
    }

    public ListDataPermissionGranularityRowsRequest setCustomerUserId(String customerUserId) {
        this.customerUserId = customerUserId;
        return this;
    }
    public String getCustomerUserId() {
        return this.customerUserId;
    }

    public ListDataPermissionGranularityRowsRequest setGranularityId(String granularityId) {
        this.granularityId = granularityId;
        return this;
    }
    public String getGranularityId() {
        return this.granularityId;
    }

    public ListDataPermissionGranularityRowsRequest setKeyword(String keyword) {
        this.keyword = keyword;
        return this;
    }
    public String getKeyword() {
        return this.keyword;
    }

    public ListDataPermissionGranularityRowsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListDataPermissionGranularityRowsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}

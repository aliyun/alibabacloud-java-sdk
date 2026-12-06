// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.websitebuild20250429.models;

import com.aliyun.tea.*;

public class ListAppLoginMethodsRequest extends TeaModel {
    /**
     * <p>Required. The Wanxiaozhi business instance ID. The ID must be 1 to 128 characters in length and can contain letters, digits, underscores, periods, colons, and hyphens.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>WS20261206090000000001</p>
     */
    @NameInMap("BizId")
    public String bizId;

    /**
     * <p>The reserved pagination field. This operation returns all valid logon methods for the instance at once. Omit this parameter when you call this operation.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The reserved pagination cursor field. This operation does not require pagination. Omit this parameter when you call this operation.</p>
     * 
     * <strong>example:</strong>
     * <p>page-cursor-example-001</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    public static ListAppLoginMethodsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAppLoginMethodsRequest self = new ListAppLoginMethodsRequest();
        return TeaModel.build(map, self);
    }

    public ListAppLoginMethodsRequest setBizId(String bizId) {
        this.bizId = bizId;
        return this;
    }
    public String getBizId() {
        return this.bizId;
    }

    public ListAppLoginMethodsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAppLoginMethodsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class ListIdentityProviderDepartmentsRequest extends TeaModel {
    /**
     * <p>The number of departments to return per page. Valid values: 1 to 50. Default value: 50.</p>
     * 
     * <strong>example:</strong>
     * <p>50</p>
     */
    @NameInMap("maxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token returned from the previous request. Do not specify this parameter for the first query. To continue pagination, keep the identity provider and parentDepartmentId unchanged and pass the token as is. An empty value or the absence of this parameter indicates that no subsequent pages exist at the current level.</p>
     * 
     * <strong>example:</strong>
     * <p>example-next-page-token</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    /**
     * <p>The ID of the parent department. Specify this parameter to query the direct child departments of the specified department. If you do not specify this parameter or leave it empty, the root level is queried without recursively returning all descendants. When expanding a node in the list, pass the ID of the node instead of its parentId.</p>
     * 
     * <strong>example:</strong>
     * <p>10001</p>
     */
    @NameInMap("parentDepartmentId")
    public String parentDepartmentId;

    public static ListIdentityProviderDepartmentsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListIdentityProviderDepartmentsRequest self = new ListIdentityProviderDepartmentsRequest();
        return TeaModel.build(map, self);
    }

    public ListIdentityProviderDepartmentsRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListIdentityProviderDepartmentsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListIdentityProviderDepartmentsRequest setParentDepartmentId(String parentDepartmentId) {
        this.parentDepartmentId = parentDepartmentId;
        return this;
    }
    public String getParentDepartmentId() {
        return this.parentDepartmentId;
    }

}

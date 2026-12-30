// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eiam_developerapi20220225.models;

import com.aliyun.tea.*;

public class ListAssumableCloudAccountRolesRequest extends TeaModel {
    /**
     * <p>Specifies whether to also query roles authorized through permission templates. Default value: false, which means only directly authorized roles are queried. If set to true, the results of both authorization methods are merged, deduplicated by role ID, and paginated. The same setting must be used for each page turn.</p>
     * 
     * <strong>example:</strong>
     * <p>false</p>
     */
    @NameInMap("includePermissionTemplateRoles")
    public Boolean includePermissionTemplateRoles;

    /**
     * <p>The maximum number of roles to return per page. Valid values: 1 to 100. Default value: 20.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("maxResults")
    public Long maxResults;

    /**
     * <p>The pagination token. Do not pass this parameter in the first query. For subsequent requests, pass the nextToken returned from the previous page as is. Do not pass this parameter when switching the query mode.</p>
     * 
     * <strong>example:</strong>
     * <p>NTxxxxxexample</p>
     */
    @NameInMap("nextToken")
    public String nextToken;

    public static ListAssumableCloudAccountRolesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAssumableCloudAccountRolesRequest self = new ListAssumableCloudAccountRolesRequest();
        return TeaModel.build(map, self);
    }

    public ListAssumableCloudAccountRolesRequest setIncludePermissionTemplateRoles(Boolean includePermissionTemplateRoles) {
        this.includePermissionTemplateRoles = includePermissionTemplateRoles;
        return this;
    }
    public Boolean getIncludePermissionTemplateRoles() {
        return this.includePermissionTemplateRoles;
    }

    public ListAssumableCloudAccountRolesRequest setMaxResults(Long maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Long getMaxResults() {
        return this.maxResults;
    }

    public ListAssumableCloudAccountRolesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}

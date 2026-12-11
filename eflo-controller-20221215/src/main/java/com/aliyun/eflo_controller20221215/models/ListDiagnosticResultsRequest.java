// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.eflo_controller20221215.models;

import com.aliyun.tea.*;

public class ListDiagnosticResultsRequest extends TeaModel {
    /**
     * <p>The diagnostic type. This parameter is required. If you do not specify this parameter, the API returns a 400 error (field required).</p>
     * 
     * <strong>example:</strong>
     * <p>NetDiag</p>
     */
    @NameInMap("DiagType")
    public String diagType;

    /**
     * <p>The maximum number of entries to return on each page during paging in a paged query. Valid values: 1 to 100. If you do not specify this parameter in the Settings, the default value is 10. If the specified value is greater than 100, the value 100 is used.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Long maxResults;

    /**
     * <p>The pagination token. Set the value to the NextToken value returned from the previous API call.</p>
     * 
     * <strong>example:</strong>
     * <p>a3f2224a5ec7224116c4f5246120****</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>The ID of the resource group.</p>
     * 
     * <strong>example:</strong>
     * <p>rg-acfmywpvugk****</p>
     */
    @NameInMap("ResourceGroupId")
    public String resourceGroupId;

    public static ListDiagnosticResultsRequest build(java.util.Map<String, ?> map) throws Exception {
        ListDiagnosticResultsRequest self = new ListDiagnosticResultsRequest();
        return TeaModel.build(map, self);
    }

    public ListDiagnosticResultsRequest setDiagType(String diagType) {
        this.diagType = diagType;
        return this;
    }
    public String getDiagType() {
        return this.diagType;
    }

    public ListDiagnosticResultsRequest setMaxResults(Long maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Long getMaxResults() {
        return this.maxResults;
    }

    public ListDiagnosticResultsRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListDiagnosticResultsRequest setResourceGroupId(String resourceGroupId) {
        this.resourceGroupId = resourceGroupId;
        return this;
    }
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

}

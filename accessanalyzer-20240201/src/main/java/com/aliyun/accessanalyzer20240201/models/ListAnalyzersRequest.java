// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class ListAnalyzersRequest extends TeaModel {
    /**
     * <p>The maximum number of analyzers to return in a single request.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJpbmRleCI6IjIifQ==</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    /**
     * <p>Filters the results by the scan scope of the analyzer.</p>
     * 
     * <strong>example:</strong>
     * <p>Account</p>
     */
    @NameInMap("Scope")
    public String scope;

    /**
     * <p>Filters the results by analyzer type.</p>
     * 
     * <strong>example:</strong>
     * <p>ExternalAccess</p>
     */
    @NameInMap("Type")
    public String type;

    public static ListAnalyzersRequest build(java.util.Map<String, ?> map) throws Exception {
        ListAnalyzersRequest self = new ListAnalyzersRequest();
        return TeaModel.build(map, self);
    }

    public ListAnalyzersRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListAnalyzersRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

    public ListAnalyzersRequest setScope(String scope) {
        this.scope = scope;
        return this;
    }
    public String getScope() {
        return this.scope;
    }

    public ListAnalyzersRequest setType(String type) {
        this.type = type;
        return this;
    }
    public String getType() {
        return this.type;
    }

}

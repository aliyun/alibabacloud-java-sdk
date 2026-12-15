// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class ListArchiveRulesRequest extends TeaModel {
    /**
     * <p>The analyzer name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>MyAnalyzer</p>
     */
    @NameInMap("AnalyzerName")
    public String analyzerName;

    /**
     * <p>The maximum number of archive rules to return in a single request.</p>
     * 
     * <strong>example:</strong>
     * <p>10</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token. Leave this parameter empty for the first request. For subsequent requests, use the NextToken value returned in the previous response.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJpbmRleCI6IjIifQ==</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    public static ListArchiveRulesRequest build(java.util.Map<String, ?> map) throws Exception {
        ListArchiveRulesRequest self = new ListArchiveRulesRequest();
        return TeaModel.build(map, self);
    }

    public ListArchiveRulesRequest setAnalyzerName(String analyzerName) {
        this.analyzerName = analyzerName;
        return this;
    }
    public String getAnalyzerName() {
        return this.analyzerName;
    }

    public ListArchiveRulesRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public ListArchiveRulesRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}

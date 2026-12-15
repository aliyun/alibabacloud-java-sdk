// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GetFindingRecommendationRequest extends TeaModel {
    /**
     * <p>The analyzer name.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>analyzer-example</p>
     */
    @NameInMap("AnalyzerName")
    public String analyzerName;

    /**
     * <p>The ID of the finding.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>fffdab46-bf80-4d2e-a9c5-cbcfa091f44a</p>
     */
    @NameInMap("FindingId")
    public String findingId;

    /**
     * <p>The maximum number of governance recommendations to return in a single request.</p>
     * 
     * <strong>example:</strong>
     * <p>20</p>
     */
    @NameInMap("MaxResults")
    public Integer maxResults;

    /**
     * <p>The pagination token for the next page of data. If this parameter is empty, the first page is returned.</p>
     * 
     * <strong>example:</strong>
     * <p>eyJpbmRleCI6IjIifQ==</p>
     */
    @NameInMap("NextToken")
    public String nextToken;

    public static GetFindingRecommendationRequest build(java.util.Map<String, ?> map) throws Exception {
        GetFindingRecommendationRequest self = new GetFindingRecommendationRequest();
        return TeaModel.build(map, self);
    }

    public GetFindingRecommendationRequest setAnalyzerName(String analyzerName) {
        this.analyzerName = analyzerName;
        return this;
    }
    public String getAnalyzerName() {
        return this.analyzerName;
    }

    public GetFindingRecommendationRequest setFindingId(String findingId) {
        this.findingId = findingId;
        return this;
    }
    public String getFindingId() {
        return this.findingId;
    }

    public GetFindingRecommendationRequest setMaxResults(Integer maxResults) {
        this.maxResults = maxResults;
        return this;
    }
    public Integer getMaxResults() {
        return this.maxResults;
    }

    public GetFindingRecommendationRequest setNextToken(String nextToken) {
        this.nextToken = nextToken;
        return this;
    }
    public String getNextToken() {
        return this.nextToken;
    }

}

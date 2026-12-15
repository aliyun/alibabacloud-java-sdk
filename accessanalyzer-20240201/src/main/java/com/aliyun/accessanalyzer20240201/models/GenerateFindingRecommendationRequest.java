// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GenerateFindingRecommendationRequest extends TeaModel {
    /**
     * <p>The name of the analyzer.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>MyAnalyzer</p>
     */
    @NameInMap("AnalyzerName")
    public String analyzerName;

    /**
     * <p>The ID of the finding.</p>
     * <p>This parameter is required.</p>
     * 
     * <strong>example:</strong>
     * <p>fd0c7370-3cae-4c80-a01d-6a05dfb707e4</p>
     */
    @NameInMap("FindingId")
    public String findingId;

    public static GenerateFindingRecommendationRequest build(java.util.Map<String, ?> map) throws Exception {
        GenerateFindingRecommendationRequest self = new GenerateFindingRecommendationRequest();
        return TeaModel.build(map, self);
    }

    public GenerateFindingRecommendationRequest setAnalyzerName(String analyzerName) {
        this.analyzerName = analyzerName;
        return this;
    }
    public String getAnalyzerName() {
        return this.analyzerName;
    }

    public GenerateFindingRecommendationRequest setFindingId(String findingId) {
        this.findingId = findingId;
        return this;
    }
    public String getFindingId() {
        return this.findingId;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GenerateFindingRecommendationResponseBody extends TeaModel {
    /**
     * <p>The request ID.</p>
     * 
     * <strong>example:</strong>
     * <p>6C1967B2-82F1-5C18-99AF-D887720EEA28</p>
     */
    @NameInMap("RequestId")
    public String requestId;

    public static GenerateFindingRecommendationResponseBody build(java.util.Map<String, ?> map) throws Exception {
        GenerateFindingRecommendationResponseBody self = new GenerateFindingRecommendationResponseBody();
        return TeaModel.build(map, self);
    }

    public GenerateFindingRecommendationResponseBody setRequestId(String requestId) {
        this.requestId = requestId;
        return this;
    }
    public String getRequestId() {
        return this.requestId;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GenerateFindingRecommendationResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GenerateFindingRecommendationResponseBody body;

    public static GenerateFindingRecommendationResponse build(java.util.Map<String, ?> map) throws Exception {
        GenerateFindingRecommendationResponse self = new GenerateFindingRecommendationResponse();
        return TeaModel.build(map, self);
    }

    public GenerateFindingRecommendationResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GenerateFindingRecommendationResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GenerateFindingRecommendationResponse setBody(GenerateFindingRecommendationResponseBody body) {
        this.body = body;
        return this;
    }
    public GenerateFindingRecommendationResponseBody getBody() {
        return this.body;
    }

}

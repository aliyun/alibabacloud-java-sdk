// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.accessanalyzer20240201.models;

import com.aliyun.tea.*;

public class GetFindingRecommendationResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetFindingRecommendationResponseBody body;

    public static GetFindingRecommendationResponse build(java.util.Map<String, ?> map) throws Exception {
        GetFindingRecommendationResponse self = new GetFindingRecommendationResponse();
        return TeaModel.build(map, self);
    }

    public GetFindingRecommendationResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetFindingRecommendationResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetFindingRecommendationResponse setBody(GetFindingRecommendationResponseBody body) {
        this.body = body;
        return this;
    }
    public GetFindingRecommendationResponseBody getBody() {
        return this.body;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMvRecommendationResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetMvRecommendationResponseBody body;

    public static GetMvRecommendationResponse build(java.util.Map<String, ?> map) throws Exception {
        GetMvRecommendationResponse self = new GetMvRecommendationResponse();
        return TeaModel.build(map, self);
    }

    public GetMvRecommendationResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetMvRecommendationResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetMvRecommendationResponse setBody(GetMvRecommendationResponseBody body) {
        this.body = body;
        return this;
    }
    public GetMvRecommendationResponseBody getBody() {
        return this.body;
    }

}

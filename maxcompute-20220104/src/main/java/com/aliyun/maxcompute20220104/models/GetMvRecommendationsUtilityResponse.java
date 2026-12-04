// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMvRecommendationsUtilityResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetMvRecommendationsUtilityResponseBody body;

    public static GetMvRecommendationsUtilityResponse build(java.util.Map<String, ?> map) throws Exception {
        GetMvRecommendationsUtilityResponse self = new GetMvRecommendationsUtilityResponse();
        return TeaModel.build(map, self);
    }

    public GetMvRecommendationsUtilityResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetMvRecommendationsUtilityResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetMvRecommendationsUtilityResponse setBody(GetMvRecommendationsUtilityResponseBody body) {
        this.body = body;
        return this;
    }
    public GetMvRecommendationsUtilityResponseBody getBody() {
        return this.body;
    }

}

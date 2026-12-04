// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class GetMvRecommendationsUtilityByProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetMvRecommendationsUtilityByProjectResponseBody body;

    public static GetMvRecommendationsUtilityByProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        GetMvRecommendationsUtilityByProjectResponse self = new GetMvRecommendationsUtilityByProjectResponse();
        return TeaModel.build(map, self);
    }

    public GetMvRecommendationsUtilityByProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetMvRecommendationsUtilityByProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetMvRecommendationsUtilityByProjectResponse setBody(GetMvRecommendationsUtilityByProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public GetMvRecommendationsUtilityByProjectResponseBody getBody() {
        return this.body;
    }

}

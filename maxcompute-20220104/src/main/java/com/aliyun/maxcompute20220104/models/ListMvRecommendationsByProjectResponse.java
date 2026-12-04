// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListMvRecommendationsByProjectResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListMvRecommendationsByProjectResponseBody body;

    public static ListMvRecommendationsByProjectResponse build(java.util.Map<String, ?> map) throws Exception {
        ListMvRecommendationsByProjectResponse self = new ListMvRecommendationsByProjectResponse();
        return TeaModel.build(map, self);
    }

    public ListMvRecommendationsByProjectResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListMvRecommendationsByProjectResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListMvRecommendationsByProjectResponse setBody(ListMvRecommendationsByProjectResponseBody body) {
        this.body = body;
        return this;
    }
    public ListMvRecommendationsByProjectResponseBody getBody() {
        return this.body;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListMvRecommendationsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListMvRecommendationsResponseBody body;

    public static ListMvRecommendationsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListMvRecommendationsResponse self = new ListMvRecommendationsResponse();
        return TeaModel.build(map, self);
    }

    public ListMvRecommendationsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListMvRecommendationsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListMvRecommendationsResponse setBody(ListMvRecommendationsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListMvRecommendationsResponseBody getBody() {
        return this.body;
    }

}

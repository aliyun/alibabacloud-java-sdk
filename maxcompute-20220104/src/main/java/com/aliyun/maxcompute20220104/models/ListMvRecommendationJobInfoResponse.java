// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListMvRecommendationJobInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListMvRecommendationJobInfoResponseBody body;

    public static ListMvRecommendationJobInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        ListMvRecommendationJobInfoResponse self = new ListMvRecommendationJobInfoResponse();
        return TeaModel.build(map, self);
    }

    public ListMvRecommendationJobInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListMvRecommendationJobInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListMvRecommendationJobInfoResponse setBody(ListMvRecommendationJobInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public ListMvRecommendationJobInfoResponseBody getBody() {
        return this.body;
    }

}

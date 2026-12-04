// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListSimilarJobInfosResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListSimilarJobInfosResponseBody body;

    public static ListSimilarJobInfosResponse build(java.util.Map<String, ?> map) throws Exception {
        ListSimilarJobInfosResponse self = new ListSimilarJobInfosResponse();
        return TeaModel.build(map, self);
    }

    public ListSimilarJobInfosResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListSimilarJobInfosResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListSimilarJobInfosResponse setBody(ListSimilarJobInfosResponseBody body) {
        this.body = body;
        return this;
    }
    public ListSimilarJobInfosResponseBody getBody() {
        return this.body;
    }

}

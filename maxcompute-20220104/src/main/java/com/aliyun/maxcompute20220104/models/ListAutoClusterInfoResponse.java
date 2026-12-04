// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoClusterInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAutoClusterInfoResponseBody body;

    public static ListAutoClusterInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAutoClusterInfoResponse self = new ListAutoClusterInfoResponse();
        return TeaModel.build(map, self);
    }

    public ListAutoClusterInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAutoClusterInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAutoClusterInfoResponse setBody(ListAutoClusterInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAutoClusterInfoResponseBody getBody() {
        return this.body;
    }

}

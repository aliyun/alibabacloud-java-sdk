// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoClusterJobInfoResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAutoClusterJobInfoResponseBody body;

    public static ListAutoClusterJobInfoResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAutoClusterJobInfoResponse self = new ListAutoClusterJobInfoResponse();
        return TeaModel.build(map, self);
    }

    public ListAutoClusterJobInfoResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAutoClusterJobInfoResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAutoClusterJobInfoResponse setBody(ListAutoClusterJobInfoResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAutoClusterJobInfoResponseBody getBody() {
        return this.body;
    }

}

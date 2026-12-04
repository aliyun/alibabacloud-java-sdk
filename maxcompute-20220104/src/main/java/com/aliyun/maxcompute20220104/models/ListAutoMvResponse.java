// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class ListAutoMvResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAutoMvResponseBody body;

    public static ListAutoMvResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAutoMvResponse self = new ListAutoMvResponse();
        return TeaModel.build(map, self);
    }

    public ListAutoMvResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAutoMvResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAutoMvResponse setBody(ListAutoMvResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAutoMvResponseBody getBody() {
        return this.body;
    }

}

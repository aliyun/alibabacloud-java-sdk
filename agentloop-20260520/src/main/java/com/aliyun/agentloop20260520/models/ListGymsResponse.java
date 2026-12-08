// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListGymsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListGymsResponseBody body;

    public static ListGymsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListGymsResponse self = new ListGymsResponse();
        return TeaModel.build(map, self);
    }

    public ListGymsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListGymsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListGymsResponse setBody(ListGymsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListGymsResponseBody getBody() {
        return this.body;
    }

}

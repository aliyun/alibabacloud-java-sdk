// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class ListLoopieThreadsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListLoopieThreadsResponseBody body;

    public static ListLoopieThreadsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListLoopieThreadsResponse self = new ListLoopieThreadsResponse();
        return TeaModel.build(map, self);
    }

    public ListLoopieThreadsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListLoopieThreadsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListLoopieThreadsResponse setBody(ListLoopieThreadsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListLoopieThreadsResponseBody getBody() {
        return this.body;
    }

}

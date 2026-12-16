// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListChokePointNodeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListChokePointNodeResponseBody body;

    public static ListChokePointNodeResponse build(java.util.Map<String, ?> map) throws Exception {
        ListChokePointNodeResponse self = new ListChokePointNodeResponse();
        return TeaModel.build(map, self);
    }

    public ListChokePointNodeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListChokePointNodeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListChokePointNodeResponse setBody(ListChokePointNodeResponseBody body) {
        this.body = body;
        return this;
    }
    public ListChokePointNodeResponseBody getBody() {
        return this.body;
    }

}

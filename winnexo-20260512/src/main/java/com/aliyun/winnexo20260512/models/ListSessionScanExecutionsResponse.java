// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.winnexo20260512.models;

import com.aliyun.tea.*;

public class ListSessionScanExecutionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListSessionScanExecutionsResponseBody body;

    public static ListSessionScanExecutionsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListSessionScanExecutionsResponse self = new ListSessionScanExecutionsResponse();
        return TeaModel.build(map, self);
    }

    public ListSessionScanExecutionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListSessionScanExecutionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListSessionScanExecutionsResponse setBody(ListSessionScanExecutionsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListSessionScanExecutionsResponseBody getBody() {
        return this.body;
    }

}

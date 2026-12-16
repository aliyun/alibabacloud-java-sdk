// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListAttackSurfacePathEventResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAttackSurfacePathEventResponseBody body;

    public static ListAttackSurfacePathEventResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAttackSurfacePathEventResponse self = new ListAttackSurfacePathEventResponse();
        return TeaModel.build(map, self);
    }

    public ListAttackSurfacePathEventResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAttackSurfacePathEventResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAttackSurfacePathEventResponse setBody(ListAttackSurfacePathEventResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAttackSurfacePathEventResponseBody getBody() {
        return this.body;
    }

}

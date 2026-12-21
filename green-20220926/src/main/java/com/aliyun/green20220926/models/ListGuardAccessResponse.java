// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.green20220926.models;

import com.aliyun.tea.*;

public class ListGuardAccessResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListGuardAccessResponseBody body;

    public static ListGuardAccessResponse build(java.util.Map<String, ?> map) throws Exception {
        ListGuardAccessResponse self = new ListGuardAccessResponse();
        return TeaModel.build(map, self);
    }

    public ListGuardAccessResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListGuardAccessResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListGuardAccessResponse setBody(ListGuardAccessResponseBody body) {
        this.body = body;
        return this;
    }
    public ListGuardAccessResponseBody getBody() {
        return this.body;
    }

}

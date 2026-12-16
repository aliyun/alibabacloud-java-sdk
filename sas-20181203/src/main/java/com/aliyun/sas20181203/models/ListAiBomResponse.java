// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListAiBomResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListAiBomResponseBody body;

    public static ListAiBomResponse build(java.util.Map<String, ?> map) throws Exception {
        ListAiBomResponse self = new ListAiBomResponse();
        return TeaModel.build(map, self);
    }

    public ListAiBomResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListAiBomResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListAiBomResponse setBody(ListAiBomResponseBody body) {
        this.body = body;
        return this;
    }
    public ListAiBomResponseBody getBody() {
        return this.body;
    }

}

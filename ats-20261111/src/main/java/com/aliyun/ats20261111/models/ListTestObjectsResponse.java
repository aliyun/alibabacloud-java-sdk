// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListTestObjectsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListTestObjectsResponseBody body;

    public static ListTestObjectsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListTestObjectsResponse self = new ListTestObjectsResponse();
        return TeaModel.build(map, self);
    }

    public ListTestObjectsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListTestObjectsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListTestObjectsResponse setBody(ListTestObjectsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListTestObjectsResponseBody getBody() {
        return this.body;
    }

}

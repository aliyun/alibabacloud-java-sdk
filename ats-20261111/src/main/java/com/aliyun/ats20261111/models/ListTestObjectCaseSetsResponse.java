// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListTestObjectCaseSetsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListTestObjectCaseSetsResponseBody body;

    public static ListTestObjectCaseSetsResponse build(java.util.Map<String, ?> map) throws Exception {
        ListTestObjectCaseSetsResponse self = new ListTestObjectCaseSetsResponse();
        return TeaModel.build(map, self);
    }

    public ListTestObjectCaseSetsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListTestObjectCaseSetsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListTestObjectCaseSetsResponse setBody(ListTestObjectCaseSetsResponseBody body) {
        this.body = body;
        return this;
    }
    public ListTestObjectCaseSetsResponseBody getBody() {
        return this.body;
    }

}

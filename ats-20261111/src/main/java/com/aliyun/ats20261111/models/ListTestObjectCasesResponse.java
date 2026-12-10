// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ats20261111.models;

import com.aliyun.tea.*;

public class ListTestObjectCasesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListTestObjectCasesResponseBody body;

    public static ListTestObjectCasesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListTestObjectCasesResponse self = new ListTestObjectCasesResponse();
        return TeaModel.build(map, self);
    }

    public ListTestObjectCasesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListTestObjectCasesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListTestObjectCasesResponse setBody(ListTestObjectCasesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListTestObjectCasesResponseBody getBody() {
        return this.body;
    }

}

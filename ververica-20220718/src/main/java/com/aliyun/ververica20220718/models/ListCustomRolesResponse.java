// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ververica20220718.models;

import com.aliyun.tea.*;

public class ListCustomRolesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListCustomRolesResponseBody body;

    public static ListCustomRolesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListCustomRolesResponse self = new ListCustomRolesResponse();
        return TeaModel.build(map, self);
    }

    public ListCustomRolesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListCustomRolesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListCustomRolesResponse setBody(ListCustomRolesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListCustomRolesResponseBody getBody() {
        return this.body;
    }

}

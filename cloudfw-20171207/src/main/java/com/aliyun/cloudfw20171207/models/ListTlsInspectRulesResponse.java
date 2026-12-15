// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cloudfw20171207.models;

import com.aliyun.tea.*;

public class ListTlsInspectRulesResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListTlsInspectRulesResponseBody body;

    public static ListTlsInspectRulesResponse build(java.util.Map<String, ?> map) throws Exception {
        ListTlsInspectRulesResponse self = new ListTlsInspectRulesResponse();
        return TeaModel.build(map, self);
    }

    public ListTlsInspectRulesResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListTlsInspectRulesResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListTlsInspectRulesResponse setBody(ListTlsInspectRulesResponseBody body) {
        this.body = body;
        return this;
    }
    public ListTlsInspectRulesResponseBody getBody() {
        return this.body;
    }

}

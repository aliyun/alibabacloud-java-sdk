// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sas20181203.models;

import com.aliyun.tea.*;

public class ListUserClawInstanceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ListUserClawInstanceResponseBody body;

    public static ListUserClawInstanceResponse build(java.util.Map<String, ?> map) throws Exception {
        ListUserClawInstanceResponse self = new ListUserClawInstanceResponse();
        return TeaModel.build(map, self);
    }

    public ListUserClawInstanceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ListUserClawInstanceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ListUserClawInstanceResponse setBody(ListUserClawInstanceResponseBody body) {
        this.body = body;
        return this;
    }
    public ListUserClawInstanceResponseBody getBody() {
        return this.body;
    }

}

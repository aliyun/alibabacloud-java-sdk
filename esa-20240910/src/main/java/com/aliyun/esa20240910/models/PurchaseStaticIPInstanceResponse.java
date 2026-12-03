// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.esa20240910.models;

import com.aliyun.tea.*;

public class PurchaseStaticIPInstanceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public PurchaseStaticIPInstanceResponseBody body;

    public static PurchaseStaticIPInstanceResponse build(java.util.Map<String, ?> map) throws Exception {
        PurchaseStaticIPInstanceResponse self = new PurchaseStaticIPInstanceResponse();
        return TeaModel.build(map, self);
    }

    public PurchaseStaticIPInstanceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public PurchaseStaticIPInstanceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public PurchaseStaticIPInstanceResponse setBody(PurchaseStaticIPInstanceResponseBody body) {
        this.body = body;
        return this;
    }
    public PurchaseStaticIPInstanceResponseBody getBody() {
        return this.body;
    }

}

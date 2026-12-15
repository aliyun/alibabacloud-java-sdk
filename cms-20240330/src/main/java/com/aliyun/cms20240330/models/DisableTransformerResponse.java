// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DisableTransformerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DisableTransformerResponseBody body;

    public static DisableTransformerResponse build(java.util.Map<String, ?> map) throws Exception {
        DisableTransformerResponse self = new DisableTransformerResponse();
        return TeaModel.build(map, self);
    }

    public DisableTransformerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DisableTransformerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DisableTransformerResponse setBody(DisableTransformerResponseBody body) {
        this.body = body;
        return this;
    }
    public DisableTransformerResponseBody getBody() {
        return this.body;
    }

}

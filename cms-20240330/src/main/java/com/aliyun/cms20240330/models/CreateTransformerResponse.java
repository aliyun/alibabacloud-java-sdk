// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateTransformerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateTransformerResponseBody body;

    public static CreateTransformerResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateTransformerResponse self = new CreateTransformerResponse();
        return TeaModel.build(map, self);
    }

    public CreateTransformerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateTransformerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateTransformerResponse setBody(CreateTransformerResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateTransformerResponseBody getBody() {
        return this.body;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class DeleteTransformerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteTransformerResponseBody body;

    public static DeleteTransformerResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteTransformerResponse self = new DeleteTransformerResponse();
        return TeaModel.build(map, self);
    }

    public DeleteTransformerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteTransformerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteTransformerResponse setBody(DeleteTransformerResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteTransformerResponseBody getBody() {
        return this.body;
    }

}

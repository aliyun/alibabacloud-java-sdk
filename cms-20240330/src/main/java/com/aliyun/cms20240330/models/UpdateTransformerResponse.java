// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class UpdateTransformerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateTransformerResponseBody body;

    public static UpdateTransformerResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateTransformerResponse self = new UpdateTransformerResponse();
        return TeaModel.build(map, self);
    }

    public UpdateTransformerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateTransformerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateTransformerResponse setBody(UpdateTransformerResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateTransformerResponseBody getBody() {
        return this.body;
    }

}

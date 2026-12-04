// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.maxcompute20220104.models;

import com.aliyun.tea.*;

public class CreateLivyServerResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateLivyServerResponseBody body;

    public static CreateLivyServerResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateLivyServerResponse self = new CreateLivyServerResponse();
        return TeaModel.build(map, self);
    }

    public CreateLivyServerResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateLivyServerResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateLivyServerResponse setBody(CreateLivyServerResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateLivyServerResponseBody getBody() {
        return this.body;
    }

}

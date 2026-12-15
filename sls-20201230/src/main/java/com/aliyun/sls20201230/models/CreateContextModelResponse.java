// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateContextModelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateContextModelResponseBody body;

    public static CreateContextModelResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateContextModelResponse self = new CreateContextModelResponse();
        return TeaModel.build(map, self);
    }

    public CreateContextModelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateContextModelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateContextModelResponse setBody(CreateContextModelResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateContextModelResponseBody getBody() {
        return this.body;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateSourceModelResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateSourceModelResponseBody body;

    public static CreateSourceModelResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateSourceModelResponse self = new CreateSourceModelResponse();
        return TeaModel.build(map, self);
    }

    public CreateSourceModelResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateSourceModelResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateSourceModelResponse setBody(CreateSourceModelResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateSourceModelResponseBody getBody() {
        return this.body;
    }

}

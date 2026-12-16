// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataworks_public20240518.models;

import com.aliyun.tea.*;

public class CreateReferenceFileResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateReferenceFileResponseBody body;

    public static CreateReferenceFileResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateReferenceFileResponse self = new CreateReferenceFileResponse();
        return TeaModel.build(map, self);
    }

    public CreateReferenceFileResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateReferenceFileResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateReferenceFileResponse setBody(CreateReferenceFileResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateReferenceFileResponseBody getBody() {
        return this.body;
    }

}

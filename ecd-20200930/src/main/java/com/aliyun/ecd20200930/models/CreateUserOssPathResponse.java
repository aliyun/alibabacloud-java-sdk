// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.ecd20200930.models;

import com.aliyun.tea.*;

public class CreateUserOssPathResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateUserOssPathResponseBody body;

    public static CreateUserOssPathResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateUserOssPathResponse self = new CreateUserOssPathResponse();
        return TeaModel.build(map, self);
    }

    public CreateUserOssPathResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateUserOssPathResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateUserOssPathResponse setBody(CreateUserOssPathResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateUserOssPathResponseBody getBody() {
        return this.body;
    }

}

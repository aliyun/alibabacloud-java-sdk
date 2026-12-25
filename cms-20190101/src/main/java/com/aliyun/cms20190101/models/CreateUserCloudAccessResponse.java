// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20190101.models;

import com.aliyun.tea.*;

public class CreateUserCloudAccessResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateUserCloudAccessResponseBody body;

    public static CreateUserCloudAccessResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateUserCloudAccessResponse self = new CreateUserCloudAccessResponse();
        return TeaModel.build(map, self);
    }

    public CreateUserCloudAccessResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateUserCloudAccessResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateUserCloudAccessResponse setBody(CreateUserCloudAccessResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateUserCloudAccessResponseBody getBody() {
        return this.body;
    }

}

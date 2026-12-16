// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.clickhouse20230522.models;

import com.aliyun.tea.*;

public class CreateLangfuseInstanceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateLangfuseInstanceResponseBody body;

    public static CreateLangfuseInstanceResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateLangfuseInstanceResponse self = new CreateLangfuseInstanceResponse();
        return TeaModel.build(map, self);
    }

    public CreateLangfuseInstanceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateLangfuseInstanceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateLangfuseInstanceResponse setBody(CreateLangfuseInstanceResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateLangfuseInstanceResponseBody getBody() {
        return this.body;
    }

}

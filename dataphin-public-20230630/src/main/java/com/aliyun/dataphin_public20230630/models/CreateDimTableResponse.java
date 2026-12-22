// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateDimTableResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateDimTableResponseBody body;

    public static CreateDimTableResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateDimTableResponse self = new CreateDimTableResponse();
        return TeaModel.build(map, self);
    }

    public CreateDimTableResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateDimTableResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateDimTableResponse setBody(CreateDimTableResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateDimTableResponseBody getBody() {
        return this.body;
    }

}

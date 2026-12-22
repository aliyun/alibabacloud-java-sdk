// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.dataphin_public20230630.models;

import com.aliyun.tea.*;

public class CreateFactTableResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateFactTableResponseBody body;

    public static CreateFactTableResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateFactTableResponse self = new CreateFactTableResponse();
        return TeaModel.build(map, self);
    }

    public CreateFactTableResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateFactTableResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateFactTableResponse setBody(CreateFactTableResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateFactTableResponseBody getBody() {
        return this.body;
    }

}

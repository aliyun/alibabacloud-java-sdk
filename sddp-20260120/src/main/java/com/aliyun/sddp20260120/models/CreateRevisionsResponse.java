// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sddp20260120.models;

import com.aliyun.tea.*;

public class CreateRevisionsResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateRevisionsResponseBody body;

    public static CreateRevisionsResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateRevisionsResponse self = new CreateRevisionsResponse();
        return TeaModel.build(map, self);
    }

    public CreateRevisionsResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateRevisionsResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateRevisionsResponse setBody(CreateRevisionsResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateRevisionsResponseBody getBody() {
        return this.body;
    }

}

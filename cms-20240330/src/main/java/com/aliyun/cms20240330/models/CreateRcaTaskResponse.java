// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.cms20240330.models;

import com.aliyun.tea.*;

public class CreateRcaTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateRcaTaskResponseBody body;

    public static CreateRcaTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateRcaTaskResponse self = new CreateRcaTaskResponse();
        return TeaModel.build(map, self);
    }

    public CreateRcaTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateRcaTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateRcaTaskResponse setBody(CreateRcaTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateRcaTaskResponseBody getBody() {
        return this.body;
    }

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class CreateLoopieThreadResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateLoopieThreadResponseBody body;

    public static CreateLoopieThreadResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateLoopieThreadResponse self = new CreateLoopieThreadResponse();
        return TeaModel.build(map, self);
    }

    public CreateLoopieThreadResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateLoopieThreadResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateLoopieThreadResponse setBody(CreateLoopieThreadResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateLoopieThreadResponseBody getBody() {
        return this.body;
    }

}

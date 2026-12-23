// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class CreateLoopieAgentResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateLoopieAgentResponseBody body;

    public static CreateLoopieAgentResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateLoopieAgentResponse self = new CreateLoopieAgentResponse();
        return TeaModel.build(map, self);
    }

    public CreateLoopieAgentResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateLoopieAgentResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateLoopieAgentResponse setBody(CreateLoopieAgentResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateLoopieAgentResponseBody getBody() {
        return this.body;
    }

}

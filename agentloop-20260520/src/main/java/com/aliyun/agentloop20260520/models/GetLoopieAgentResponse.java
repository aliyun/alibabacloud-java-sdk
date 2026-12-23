// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GetLoopieAgentResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetLoopieAgentResponseBody body;

    public static GetLoopieAgentResponse build(java.util.Map<String, ?> map) throws Exception {
        GetLoopieAgentResponse self = new GetLoopieAgentResponse();
        return TeaModel.build(map, self);
    }

    public GetLoopieAgentResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetLoopieAgentResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetLoopieAgentResponse setBody(GetLoopieAgentResponseBody body) {
        this.body = body;
        return this;
    }
    public GetLoopieAgentResponseBody getBody() {
        return this.body;
    }

}

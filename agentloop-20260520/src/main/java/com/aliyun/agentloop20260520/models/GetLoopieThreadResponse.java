// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class GetLoopieThreadResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetLoopieThreadResponseBody body;

    public static GetLoopieThreadResponse build(java.util.Map<String, ?> map) throws Exception {
        GetLoopieThreadResponse self = new GetLoopieThreadResponse();
        return TeaModel.build(map, self);
    }

    public GetLoopieThreadResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetLoopieThreadResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetLoopieThreadResponse setBody(GetLoopieThreadResponseBody body) {
        this.body = body;
        return this;
    }
    public GetLoopieThreadResponseBody getBody() {
        return this.body;
    }

}

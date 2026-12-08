// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentloop20260520.models;

import com.aliyun.tea.*;

public class InvokeGymActionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public InvokeGymActionResponseBody body;

    public static InvokeGymActionResponse build(java.util.Map<String, ?> map) throws Exception {
        InvokeGymActionResponse self = new InvokeGymActionResponse();
        return TeaModel.build(map, self);
    }

    public InvokeGymActionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public InvokeGymActionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public InvokeGymActionResponse setBody(InvokeGymActionResponseBody body) {
        this.body = body;
        return this;
    }
    public InvokeGymActionResponseBody getBody() {
        return this.body;
    }

}

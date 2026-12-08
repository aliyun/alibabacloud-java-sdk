// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class InterruptAgentSessionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public InterruptAgentSessionResponseBody body;

    public static InterruptAgentSessionResponse build(java.util.Map<String, ?> map) throws Exception {
        InterruptAgentSessionResponse self = new InterruptAgentSessionResponse();
        return TeaModel.build(map, self);
    }

    public InterruptAgentSessionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public InterruptAgentSessionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public InterruptAgentSessionResponse setBody(InterruptAgentSessionResponseBody body) {
        this.body = body;
        return this;
    }
    public InterruptAgentSessionResponseBody getBody() {
        return this.body;
    }

}

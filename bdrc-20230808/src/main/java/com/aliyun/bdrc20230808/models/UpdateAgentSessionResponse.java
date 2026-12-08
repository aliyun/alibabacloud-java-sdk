// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class UpdateAgentSessionResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateAgentSessionResponseBody body;

    public static UpdateAgentSessionResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateAgentSessionResponse self = new UpdateAgentSessionResponse();
        return TeaModel.build(map, self);
    }

    public UpdateAgentSessionResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateAgentSessionResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateAgentSessionResponse setBody(UpdateAgentSessionResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateAgentSessionResponseBody getBody() {
        return this.body;
    }

}

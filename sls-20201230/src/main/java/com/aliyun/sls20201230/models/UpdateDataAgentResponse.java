// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class UpdateDataAgentResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public UpdateDataAgentResponseBody body;

    public static UpdateDataAgentResponse build(java.util.Map<String, ?> map) throws Exception {
        UpdateDataAgentResponse self = new UpdateDataAgentResponse();
        return TeaModel.build(map, self);
    }

    public UpdateDataAgentResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public UpdateDataAgentResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public UpdateDataAgentResponse setBody(UpdateDataAgentResponseBody body) {
        this.body = body;
        return this;
    }
    public UpdateDataAgentResponseBody getBody() {
        return this.body;
    }

}

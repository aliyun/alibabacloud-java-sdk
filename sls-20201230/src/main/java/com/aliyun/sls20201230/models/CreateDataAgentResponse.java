// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class CreateDataAgentResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateDataAgentResponseBody body;

    public static CreateDataAgentResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateDataAgentResponse self = new CreateDataAgentResponse();
        return TeaModel.build(map, self);
    }

    public CreateDataAgentResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateDataAgentResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateDataAgentResponse setBody(CreateDataAgentResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateDataAgentResponseBody getBody() {
        return this.body;
    }

}

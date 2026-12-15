// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sls20201230.models;

import com.aliyun.tea.*;

public class GetDataAgentResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetDataAgentResponseBody body;

    public static GetDataAgentResponse build(java.util.Map<String, ?> map) throws Exception {
        GetDataAgentResponse self = new GetDataAgentResponse();
        return TeaModel.build(map, self);
    }

    public GetDataAgentResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetDataAgentResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetDataAgentResponse setBody(GetDataAgentResponseBody body) {
        this.body = body;
        return this;
    }
    public GetDataAgentResponseBody getBody() {
        return this.body;
    }

}

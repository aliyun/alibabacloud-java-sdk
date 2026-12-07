// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetAgentFileTaskResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAgentFileTaskResponseBody body;

    public static GetAgentFileTaskResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAgentFileTaskResponse self = new GetAgentFileTaskResponse();
        return TeaModel.build(map, self);
    }

    public GetAgentFileTaskResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAgentFileTaskResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAgentFileTaskResponse setBody(GetAgentFileTaskResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAgentFileTaskResponseBody getBody() {
        return this.body;
    }

}

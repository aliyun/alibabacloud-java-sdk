// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.agentcore20260804.models;

import com.aliyun.tea.*;

public class GetAgentFileUsageResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetAgentFileUsageResponseBody body;

    public static GetAgentFileUsageResponse build(java.util.Map<String, ?> map) throws Exception {
        GetAgentFileUsageResponse self = new GetAgentFileUsageResponse();
        return TeaModel.build(map, self);
    }

    public GetAgentFileUsageResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetAgentFileUsageResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetAgentFileUsageResponse setBody(GetAgentFileUsageResponseBody body) {
        this.body = body;
        return this;
    }
    public GetAgentFileUsageResponseBody getBody() {
        return this.body;
    }

}

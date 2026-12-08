// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class GetBdrcAgentServiceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public GetBdrcAgentServiceResponseBody body;

    public static GetBdrcAgentServiceResponse build(java.util.Map<String, ?> map) throws Exception {
        GetBdrcAgentServiceResponse self = new GetBdrcAgentServiceResponse();
        return TeaModel.build(map, self);
    }

    public GetBdrcAgentServiceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public GetBdrcAgentServiceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public GetBdrcAgentServiceResponse setBody(GetBdrcAgentServiceResponseBody body) {
        this.body = body;
        return this;
    }
    public GetBdrcAgentServiceResponseBody getBody() {
        return this.body;
    }

}

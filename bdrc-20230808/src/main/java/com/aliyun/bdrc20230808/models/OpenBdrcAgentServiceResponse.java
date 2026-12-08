// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.bdrc20230808.models;

import com.aliyun.tea.*;

public class OpenBdrcAgentServiceResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public OpenBdrcAgentServiceResponseBody body;

    public static OpenBdrcAgentServiceResponse build(java.util.Map<String, ?> map) throws Exception {
        OpenBdrcAgentServiceResponse self = new OpenBdrcAgentServiceResponse();
        return TeaModel.build(map, self);
    }

    public OpenBdrcAgentServiceResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public OpenBdrcAgentServiceResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public OpenBdrcAgentServiceResponse setBody(OpenBdrcAgentServiceResponseBody body) {
        this.body = body;
        return this;
    }
    public OpenBdrcAgentServiceResponseBody getBody() {
        return this.body;
    }

}

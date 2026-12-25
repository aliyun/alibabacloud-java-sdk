// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class EnableGatewayLoggingResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public EnableGatewayLoggingResponseBody body;

    public static EnableGatewayLoggingResponse build(java.util.Map<String, ?> map) throws Exception {
        EnableGatewayLoggingResponse self = new EnableGatewayLoggingResponse();
        return TeaModel.build(map, self);
    }

    public EnableGatewayLoggingResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public EnableGatewayLoggingResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public EnableGatewayLoggingResponse setBody(EnableGatewayLoggingResponseBody body) {
        this.body = body;
        return this;
    }
    public EnableGatewayLoggingResponseBody getBody() {
        return this.body;
    }

}

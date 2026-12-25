// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class DeleteGatewayLoggingResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public DeleteGatewayLoggingResponseBody body;

    public static DeleteGatewayLoggingResponse build(java.util.Map<String, ?> map) throws Exception {
        DeleteGatewayLoggingResponse self = new DeleteGatewayLoggingResponse();
        return TeaModel.build(map, self);
    }

    public DeleteGatewayLoggingResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public DeleteGatewayLoggingResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public DeleteGatewayLoggingResponse setBody(DeleteGatewayLoggingResponseBody body) {
        this.body = body;
        return this;
    }
    public DeleteGatewayLoggingResponseBody getBody() {
        return this.body;
    }

}

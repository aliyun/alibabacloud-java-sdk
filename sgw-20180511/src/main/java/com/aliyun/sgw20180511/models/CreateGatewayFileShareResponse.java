// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class CreateGatewayFileShareResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public CreateGatewayFileShareResponseBody body;

    public static CreateGatewayFileShareResponse build(java.util.Map<String, ?> map) throws Exception {
        CreateGatewayFileShareResponse self = new CreateGatewayFileShareResponse();
        return TeaModel.build(map, self);
    }

    public CreateGatewayFileShareResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public CreateGatewayFileShareResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public CreateGatewayFileShareResponse setBody(CreateGatewayFileShareResponseBody body) {
        this.body = body;
        return this;
    }
    public CreateGatewayFileShareResponseBody getBody() {
        return this.body;
    }

}

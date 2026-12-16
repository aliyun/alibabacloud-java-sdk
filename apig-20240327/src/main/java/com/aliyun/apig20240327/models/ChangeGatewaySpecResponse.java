// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class ChangeGatewaySpecResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ChangeGatewaySpecResponseBody body;

    public static ChangeGatewaySpecResponse build(java.util.Map<String, ?> map) throws Exception {
        ChangeGatewaySpecResponse self = new ChangeGatewaySpecResponse();
        return TeaModel.build(map, self);
    }

    public ChangeGatewaySpecResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ChangeGatewaySpecResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ChangeGatewaySpecResponse setBody(ChangeGatewaySpecResponseBody body) {
        this.body = body;
        return this;
    }
    public ChangeGatewaySpecResponseBody getBody() {
        return this.body;
    }

}

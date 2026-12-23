// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.apig20240327.models;

import com.aliyun.tea.*;

public class ChangeGatewayChargeTypeResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public ChangeGatewayChargeTypeResponseBody body;

    public static ChangeGatewayChargeTypeResponse build(java.util.Map<String, ?> map) throws Exception {
        ChangeGatewayChargeTypeResponse self = new ChangeGatewayChargeTypeResponse();
        return TeaModel.build(map, self);
    }

    public ChangeGatewayChargeTypeResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public ChangeGatewayChargeTypeResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public ChangeGatewayChargeTypeResponse setBody(ChangeGatewayChargeTypeResponseBody body) {
        this.body = body;
        return this;
    }
    public ChangeGatewayChargeTypeResponseBody getBody() {
        return this.body;
    }

}

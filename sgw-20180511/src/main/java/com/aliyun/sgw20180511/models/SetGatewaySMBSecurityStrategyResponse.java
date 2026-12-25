// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sgw20180511.models;

import com.aliyun.tea.*;

public class SetGatewaySMBSecurityStrategyResponse extends TeaModel {
    @NameInMap("headers")
    public java.util.Map<String, String> headers;

    @NameInMap("statusCode")
    public Integer statusCode;

    @NameInMap("body")
    public SetGatewaySMBSecurityStrategyResponseBody body;

    public static SetGatewaySMBSecurityStrategyResponse build(java.util.Map<String, ?> map) throws Exception {
        SetGatewaySMBSecurityStrategyResponse self = new SetGatewaySMBSecurityStrategyResponse();
        return TeaModel.build(map, self);
    }

    public SetGatewaySMBSecurityStrategyResponse setHeaders(java.util.Map<String, String> headers) {
        this.headers = headers;
        return this;
    }
    public java.util.Map<String, String> getHeaders() {
        return this.headers;
    }

    public SetGatewaySMBSecurityStrategyResponse setStatusCode(Integer statusCode) {
        this.statusCode = statusCode;
        return this;
    }
    public Integer getStatusCode() {
        return this.statusCode;
    }

    public SetGatewaySMBSecurityStrategyResponse setBody(SetGatewaySMBSecurityStrategyResponseBody body) {
        this.body = body;
        return this;
    }
    public SetGatewaySMBSecurityStrategyResponseBody getBody() {
        return this.body;
    }

}
